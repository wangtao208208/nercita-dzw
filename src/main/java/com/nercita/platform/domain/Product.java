package com.nercita.platform.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @author 
 * 商品信息
 */
public class Product implements Serializable {
    private Integer id;

    /**
     * 货号
     */
    private String productSn;

    /**
     * 商品名称
     */
    private String name;

    /**
     * 商品上传类型：1->积分商品  2->农技人员上传商品 3->电子奖章
     */
    private Integer typeId;

    /**
     * 商品类别 9等于清远商品
     */
    private Integer categoryId;

    /**
     * 多个，以逗号分隔
     */
    private String pics;

    /**
     * 排序
     */
    private Integer sort;

    /**
     * 销量
     */
    private Integer sales;

    /**
     * 价格（多少积分）
     */
    private BigDecimal price;

    /**
     * 市场价格（人民币）
     */
    private BigDecimal marketPrice;

    /**
     * 库存
     */
    private Integer stock;

    /**
     * 单位
     */
    private String unit;

    /**
     * 商品重量，默认为克
     */
    private BigDecimal weight;

    /**
     * 备注
     */
    private String note;

    /**
     * 是否热销商品：0->否；1->是
     */
    private Integer isHot;

    /**
     * 删除状态：0->未删除；1->已删除
     */
    private Integer isDelete;

    /**
     * 上架状态：0->下架；1->上架
     */
    private Integer status;

    /**
     * 审核状态：0->未审核；1->审核通过；2->审核未通过
     */
    private Integer auditStatus;

    /**
     * 添加时间
     */
    private Date createTime;

    /**
     * 添加人
     */
    private Integer accountId;

    /**
     * 联系人（仅农技员上传商品有该属性）
     */
    private String linkMan;

    /**
     * 联系电话（仅农技员上传商品有该属性）
     */
    private String linkPhone;

    /**
     * 产地（仅农技员上传商品有该属性）
     */
    private String address;

    /**
     * 行政区划代码
     */
    private String xzqhcode;

    private String categoryName;

    /**
     * 商品描述
     */
    private String description;

    private String video;

    private static final Long serialVersionUID = 1L;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getProductSn() {
        return productSn;
    }

    public void setProductSn(String productSn) {
        this.productSn = productSn;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getTypeId() {
        return typeId;
    }

    public void setTypeId(Integer typeId) {
        this.typeId = typeId;
    }

    public Integer getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Integer categoryId) {
        this.categoryId = categoryId;
    }

    public String getPics() {
        return pics;
    }

    public void setPics(String pics) {
        this.pics = pics;
    }

    public Integer getSort() {
        return sort;
    }

    public void setSort(Integer sort) {
        this.sort = sort;
    }

    public Integer getSales() {
        return sales;
    }

    public void setSales(Integer sales) {
        this.sales = sales;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public BigDecimal getMarketPrice() {
        return marketPrice;
    }

    public void setMarketPrice(BigDecimal marketPrice) {
        this.marketPrice = marketPrice;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public BigDecimal getWeight() {
        return weight;
    }

    public void setWeight(BigDecimal weight) {
        this.weight = weight;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public Integer getIsHot() {
        return isHot;
    }

    public void setIsHot(Integer isHot) {
        this.isHot = isHot;
    }

    public Integer getIsDelete() {
        return isDelete;
    }

    public void setIsDelete(Integer isDelete) {
        this.isDelete = isDelete;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Integer getAuditStatus() {
        return auditStatus;
    }

    public void setAuditStatus(Integer auditStatus) {
        this.auditStatus = auditStatus;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Integer getAccountId() {
        return accountId;
    }

    public void setAccountId(Integer accountId) {
        this.accountId = accountId;
    }

    public String getLinkMan() {
        return linkMan;
    }

    public void setLinkMan(String linkMan) {
        this.linkMan = linkMan;
    }

    public String getLinkPhone() {
        return linkPhone;
    }

    public void setLinkPhone(String linkPhone) {
        this.linkPhone = linkPhone;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getVideo() {
        return video;
    }

    public void setVideo(String video) {
        this.video = video;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }
}