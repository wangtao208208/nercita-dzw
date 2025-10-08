package com.nercita.common.utils.redisutil;

/**
 * 自定义Redis缓存名称枚举类
 * @author 王龙龙
 * @date 2018-1-22 10:34:51
 *
 */
public class CacheNameManager {
	// 设置缓存默认过期时间-7天
	public static final Integer DEFAULT_EXPIRED_TIME = 86400 * 7;

	// 设置缓存默认过期时间-24小时
    public static final Integer EXPIRED_TIME_24H = 86400;    

	// 设置缓存默认过期时间-5分钟
	public static final Integer EXPIRED_TIME_5MIN = 5 * 60;

	// 设置缓存数据量大小
	public static final Integer DEFAULT_QUENE_AMOUNT = 100;

	// 存储SYSTEM_ACCOUNT表账户信息
	public static final String TABLE_SYSTEM_ACCOUNT = "TABLE_SYSTEM_ACCOUNT";

	// 存储CORE_EXPERT表专家/农技人员信息
	public static final String TABLE_CORE_EXPERT = "TABLE_CORE_EXPERT";

	// 存储CORE_MEMBER表专家/农技人员信息
	public static final String TABLE_CORE_MEMBER = "TABLE_CORE_MEMBER";

	// 存储CORE_ORGANIZATION表农技推广机构信息
	public static final String TABLE_CORE_ORGANIZATION = "TABLE_CORE_ORGANIZATION";

	// 存储core_org_expert表农技推广机构信息
	public static final String TABLE_CORE_ORG_EXPERT = "TABLE_CORE_ORG_EXPERT";

	// 存储easemod_imuser表环信用户信息
	public static final String TABLE_EASEMOD_IMUSER = "TABLE_EASEMOD_IMUSER";

	// 存储service_record服务日志2天内信息
	public static final String RECENT_SERVICE_RECORD = "RECENT_SERVICE_RECORD";

	// 存储knowledge_tech_question表最近数据
	public static final String RECENT_KNOWLEDGE_TECH_QUESTIONS = "RECENT_KNOWLEDGE_TECH_QUESTIONS";

	// 存储knowledge_tech_reply表“有效回复”总条数
	public static final String TOTAL_REPLY_ANSWER = "TOTAL_REPLY_ANSWER";

	// 存储knowledge_tech_reply表“有效评论”总条数
	public static final String TOTAL_REPLY_COMMENT = "TOTAL_REPLY_COMMENT";

	// SYSTEM_ACCOUNT表用户名与id映射
	public static final String MAPPED_ACCOUNTID_USERNAME = "MAPPED_ACCOUNTID_USERNAME";

	//存储首页缓存system_message滚动图Type为5的数据
	public static final String GALERRY_SYSTEM_MESSAGE_GALERRY = "GALERRY_SYSTEM_MESSAGE_GALERRY";

	//存储首页缓存system_message滚动图Type为1的数据
	public static final String GALERRY_SYSTEM_MESSAGE_GUIDE = "GALERRY_SYSTEM_MESSAGE_GUIDE";

	//存储通知公告缓存baseinfo数据
	public static final String BASE_INFO_FINDBYTYPEID = "BASE_INFO_FINDBYTYPEID";

	//存储通知公告缓存baseinfo数据20180928
	public static final String BASE_INFO_FINDBY_TZGG = "BASE_INFO_FINDBY_TZGG";
	
	//存储热点置顶数据缓存baseinfo数据20180928
	public static final String BASE_INFO_FINDBYTOP = "BASE_INFO_FINDBYTOP";
	
	//存储首页精华日志置顶数据
	public static final String RECENT_SERVICE_TOP = "RECENT_SERVICE_TOP";
	
	//存储通知公告缓存baseinfo 三农资讯数据
	public static final String BASE_INFO_FINDBYTYPEID_NYXW = "BASE_INFO_FINDBYTYPEID_NYXW";

	//存储通知公告缓存baseinfo 科技动态数据
	public static final String BASE_INFO_FINDBYTYPEID_KJDT = "BASE_INFO_FINDBYTYPEID_KJDT";

	//存储通知公告缓存baseinfo 科技动态数据
	public static final String BASE_INFO_FINDBYTYPEID_ZCFG = "BASE_INFO_FINDBYTYPEID_ZCFG";

	//存储社区BoardForum分类数据
	public static final String BBS_GETFORUMS = "BBS_GETFORUMS";

	//存储每日一星数据
	public static final String VOTE_CANDTOP_LIST = "VOTE_CANDTOP_LIST";

	// 存储agri_info近期信息
	public static final String RECENT_AGRI_INFO = "RECENT_AGRI_INFO";

	// 存储人员积分，value格式：username,id
	public static final String RECENT_ACCOUNT_SCORE = "RECENT_ACCOUNT_SCORE";

	// 存储积分排行
	public static final String RECENT_SCORE_RANKING = "RECENT_SCORE_RANKING";
	
	// 存储首页积分排行
	public static final String RECENT_SCORE_RANKING_INDEX = "RECENT_SCORE_RANKING_INDEX";

	//存储当日签到数据
	public static final String DAY_TABLE_SIGN="DAY_TABLE_SIGN";

	// 存储问题分类表数据
	public static final String TABLE_CORE_EXPERT_TYPE = "TABLE_CORE_EXPERT_TYPE";

	// 存储防重复提交数据信息
	public static final String RESUBMIT_INFO = "RESUBMIT_INFO";

	// 存储防重复提交数据信息
	public static final String TABLE_APP_VERSION = "TABLE_APP_VERSION";

	// 存储接口访问次数统计信息
	public static final String SYS_COUNTER = "SYS_COUNTER";

	// 存储接口访问次数统计信息
	public static final String TABLE_SYSTEM_SCORE = "TABLE_SYSTEM_SCORE";

	// 存储接口访问次数统计信息
	public static final String HOT_KNOWLEDGE_TECH_QUESTIONS = "HOT_KNOWLEDGE_TECH_QUESTIONS";

	// 存储本地问题数据
	public static final String LOCAL_KNOWLEDGE_TECH_QUESTIONS = "LOCAL_KNOWLEDGE_TECH_QUESTIONS";
	
	// 存储管理部门数据
	public static final String TABLE_CORE_DEPARTMENT = "TABLE_CORE_DEPARTMENT";

	// 存储展示平台数据
	public static final String SCREEN_DATAS = "SCREEN_DATAS";
	
	//补助项目动态分类(类型：1组织管理、2改革创新、3能力提升、4示范基地、5主推技术、6主体培育、7信息化建设、8特聘计划、9协同办公)
	public static final String SUBSIDYINFOS = "SUBSIDYINFOS";
	
	//问答数据置顶
	public static final String QUESTION_IS_TOP="QUESTION_IS_TOP";
	
	//各类型下问题数
	public static final String QUESTION_TYPE_COUNT="QUESTION_TYPE_COUNT_QINGYUAN";

	// 存储体系成效类型
	public static final String ACTIVITIES_TYPE = "ACTIVITIES_TYPE";

	// 存储体系成效数据
	public static final String ACTIVITIES_INFO = "ACTIVITIES_INFO";

	// 存储专题专栏数据njtg_BASE_TOPIC_INFO
	public static final String BASE_TOPIC_INFO = "BASE_TOPIC_INFO";

	// 存储专题专栏数据
	public static final String BASE_PROMINENT_PERSON = "BASE_PROMINENT_PERSON";

	// 存储首页问题排行
	public static final String RECENT_QUESTION_RANKING_INDEX = "RECENT_QUESTION_RANKING_INDEX";
	
	// 存储用户近期systemlog信息
	public static final String RECENT_ACCOUNT_SYSTEMLOG = "RECENT_ACCOUNT_SYSTEMLOG";


}
