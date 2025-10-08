package com.nercita.platform.domain;

import java.io.Serializable;
import java.util.Date;

/**
 * @author 
 * 信息表（通知通告、新闻动态等）
 */
public class BaseInfos implements Serializable {
    private Integer id;

    /**
     * 标题
     */
    private String title;

    /**
     * 图片
     */
    private String pic;

    private String thumb;

    /**
     * 通知公告-发布单位id-core_department-
     */
    private Integer deptid;

    /**
     * 来源/发布单位
     */
    private String sourcename;

    /**
     * 点击数
     */
    private Integer clicknum;

    /**
     * 收藏数
     */
    private Integer collectnum;

    /**
     * 分享次数
     */
    private Integer sharenum;

    /**
     * 发布时间
     */
    private Date createtime;

    /**
     * typeid等于0表示最新，typeid=1新闻动态  typeid=2表示政策宣讲
     */
    private Integer typeid;

    /**
     * 录入人
     */
    private Integer accountid;

    /**
     * 三农资讯是否是轮播图
     */
    private Boolean isturn;

    /**
     * 三农资讯-简介
     */
    private String introduction;

    /**
     * 省
     */
    private String province;

    /**
     * 市
     */
    private String city;

    /**
     * 县
     */
    private String county;

    /**
     * 行政区划code
     */
    private String xzqhcode;

    /**
     * 通知公告-重要性 1-3星
     */
    private Integer important;

    /**
     * 通知公告-允许查看的角色 0：全部 多个用,隔开 4：管理部门 3-1：专家 3-2：农技
     */
    private String allowroles;

    /**
     * 附件链接
     */
    private String attach;

    /**
     * 附件文件名
     */
    private String attachname;

    /**
     * 是否置顶0正常，1置顶,-1置低
     */
    private Integer istop;

    private Integer audit;

    private String author;

    /**
     * 品种分类（水稻、小麦等）
     */
    private String varieties;

    private String videourl;

    private String videopic;

    private String typeids;

    /**
     * 跳转地址
     */
    private String url;

    /**
     * 内容
     */
    private String content;
    /**
     * 二级分类
     */
    private Integer category;

    private static final long serialVersionUID = 1L;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getPic() {
        return pic;
    }

    public void setPic(String pic) {
        this.pic = pic;
    }

    public String getThumb() {
        return thumb;
    }

    public void setThumb(String thumb) {
        this.thumb = thumb;
    }

    public Integer getDeptid() {
        return deptid;
    }

    public void setDeptid(Integer deptid) {
        this.deptid = deptid;
    }

    public String getSourcename() {
        return sourcename;
    }

    public void setSourcename(String sourcename) {
        this.sourcename = sourcename;
    }

    public Integer getClicknum() {
        return clicknum;
    }

    public void setClicknum(Integer clicknum) {
        this.clicknum = clicknum;
    }

    public Integer getCollectnum() {
        return collectnum;
    }

    public void setCollectnum(Integer collectnum) {
        this.collectnum = collectnum;
    }

    public Integer getSharenum() {
        return sharenum;
    }

    public void setSharenum(Integer sharenum) {
        this.sharenum = sharenum;
    }

    public Date getCreatetime() {
        return createtime;
    }

    public void setCreatetime(Date createtime) {
        this.createtime = createtime;
    }

    public Integer getTypeid() {
        return typeid;
    }

    public void setTypeid(Integer typeid) {
        this.typeid = typeid;
    }

    public Integer getAccountid() {
        return accountid;
    }

    public void setAccountid(Integer accountid) {
        this.accountid = accountid;
    }

    public Boolean getIsturn() {
        return isturn;
    }

    public void setIsturn(Boolean isturn) {
        this.isturn = isturn;
    }

    public String getIntroduction() {
        return introduction;
    }

    public void setIntroduction(String introduction) {
        this.introduction = introduction;
    }

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCounty() {
        return county;
    }

    public void setCounty(String county) {
        this.county = county;
    }

    public String getXzqhcode() {
        return xzqhcode;
    }

    public void setXzqhcode(String xzqhcode) {
        this.xzqhcode = xzqhcode;
    }

    public Integer getImportant() {
        return important;
    }

    public void setImportant(Integer important) {
        this.important = important;
    }

    public String getAllowroles() {
        return allowroles;
    }

    public void setAllowroles(String allowroles) {
        this.allowroles = allowroles;
    }

    public String getAttach() {
        return attach;
    }

    public void setAttach(String attach) {
        this.attach = attach;
    }

    public String getAttachname() {
        return attachname;
    }

    public void setAttachname(String attachname) {
        this.attachname = attachname;
    }

    public Integer getIstop() {
        return istop;
    }

    public void setIstop(Integer istop) {
        this.istop = istop;
    }

    public Integer getAudit() {
        return audit;
    }

    public void setAudit(Integer audit) {
        this.audit = audit;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getVarieties() {
        return varieties;
    }

    public void setVarieties(String varieties) {
        this.varieties = varieties;
    }

    public String getVideourl() {
        return videourl;
    }

    public void setVideourl(String videourl) {
        this.videourl = videourl;
    }

    public String getVideopic() {
        return videopic;
    }

    public void setVideopic(String videopic) {
        this.videopic = videopic;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }


    public Integer getCategory() {
        return category;
    }

    public void setCategory(Integer category) {
        this.category = category;
    }

    public String getTypeids() {
        return typeids;
    }

    public void setTypeids(String typeids) {
        this.typeids = typeids;
    }
}