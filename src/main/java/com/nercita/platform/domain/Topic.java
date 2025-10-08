package com.nercita.platform.domain;

import java.io.Serializable;
import java.util.Date;

/**
 * @author 
 * 专题专栏表
 */
public class Topic implements Serializable {
    private Integer id;

    /**
     * 标题
     */
    private String title;

    /**
     * 专题图片
     */
    private String pic;

    /**
     * 列表页面图片
     */
    private String contentPic;

    /**
     * 链接地址
     */
    private String linkUrl;

    /**
     * 描述
     */
    private String description;

    /**
     * 创建时间
     */
    private Date createtime;

    /**
     * 浏览量
     */
    private Integer clickNum;

    /**
     * 是否显示
     */
    private Byte enable;

    /**
     * 显示位置，1,2,3,4,5,6
     */
    private Integer sort;

    /**
     * 0-H5链接   1-原生
     */
    private Integer isnative;

    /**
     * 0是文本；1是列表; 2视频
     */
    private Integer type;

    /**
     * 标签
     */
    private String tag;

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

    public String getContentPic() {
        return contentPic;
    }

    public void setContentPic(String contentPic) {
        this.contentPic = contentPic;
    }

    public String getLinkUrl() {
        return linkUrl;
    }

    public void setLinkUrl(String linkUrl) {
        this.linkUrl = linkUrl;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getCreatetime() {
        return createtime;
    }

    public void setCreatetime(Date createtime) {
        this.createtime = createtime;
    }

    public Integer getClickNum() {
        return clickNum;
    }

    public void setClickNum(Integer clickNum) {
        this.clickNum = clickNum;
    }

    public Byte getEnable() {
        return enable;
    }

    public void setEnable(Byte enable) {
        this.enable = enable;
    }

    public Integer getSort() {
        return sort;
    }

    public void setSort(Integer sort) {
        this.sort = sort;
    }

    public Integer getIsnative() {
        return isnative;
    }

    public void setIsnative(Integer isnative) {
        this.isnative = isnative;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public String getTag() {
        return tag;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }
}