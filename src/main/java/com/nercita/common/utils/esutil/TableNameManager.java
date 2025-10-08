package com.nercita.common.utils.esutil;

/**
 * 自定义Redis缓存名称枚举类
 *
 * @author 王龙龙
 * @date 2018-10-31 15:49:05
 */
public class TableNameManager {
    /**
     * 账户表
     */
    public static final String TABLE_SYSTEMACCOUNT = "system_account";

    /**
     * 主管部门表
     */
    public static final String TABLE_SYSTEMCOREDEPARTMENT = "core_department";

    /**
     * 农技机构表
     */
    public static final String TABLE_SYSTEMCOREORGANIZATION = "core_organization";

    /**
     * 高校/科研院所
     */
    public static final String TABLE_SYSTEMCOREORGEXPERT = "core_org_expert";

    /**
     * 农技人员/农业专家
     */
    public static final String TABLE_SYSTEMCOREEXPERT = "core_expert";

    /**
     * 一般用户
     */
    public static final String TABLE_SYSTEMCOREMEMBER = "core_member";

    /**
     * 人员禁用记录表
     */
    public static final String TABLE_SYSTEMDISABLE = "system_disable";

    /**
     * 农情表
     */
    public static final String TABLE_BASEAGRIINFO = "base_agri_info";

    /**
     * 现场服务表
     */
    public static final String TABLE_SERVICERECORD = "service_record";


    /**
     * 操作类型
     */
    public static final String EXECUTE_INSERT = "insert";

    public static final String EXECUTE_UPDATE = "update";

    public static final String EXECUTE_DELETE = "delete";
}
