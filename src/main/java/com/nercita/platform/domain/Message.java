package com.nercita.platform.domain;

import java.io.Serializable;
import java.util.Date;

/**
 * @author 
 * 信息表：1通知通告   2三农资讯、3科技动态、4政策法规
 */
public class Message implements Serializable {
    private Integer id;

    /**
     * 标题
     */
    private String title;

    /**
     * 图片相对地址
     */
    private String pic;

    private String href;

    /**
     * 分享地址
     */
    private String shareurl;

    /**
     * 来源
     */
    private String sourcename;

    /**
     * 类别 1:轮播图 2:滚动消息 3个人滚动消息 4已读个人滚动消息  5每日一图  6春耕轮播  7产业体系社区轮播图  8助农商城轮播图 9APP点击日历获取入驻平台天数图片  10视频直播轮播图  11最美农技员
     */
    private Integer type;

    /**
     * 显示开始时间
     */
    private Date starttime;

    /**
     * 显示结束时间
     */
    private Date endtime;

    /**
     * 发布时间
     */
    private Date createtime;

    /**
     * 用户ID
     */
    private Integer accountid;

    /**
     * 字体颜色
     */
    private String color;

    /**
     * 5原生默认跳转
     */
    private Integer splashtype;

    private Integer remaintime;

    /**
     * 0默认，1原生跳转
     */
    private Integer isnative;

    /**
     * 行政区划code,999999为全国数据，其他省市县轮播数据，可以根据该code查询
     */
    private String xzqhcode;

    private Integer click;

    private Integer liveid;

    /**
     * 商品id
     */
    private Integer shopid;

    /**
     * 0APP横屏，1APP竖屏，2web端直播
     */
    private String livetype;

    /**
     * 内容
     */
    private String content;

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

    public String getHref() {
        return href;
    }

    public void setHref(String href) {
        this.href = href;
    }

    public String getShareurl() {
        return shareurl;
    }

    public void setShareurl(String shareurl) {
        this.shareurl = shareurl;
    }

    public String getSourcename() {
        return sourcename;
    }

    public void setSourcename(String sourcename) {
        this.sourcename = sourcename;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public Date getStarttime() {
        return starttime;
    }

    public void setStarttime(Date starttime) {
        this.starttime = starttime;
    }

    public Date getEndtime() {
        return endtime;
    }

    public void setEndtime(Date endtime) {
        this.endtime = endtime;
    }

    public Date getCreatetime() {
        return createtime;
    }

    public void setCreatetime(Date createtime) {
        this.createtime = createtime;
    }

    public Integer getAccountid() {
        return accountid;
    }

    public void setAccountid(Integer accountid) {
        this.accountid = accountid;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Integer getSplashtype() {
        return splashtype;
    }

    public void setSplashtype(Integer splashtype) {
        this.splashtype = splashtype;
    }

    public Integer getRemaintime() {
        return remaintime;
    }

    public void setRemaintime(Integer remaintime) {
        this.remaintime = remaintime;
    }

    public Integer getIsnative() {
        return isnative;
    }

    public void setIsnative(Integer isnative) {
        this.isnative = isnative;
    }

    public String getXzqhcode() {
        return xzqhcode;
    }

    public void setXzqhcode(String xzqhcode) {
        this.xzqhcode = xzqhcode;
    }

    public Integer getClick() {
        return click;
    }

    public void setClick(Integer click) {
        this.click = click;
    }

    public Integer getLiveid() {
        return liveid;
    }

    public void setLiveid(Integer liveid) {
        this.liveid = liveid;
    }

    public Integer getShopid() {
        return shopid;
    }

    public void setShopid(Integer shopid) {
        this.shopid = shopid;
    }

    public String getLivetype() {
        return livetype;
    }

    public void setLivetype(String livetype) {
        this.livetype = livetype;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}