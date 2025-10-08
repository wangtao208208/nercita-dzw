package com.nercita.platform.domain;

import java.io.Serializable;
import java.util.Date;

/**
 * @author 
 * 供需大厅表
 */
public class Demand implements Serializable {
    /**
     * 自增ID
     */
    private Integer id;

    /**
     * 标题
     */
    private String title;

    /**
     * 价格单位
     */
    private String unit;

    /**
     * 供需数量
     */
    private String supplydemandnumber;

    /**
     * 计量单位
     */
    private String numberunit;

    /**
     * 价格
     */
    private Float price;

    /**
     * 图片
     */
    private String images;

    /**
     * 描述
     */
    private String content;

    /**
     * 联系电话
     */
    private String telphone;

    /**
     * 发布地址
     */
    private String address;

    /**
     * 行政区划code
     */
    private String xzqhcode;

    /**
     * 创建时间
     */
    private Date createdate;

    /**
     * 联系人
     */
    private String contact;

    /**
     * 用户id
     */
    private Integer accountid;

    /**
     * 经度
     */
    private String longitude;

    /**
     * 纬度
     */
    private String latitude;

    /**
     * 开始时间
     */
    private Date starttime;

    /**
     * 结束时间
     */
    private Date endtime;

    /**
     * 0正常，1删除, 2下架状态
     */
    private Integer isdelete;

    /**
     * 服务面积
     */
    private Float servicearea;

    /**
     * 需求类型1农投品，2农产品，3社会化服务
     */
    private Integer typeid;

    /**
     * 品种类别
     */
    private String cropsid;

    /**
     * 浏览量
     */
    private Integer views;

    private String simulation;

    /**
     * 发布人名称
     */
    private String servicename;

    /**
     * 类型0供应1需求
     */
    private Integer type;

    /**
     * 服务区域
     */
    private String serviceregion;

    /**
     * 品种名称
     */
    private String demandname;

    /**
     * 需求类型
     */
    private Integer demandtype;

    /**
     * 简介
     */
    private String synopsis;

    /**
     * 品种名称
     */
    private String cropsname;

    /**
     * 产业id
     */
    private Integer pid;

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

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getSupplydemandnumber() {
        return supplydemandnumber;
    }

    public void setSupplydemandnumber(String supplydemandnumber) {
        this.supplydemandnumber = supplydemandnumber;
    }

    public Float getPrice() {
        return price;
    }

    public void setPrice(Float price) {
        this.price = price;
    }

    public String getImages() {
        return images;
    }

    public void setImages(String images) {
        this.images = images;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getTelphone() {
        return telphone;
    }

    public void setTelphone(String telphone) {
        this.telphone = telphone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getXzqhcode() {
        return xzqhcode;
    }

    public void setXzqhcode(String xzqhcode) {
        this.xzqhcode = xzqhcode;
    }

    public Date getCreatedate() {
        return createdate;
    }

    public void setCreatedate(Date createdate) {
        this.createdate = createdate;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public Integer getAccountid() {
        return accountid;
    }

    public void setAccountid(Integer accountid) {
        this.accountid = accountid;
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

    public Integer getIsdelete() {
        return isdelete;
    }

    public void setIsdelete(Integer isdelete) {
        this.isdelete = isdelete;
    }

    public Float getServicearea() {
        return servicearea;
    }

    public void setServicearea(Float servicearea) {
        this.servicearea = servicearea;
    }

    public Integer getTypeid() {
        return typeid;
    }

    public void setTypeid(Integer typeid) {
        this.typeid = typeid;
    }

    public String getCropsid() {
        return cropsid;
    }

    public void setCropsid(String cropsid) {
        this.cropsid = cropsid;
    }

    public Integer getViews() {
        return views;
    }

    public void setViews(Integer views) {
        this.views = views;
    }

    public String getSimulation() {
        return simulation;
    }

    public void setSimulation(String simulation) {
        this.simulation = simulation;
    }

    public String getServicename() {
        return servicename;
    }

    public void setServicename(String servicename) {
        this.servicename = servicename;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public String getServiceregion() {
        return serviceregion;
    }

    public void setServiceregion(String serviceregion) {
        this.serviceregion = serviceregion;
    }

    public String getDemandname() {
        return demandname;
    }

    public void setDemandname(String demandname) {
        this.demandname = demandname;
    }

    public Integer getDemandtype() {
        return demandtype;
    }

    public void setDemandtype(Integer demandtype) {
        this.demandtype = demandtype;
    }

    public String getSynopsis() {
        return synopsis;
    }

    public void setSynopsis(String synopsis) {
        this.synopsis = synopsis;
    }

    public String getCropsname() {
        return cropsname;
    }

    public void setCropsname(String cropsname) {
        this.cropsname = cropsname;
    }

    public Integer getPid() {
        return pid;
    }

    public void setPid(Integer pid) {
        this.pid = pid;
    }

    public String getNumberunit() {
        return numberunit;
    }

    public void setNumberunit(String numberunit) {
        this.numberunit = numberunit;
    }
}