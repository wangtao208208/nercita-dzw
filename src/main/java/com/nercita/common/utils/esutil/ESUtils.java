package com.nercita.common.utils.esutil;

import com.alibaba.fastjson.JSON;
import com.mysql.jdbc.StringUtils;
import com.nercita.framework.web.page.TableDataInfo;
import org.elasticsearch.action.admin.indices.flush.FlushRequest;
import org.elasticsearch.action.bulk.BulkItemResponse;
import org.elasticsearch.action.bulk.BulkRequestBuilder;
import org.elasticsearch.action.bulk.BulkResponse;
import org.elasticsearch.action.get.GetResponse;
import org.elasticsearch.action.index.IndexRequest;
import org.elasticsearch.action.search.SearchRequestBuilder;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.action.search.SearchType;
import org.elasticsearch.client.Client;
import org.elasticsearch.common.text.Text;
import org.elasticsearch.common.unit.TimeValue;
import org.elasticsearch.index.query.BoolQueryBuilder;
import org.elasticsearch.index.query.QueryBuilders;
import org.elasticsearch.search.SearchHit;
import org.elasticsearch.search.SearchHits;
import org.elasticsearch.search.fetch.subphase.highlight.HighlightBuilder;
import org.elasticsearch.search.fetch.subphase.highlight.HighlightField;
import org.elasticsearch.search.sort.SortOrder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * ES工具类
 *
 * @author WangLonglong
 */
public class ESUtils {
    // 索引库名称，一般都是一个库，只是里边的type不同
    private static final String index = "kejiaoyun";
    private Client client;
    private EsClientBuilder builder = new EsClientBuilder();
    private final static Logger logger = LoggerFactory.getLogger(ESUtils.class);

    public ESUtils() {
        client = builder.init();
    }

    /**
     * 关闭对应client
     *
     * @param client
     */
    public static void close(Client client) {
        try {
            client.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public static void flush(Client client, String indexName, String indexType) {
        try {
            client.admin().indices().flush(new FlushRequest(indexName.toLowerCase(), indexType)).actionGet();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * @Description:添加文档
     */
    public void addDoc(String type, String id, String str) {
        client.prepareIndex(index, type, id).setSource(str).get();
    }

    /**
     * @Description:更新文档
     */
    public void updateDoc(String type, String id, String str) {
        client.prepareUpdate(index, type, id).setDoc(JSON.toJSONString(str)).get();
    }

    /**
     * @Description:删除文档
     */
    public void delDoc(String type, String id) {
        client.prepareDelete(index, type, id).get();
    }

    /**
     * @Description: 重构索引(更新词库之后)
     * @author kang
     * @date 2017年5月16日
     */
    public void reindex() {
        SearchResponse scrollResp = client.prepareSearch(index)
                .setScroll(new TimeValue(60000))
                .setQuery(QueryBuilders.matchAllQuery())
                .setSize(100).get();
        do {
            for (SearchHit hit : scrollResp.getHits().getHits()) {
                client.prepareIndex(index, hit.getType(), hit.getId()).setSource(hit.getSourceAsString()).execute().actionGet();
            }
            scrollResp = client.prepareSearchScroll(scrollResp.getScrollId()).setScroll(new TimeValue(60000)).execute().actionGet();
        } while (scrollResp.getHits().getHits().length != 0);
    }

    /**
     * 根据type和id检索单条数据
     *
     * @param type
     * @param id
     * @return
     */
    public String get(String type, String id) {
        GetResponse getResponse = client
                .prepareGet()   // 准备进行get操作，此时还有真正地执行get操作。（与直接get的区别）
                .setIndex(index)  // 要查询的
                .setType(type)
                .setId(id)
                .get();
        return getResponse.getSourceAsString();
    }


    /**
     * @Description:批量添加文档
     */
    public void addDocList(List<ESModel> eSModelList) throws Exception {

        if (eSModelList == null || eSModelList.size() == 0) {
            return;
        }

        // 批量处理request
        BulkRequestBuilder bulkRequest = client.prepareBulk();

        for (ESModel model : eSModelList) {
            bulkRequest.add(new IndexRequest(index, model.getType(), model.getId()).source(model.getJsonString()));
        }

        // 执行批量处理request
        BulkResponse bulkResponse = bulkRequest.get();

        // 处理错误信息
        if (bulkResponse.hasFailures()) {
            logger.error("====================批量创建索引过程中出现错误 下面是错误信息==========================");
            long count = 0L;
            for (BulkItemResponse bulkItemResponse : bulkResponse) {
                System.out.println("发生错误的 索引id为 : " + bulkItemResponse.getId() + " ，错误信息为：" + bulkItemResponse.getFailureMessage());
                logger.error("发生错误的 索引id为 : " + bulkItemResponse.getId() + " ，错误信息为：" + bulkItemResponse.getFailureMessage());
                count++;
            }
            logger.error("====================批量创建索引过程中出现错误 上面是错误信息 共有: " + count + " 条记录==========================");
        }
    }

    /**
     * 基础查询方法
     *
     * @param type
     * @param clazz
     * @param boolBuilder
     * @param currentPage
     * @param pageSize
     * @param isHighlight
     * @param isNullSearch
     * @param field
     * @param <T>
     * @return
     */
    public <T> TableDataInfo searchBase(String type, Class<T> clazz, BoolQueryBuilder boolBuilder,
                                        int currentPage, int pageSize, boolean isHighlight, boolean isNullSearch, String[][] sortFiles, String... field) {
        try {
            SearchRequestBuilder searchRequestBuilder = client.prepareSearch(index)
                    .setTypes(type)
                    .setSearchType(SearchType.DFS_QUERY_THEN_FETCH) // 设置查询类型：1.SearchType.DFS_QUERY_THEN_FETCH 精确查询； 2.SearchType.SCAN 扫描查询,无序
                    .setQuery(boolBuilder)
                    .setFrom((currentPage - 1) * pageSize)
                    .setSize(pageSize);

            // 默认使用id倒叙排列
            //if (isNullSearch) {
            if(sortFiles != null && sortFiles.length>0){
            	for(int i=0;i<sortFiles.length;i++){
            		if(!StringUtils.isNullOrEmpty(sortFiles[i][0]) && !StringUtils.isNullOrEmpty(sortFiles[i][1])){
            			if(sortFiles[i][1].toLowerCase().equals("desc")){searchRequestBuilder.addSort(sortFiles[i][0], SortOrder.DESC);}
            			else{searchRequestBuilder.addSort(sortFiles[i][0], SortOrder.ASC);}
            		}
            	}
            }else{
            	searchRequestBuilder.addSort("id", SortOrder.DESC);
            }            
            //}
            // 设置高亮显示
            HighlightBuilder highlightBuilder = new HighlightBuilder().field("*").requireFieldMatch(false);
            highlightBuilder.preTags("<span style=\"color:red\">");
            highlightBuilder.postTags("</span>");
            searchRequestBuilder.highlighter(highlightBuilder);
            // 执行结果
            SearchResponse response = searchRequestBuilder.setExplain(true).execute().actionGet();

            // 获取查询结果集
            SearchHits searchHits = response.getHits();
            List<Object> result = new ArrayList();
            // 反射填充高亮
            for (SearchHit hit : searchHits) {
                Map<String, Object> source = hit.getSourceAsMap();
                if (isHighlight && field != null) {
                    // 处理高亮片段
                    Map<String, HighlightField> highlightFields = hit.getHighlightFields();
                    HighlightField nameField = highlightFields.get(field[0]);
                    if (nameField != null) {
                        Text[] fragments = nameField.fragments();
                        String nameTmp = "";
                        for (Text text : fragments) {
                            nameTmp += text;
                        }
                        // 将高亮片段组装到结果中去
                        source.put(field[0], nameTmp);
                    }
                }

                result.add(JSON.parseObject(JSON.toJSONString(source), clazz));
            }

            return new TableDataInfo(result, (int) searchHits.totalHits);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}