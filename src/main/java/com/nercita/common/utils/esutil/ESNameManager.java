package com.nercita.common.utils.esutil;

/**
 * 自定义Redis缓存名称枚举类
 *
 * @author 王龙龙
 * @date 2018-10-31 15:49:05
 */
public class ESNameManager {
    /**
     * 问题管理
     */
    public static final String ES_TYPE_Manage_Question = "manage_question";

    /**
     * 现场服务管理
     */
    public static final String ES_TYPE_Manage_ServiceRecord = "manage_service_record";

    /**
     * 农情管理
     */
    public static final String ES_TYPE_Manage_AgriInfo = "manage_agriInfo";

    /**
     * 系统账号-主管部门
     */
    public static final String ES_TYPE_Account_Department = "account_department";

    /**
     * 系统账号-农技机构
     */
    public static final String ES_TYPE_Account_Organization = "account_organization";

    /**
     * 系统账号-农技人员2
     */
    public static final String ES_TYPE_Account_Expert = "account_expert";

    /**
     * 系统账号-农技人员（今日）
     */
    public static final String ES_TYPE_Account_Expert_Today = "account_expert_today";

    /**
     * 系统账号-一般用户
     */
    public static final String ES_TYPE_Account_Member = "account_member";

    /**
     * 系统账号-禁用人员
     */
    public static final String ES_TYPE_Account_Disable = "account_disable";

    /**
     * 管理部门
     */
    public static final String ES_TYPE_Manage_Department = "manage_core_department";

    /**
     * 体系管理-农技机构
     */
    public static final String ES_TYPE_Manage_CoreOrganization = "manage_core_organization";

    /**
     * 体系管理-高校/科研院所
     */
    public static final String ES_TYPE_Manage_CoreOrgExpert = "manage_core_org_expert";

    /**
     * 体系管理-农技人员/农业专家
     */
    public static final String ES_TYPE_Manage_CoreExpert = "manage_core_expert";

    /**
     * 查询统计/登录查询
     * */
    public static final String ES_TYPE_Manage_System_Statis_Login = "manage_system_statis_login";
    /**
     * 查询统计/汇总统计--省级汇总
     * */
    public static final String ES_TYPE_Manage_System_Statis_All_PROVINCE = "statistics_province";
    /**
     * 查询统计/汇总统计--市级汇总
     * */
    public static final String ES_TYPE_Manage_System_Statis_All_CITY = "statistics_city";
    /**
     * 查询统计/汇总统计--县级汇总
     * */
    public static final String ES_TYPE_Manage_System_Statis_All_TOWN = "statistics_town";
    /**
     * 查询统计/汇总统计--省级汇总
     * */
    public static final String ES_TYPE_Manage_System_Statis_CURYEAR_PROVINCE = "statistics_curyear_province";
    /**
     * 查询统计/汇总统计--市级汇总
     * */
    public static final String ES_TYPE_Manage_System_Statis_CURYEAR_CITY = "statistics_curyear_city";
    /**
     * 查询统计/汇总统计--县级汇总
     * */
    public static final String ES_TYPE_Manage_System_Statis_CURYEAR_TOWN = "statistics_curyear_town";
    
    /**
     * 首页-更多-积分排行
     * */
    public static final String ES_TYPE_MAIN_ACCOUNT_SCORE_TOP = "ranking_account_score";
    
    /**
     * 农技人员数据统计
     */
    public static final String ES_SPACE_CoreExpert = "core_space_expert";

}
