package com.nercita.platform.domain;

import java.io.Serializable;

/**
 * @author 
 * 
 */
public class CompanyInfo implements Serializable {
    /**
     * 清远市企业基础信息表
     */
    private Integer id;

    /**
     * 企业名称
     */
    private String name;

    /**
     * 负责人
     */
    private String linkman;

    /**
     * 联系电话
     */
    private String phone;

    /**
     * 企业地址
     */
    private String address;

    /**
     * 企业级别（1、省级龙头企业  2、市级龙头企业  3、合作社）
     */
    private String level;

    /**
     * 主要产业
     */
    private String industry;

    /**
     * 所属区域
     */
    private String area;

    /**
     * 是否是示范合作社(1、是  2、否）
     */
    private String isExample;

    /**
     * 图片
     */
    private String pic;

    /**
     * 经度
     */
    private String longitude;

    /**
     * 维度
     */
    private String latitude;

    private String content;

    private static final long serialVersionUID = 1L;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLinkman() {
        return linkman;
    }

    public void setLinkman(String linkman) {
        this.linkman = linkman;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public String getIndustry() {
        return industry;
    }

    public void setIndustry(String industry) {
        this.industry = industry;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getIsExample() {
        return isExample;
    }

    public void setIsExample(String isExample) {
        this.isExample = isExample;
    }

    public String getPic() {
        return pic;
    }

    public void setPic(String pic) {
        this.pic = pic;
    }

    public String getLongitude() {
        return longitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }

    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}