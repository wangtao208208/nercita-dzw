package com.nercita.platform.esservice;

import com.mysql.jdbc.StringUtils;
import com.nercita.common.utils.DateUtils;
import com.nercita.common.utils.esutil.ESNameManager;
import com.nercita.common.utils.esutil.ESUtils;
import com.nercita.framework.web.page.TableDataInfo;
import com.nercita.platform.domain.bo.AgriInfoBo;
import org.elasticsearch.index.query.BoolQueryBuilder;
import org.elasticsearch.index.query.MultiMatchQueryBuilder;
import org.elasticsearch.index.query.QueryBuilder;
import org.elasticsearch.index.query.QueryBuilders;

import java.util.Map;

/**
 * ES工具类
 *
 * @author WangLonglong
 */
public class AgriInfoESService extends ESUtils {

    private static final Boolean isHighlight = true;

    /**
     * 搜索农情
     *
     * @param map
     * @param currentPage
     * @param pageSize
     * @return
     */
    public TableDataInfo searchAgriInfo(Map<String, Object> map, Integer currentPage, Integer pageSize) {
        currentPage = currentPage == null ? 1 : currentPage;
        pageSize = pageSize == null ? 10 : pageSize;

        // 需要高亮显示的字段属性，不需要则填空或取消传值
        String highLightField = "title";

        // 搜索数据
        BoolQueryBuilder boolBuilder = QueryBuilders.boolQuery();
        // 将已删除数据过滤掉
        boolBuilder.filter(QueryBuilders.termQuery("isdelete", false));
        // 使用must实现and者查询
        boolean isNullSearch = true;
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (entry.getValue() != null && !entry.getValue().equals("")) {
                // 类型使用should查找
                if (entry.getKey().toLowerCase().contains("typeids")) {
                    boolBuilder.must(QueryBuilders.boolQuery().should(QueryBuilders.termsQuery("typeid", entry.getValue().toString().split(","))));
                    continue;
                }
                if (entry.getKey().toLowerCase().contains("xzqhcode")) {
                    boolBuilder.must(QueryBuilders.wildcardQuery(entry.getKey(), entry.getValue() + "*"));
                    continue;
                }
                // 内容修改为精确查询
                if (entry.getKey().toLowerCase().contains("title")) {
                    boolBuilder.must(QueryBuilders.multiMatchQuery(entry.getValue(), entry.getKey())
                            .slop(0)
                            .type(MultiMatchQueryBuilder.Type.PHRASE)
                            .analyzer("charSplit")
                    );
                    continue;
                }
                // 其他属性使用and查询
                boolBuilder.must(QueryBuilders.matchQuery(entry.getKey(), entry.getValue()));
                isNullSearch = false;
            }
        }

        if (map.containsKey("startTime") && map.containsKey("endTime")) {
            QueryBuilder queryBuilder = QueryBuilders.rangeQuery("createtime")
                    .from(DateUtils.date2TimeStamp(map.get("startTime") + ""))
                    .to(DateUtils.date2TimeStamp(map.get("endTime") + ""))
                    .includeLower(true)       // 包含上界
                    .includeUpper(true);      // 包含下届

            boolBuilder.must(queryBuilder);
        }

        if (isNullSearch) {
            boolBuilder.must(QueryBuilders.matchAllQuery());
        }

        return super.searchBase(ESNameManager.ES_TYPE_Manage_AgriInfo, AgriInfoBo.class, boolBuilder, currentPage, pageSize, isHighlight, isNullSearch,null, highLightField);
    }
    
    
    
    
    public TableDataInfo searchAgri(Map<String, Object> map, int currentPage, int pageSize) {
        // 需要高亮显示的字段属性，不需要则填空或取消传值
        String highLightField = "";

        // 搜索数据
        BoolQueryBuilder boolBuilder = QueryBuilders.boolQuery();
        // 将已删除数据过滤掉
        boolBuilder.filter(QueryBuilders.termQuery("isdelete", false));
        // 使用must实现and者查询
        boolean isNullSearch = getBuilderMap1(map,boolBuilder);
        return super.searchBase(ESNameManager.ES_TYPE_Manage_AgriInfo, AgriInfoBo.class, boolBuilder, currentPage, pageSize, isHighlight, isNullSearch,null, highLightField);
    }

    public boolean getBuilderMap1(Map<String, Object> map,BoolQueryBuilder boolBuilder){
    	 // 使用must实现and者查询
        boolean isNullSearch = true;
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (entry.getValue() != null && !entry.getValue().equals("")) {
                // xzqhcode使用通配符查找
                if (entry.getKey().toLowerCase().contains("xzqhcode")) {
                    BoolQueryBuilder orBuilder = QueryBuilders.boolQuery();
                    for (String code : entry.getValue().toString().split(",")) {
                        orBuilder.should(QueryBuilders.boolQuery().should(QueryBuilders.wildcardQuery(entry.getKey(), code + "*")));
                    }
                    boolBuilder.must(orBuilder);
                    continue;
                }
                if(entry.getKey().toLowerCase().contains("type") && entry.getValue() != null && !StringUtils.isNullOrEmpty(entry.getValue().toString())){
                	if(entry.getValue().equals("1")){
                		boolBuilder.must(QueryBuilders.existsQuery("pics"));
                        continue;
                	}else if(entry.getValue().equals("2")){
                		boolBuilder.must(QueryBuilders.existsQuery("videofile"));
                        continue;
                	}else if(entry.getValue().equals("3")){
                		boolBuilder.must(QueryBuilders.existsQuery("audiofile"));
                        continue;
                	}
                }
                // 类型使用should查找
                if (entry.getKey().toLowerCase().contains("typeids")) {
                    boolBuilder.must(QueryBuilders.boolQuery().should(QueryBuilders.termsQuery("servicetype", entry.getValue().toString().split(","))));
                    continue;
                }
                // 内容修改为精确查询
                if (entry.getKey().toLowerCase().contains("title") || entry.getKey().toLowerCase().contains("content")) {
                    BoolQueryBuilder orBuilder = QueryBuilders.boolQuery();
                    for (String keyword : entry.getValue().toString().split(",")) {
                        orBuilder.must(QueryBuilders.multiMatchQuery(keyword, entry.getKey())
                                .slop(0)
                                .type(MultiMatchQueryBuilder.Type.PHRASE)
                                .analyzer("charSplit"));
                    }

                    boolBuilder.must(orBuilder);
                    continue;
                }

                if (entry.getKey().toLowerCase().contains("time")) {
                    continue;
                }
                // 其他属性使用and查询
                boolBuilder.must(QueryBuilders.matchQuery(entry.getKey(), entry.getValue()));
                isNullSearch = false;
            }
        }

        if (map.containsKey("startTime") && map.containsKey("endTime")) {
            QueryBuilder queryBuilder = QueryBuilders.rangeQuery("createtime")
                    .from(DateUtils.date2TimeStamp(map.get("startTime") + ""))
                    .to(DateUtils.date2TimeStamp(map.get("endTime") + ""))
                    .includeLower(true)       // 包含上界
                    .includeUpper(true);      // 包含下届

            boolBuilder.must(queryBuilder);
        }
        if (isNullSearch) {
            boolBuilder.must(QueryBuilders.matchAllQuery());
        }
        return isNullSearch;
    }
}