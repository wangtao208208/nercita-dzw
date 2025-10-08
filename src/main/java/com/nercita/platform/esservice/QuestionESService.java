package com.nercita.platform.esservice;

import com.mysql.jdbc.StringUtils;
import com.nercita.common.utils.DateUtils;
import com.nercita.common.utils.esutil.ESNameManager;
import com.nercita.common.utils.esutil.ESUtils;
import com.nercita.framework.web.page.TableDataInfo;
import com.nercita.platform.domain.bo.TechQuestionBo;
import org.elasticsearch.index.query.BoolQueryBuilder;
import org.elasticsearch.index.query.MultiMatchQueryBuilder;
import org.elasticsearch.index.query.QueryBuilder;
import org.elasticsearch.index.query.QueryBuilders;

import java.util.HashMap;
import java.util.Map;

/**
 * ES工具类
 *
 * @author WangLonglong
 */
public class QuestionESService extends ESUtils {

    private static final Boolean isHighlight = true;

    /**
     * 搜索问题
     *
     * @param map
     * @param currentPage
     * @param pageSize
     * @return
     */
    public TableDataInfo searchQuestion(Map<String, Object> map, Integer currentPage, Integer pageSize) {
        currentPage = currentPage == null ? 1 : currentPage;
        pageSize = pageSize == null ? 10 : pageSize;

        // 需要高亮显示的字段属性，不需要则填空或取消传值
        String highLightField = "content";

        // 搜索数据
        BoolQueryBuilder boolBuilder = QueryBuilders.boolQuery();
        // 将已删除数据过滤掉
        boolBuilder.filter(QueryBuilders.termQuery("isdelete", false));
        // 是否开启审核
        // boolBuilder.filter(QueryBuilders.termQuery("audit", map.get("audit").toString()));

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
                // 查询为空字段（问答使用）
                if (entry.getKey().toLowerCase().contains("expertid")) {
                    boolBuilder.mustNot(QueryBuilders.existsQuery("expertid"));
                    continue;
                }
                if (entry.getKey().toLowerCase().contains("time")) {
                    continue;
                }
                if(entry.getKey().toLowerCase().contains("type") && entry.getValue() != null && !StringUtils.isNullOrEmpty(entry.getValue().toString())){
                    if(entry.getValue().equals("1")){
                        boolBuilder.must(QueryBuilders.existsQuery("pics"));
                        continue;
                    }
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
        return super.searchBase(ESNameManager.ES_TYPE_Manage_Question, TechQuestionBo.class, boolBuilder, currentPage, pageSize, isHighlight, isNullSearch,null, highLightField);
    }

    public static void main(String... strings) {
        QuestionESService es = new QuestionESService();
        Map<String, Object> map = new HashMap<>();

        TableDataInfo page = es.searchQuestion( map, 1, 15);
        if (page != null) {
            System.out.println("总数：" + page.getTotal());
        }
    }
}