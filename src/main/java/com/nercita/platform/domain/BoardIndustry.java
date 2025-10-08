package com.nercita.platform.domain;

import java.io.Serializable;

/**
 * @author 
 * 板块产业类表
 */
public class BoardIndustry implements Serializable {
    private Integer id;

    private Integer parentid;

    private String name;

    private String images;

    /**
     * 问题领域(关联问题领域表)
     */
    private String askarea;

    /**
     * 关注数量
     */
    private Integer focuscount;

    /**
     * 视频数量
     */
    private Integer videocount;

    /**
     * 文章数量
     */
    private Integer articlecount;

    /**
     * 人才简介
     */
    private String description;

    /**
     * 基本情况
     */
    private String basiccontent;

    /**
     * 成果
     */
    private String results;

    /**
     * 相关荣誉
     */
    private String honor;

    /**
     * 综合评价（5分为5星）
     */
    private Float evaluation;

    private String website;

    /**
     * 1产业体系相关分类  2杰出人才 3地方频道 4第三方平台 5清远分类
     */
    private Integer type;

    /**
     * 横幅图片
     */
    private String banner;

    /**
     * 个性签名
     */
    private String signature;

    /**
     * 0显示，1不显示
     */
    private Integer isshow;

    private static final long serialVersionUID = 1L;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getParentid() {
        return parentid;
    }

    public void setParentid(Integer parentid) {
        this.parentid = parentid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getImages() {
        return images;
    }

    public void setImages(String images) {
        this.images = images;
    }

    public String getAskarea() {
        return askarea;
    }

    public void setAskarea(String askarea) {
        this.askarea = askarea;
    }

    public Integer getFocuscount() {
        return focuscount;
    }

    public void setFocuscount(Integer focuscount) {
        this.focuscount = focuscount;
    }

    public Integer getVideocount() {
        return videocount;
    }

    public void setVideocount(Integer videocount) {
        this.videocount = videocount;
    }

    public Integer getArticlecount() {
        return articlecount;
    }

    public void setArticlecount(Integer articlecount) {
        this.articlecount = articlecount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getBasiccontent() {
        return basiccontent;
    }

    public void setBasiccontent(String basiccontent) {
        this.basiccontent = basiccontent;
    }

    public String getResults() {
        return results;
    }

    public void setResults(String results) {
        this.results = results;
    }

    public String getHonor() {
        return honor;
    }

    public void setHonor(String honor) {
        this.honor = honor;
    }

    public Float getEvaluation() {
        return evaluation;
    }

    public void setEvaluation(Float evaluation) {
        this.evaluation = evaluation;
    }

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public String getBanner() {
        return banner;
    }

    public void setBanner(String banner) {
        this.banner = banner;
    }

    public String getSignature() {
        return signature;
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }

    public Integer getIsshow() {
        return isshow;
    }

    public void setIsshow(Integer isshow) {
        this.isshow = isshow;
    }
}