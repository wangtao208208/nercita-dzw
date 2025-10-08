package com.nercita.platform.domain;

import java.io.Serializable;
import java.util.Date;

/**
 * sg_bug_disease
 * @author 
 */
public class SgBugDisease implements Serializable {
    private Integer id;

    /**
     * 名称
     */
    private String name;

    /**
     * 英文名称
     */
    private String engName;

    /**
     * 其他名称
     */
    private String otherNames;

    /**
     * 描述
     */
    private String description;

    /**
     * 图片，逗号隔开
     */
    private String pics;

    /**
     * 为害症状
     */
    private String symptoms;

    /**
     * 病原物
     */
    private String pathogens;

    /**
     * 侵染循环
     */
    private String infectionCycle;

    /**
     * 发生因素
     */
    private String driver;

    /**
     * 防治方法
     */
    private String prevention;

    /**
     * 杂草-形态特征
     */
    private String characteristic;

    /**
     * 杂草-发生特点
     */
    private String happen;

    /**
     * 杂草-地理分布
     */
    private String distribution;

    /**
     * 杂草-危害情况
     */
    private String harm;

    /**
     * 病害类型id
     */
    private Integer typeId;

    /**
     * 病害类型
     */
    private String typeName;

    /**
     * 点击量
     */
    private Integer readNum;

    /**
     * 行政区划code
     */
    private String xzqhCode;

    /**
     * 类型1病害2虫害
     */
    private Integer type;

    private Date createTime;

    private Integer userId;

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

    public String getEngName() {
        return engName;
    }

    public void setEngName(String engName) {
        this.engName = engName;
    }

    public String getOtherNames() {
        return otherNames;
    }

    public void setOtherNames(String otherNames) {
        this.otherNames = otherNames;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPics() {
        return pics;
    }

    public void setPics(String pics) {
        this.pics = pics;
    }

    public String getSymptoms() {
        return symptoms;
    }

    public void setSymptoms(String symptoms) {
        this.symptoms = symptoms;
    }

    public String getPathogens() {
        return pathogens;
    }

    public void setPathogens(String pathogens) {
        this.pathogens = pathogens;
    }

    public String getInfectionCycle() {
        return infectionCycle;
    }

    public void setInfectionCycle(String infectionCycle) {
        this.infectionCycle = infectionCycle;
    }

    public String getDriver() {
        return driver;
    }

    public void setDriver(String driver) {
        this.driver = driver;
    }

    public String getPrevention() {
        return prevention;
    }

    public void setPrevention(String prevention) {
        this.prevention = prevention;
    }

    public String getCharacteristic() {
        return characteristic;
    }

    public void setCharacteristic(String characteristic) {
        this.characteristic = characteristic;
    }

    public String getHappen() {
        return happen;
    }

    public void setHappen(String happen) {
        this.happen = happen;
    }

    public String getDistribution() {
        return distribution;
    }

    public void setDistribution(String distribution) {
        this.distribution = distribution;
    }

    public String getHarm() {
        return harm;
    }

    public void setHarm(String harm) {
        this.harm = harm;
    }

    public Integer getTypeId() {
        return typeId;
    }

    public void setTypeId(Integer typeId) {
        this.typeId = typeId;
    }

    public String getTypeName() {
        return typeName;
    }

    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }

    public Integer getReadNum() {
        return readNum;
    }

    public void setReadNum(Integer readNum) {
        this.readNum = readNum;
    }

    public String getXzqhCode() {
        return xzqhCode;
    }

    public void setXzqhCode(String xzqhCode) {
        this.xzqhCode = xzqhCode;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    @Override
    public boolean equals(Object that) {
        if (this == that) {
            return true;
        }
        if (that == null) {
            return false;
        }
        if (getClass() != that.getClass()) {
            return false;
        }
        SgBugDisease other = (SgBugDisease) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
            && (this.getName() == null ? other.getName() == null : this.getName().equals(other.getName()))
            && (this.getEngName() == null ? other.getEngName() == null : this.getEngName().equals(other.getEngName()))
            && (this.getOtherNames() == null ? other.getOtherNames() == null : this.getOtherNames().equals(other.getOtherNames()))
            && (this.getDescription() == null ? other.getDescription() == null : this.getDescription().equals(other.getDescription()))
            && (this.getPics() == null ? other.getPics() == null : this.getPics().equals(other.getPics()))
            && (this.getSymptoms() == null ? other.getSymptoms() == null : this.getSymptoms().equals(other.getSymptoms()))
            && (this.getPathogens() == null ? other.getPathogens() == null : this.getPathogens().equals(other.getPathogens()))
            && (this.getInfectionCycle() == null ? other.getInfectionCycle() == null : this.getInfectionCycle().equals(other.getInfectionCycle()))
            && (this.getDriver() == null ? other.getDriver() == null : this.getDriver().equals(other.getDriver()))
            && (this.getPrevention() == null ? other.getPrevention() == null : this.getPrevention().equals(other.getPrevention()))
            && (this.getCharacteristic() == null ? other.getCharacteristic() == null : this.getCharacteristic().equals(other.getCharacteristic()))
            && (this.getHappen() == null ? other.getHappen() == null : this.getHappen().equals(other.getHappen()))
            && (this.getDistribution() == null ? other.getDistribution() == null : this.getDistribution().equals(other.getDistribution()))
            && (this.getHarm() == null ? other.getHarm() == null : this.getHarm().equals(other.getHarm()))
            && (this.getTypeId() == null ? other.getTypeId() == null : this.getTypeId().equals(other.getTypeId()))
            && (this.getTypeName() == null ? other.getTypeName() == null : this.getTypeName().equals(other.getTypeName()))
            && (this.getReadNum() == null ? other.getReadNum() == null : this.getReadNum().equals(other.getReadNum()))
            && (this.getXzqhCode() == null ? other.getXzqhCode() == null : this.getXzqhCode().equals(other.getXzqhCode()))
            && (this.getType() == null ? other.getType() == null : this.getType().equals(other.getType()))
            && (this.getCreateTime() == null ? other.getCreateTime() == null : this.getCreateTime().equals(other.getCreateTime()))
            && (this.getUserId() == null ? other.getUserId() == null : this.getUserId().equals(other.getUserId()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
        result = prime * result + ((getName() == null) ? 0 : getName().hashCode());
        result = prime * result + ((getEngName() == null) ? 0 : getEngName().hashCode());
        result = prime * result + ((getOtherNames() == null) ? 0 : getOtherNames().hashCode());
        result = prime * result + ((getDescription() == null) ? 0 : getDescription().hashCode());
        result = prime * result + ((getPics() == null) ? 0 : getPics().hashCode());
        result = prime * result + ((getSymptoms() == null) ? 0 : getSymptoms().hashCode());
        result = prime * result + ((getPathogens() == null) ? 0 : getPathogens().hashCode());
        result = prime * result + ((getInfectionCycle() == null) ? 0 : getInfectionCycle().hashCode());
        result = prime * result + ((getDriver() == null) ? 0 : getDriver().hashCode());
        result = prime * result + ((getPrevention() == null) ? 0 : getPrevention().hashCode());
        result = prime * result + ((getCharacteristic() == null) ? 0 : getCharacteristic().hashCode());
        result = prime * result + ((getHappen() == null) ? 0 : getHappen().hashCode());
        result = prime * result + ((getDistribution() == null) ? 0 : getDistribution().hashCode());
        result = prime * result + ((getHarm() == null) ? 0 : getHarm().hashCode());
        result = prime * result + ((getTypeId() == null) ? 0 : getTypeId().hashCode());
        result = prime * result + ((getTypeName() == null) ? 0 : getTypeName().hashCode());
        result = prime * result + ((getReadNum() == null) ? 0 : getReadNum().hashCode());
        result = prime * result + ((getXzqhCode() == null) ? 0 : getXzqhCode().hashCode());
        result = prime * result + ((getType() == null) ? 0 : getType().hashCode());
        result = prime * result + ((getCreateTime() == null) ? 0 : getCreateTime().hashCode());
        result = prime * result + ((getUserId() == null) ? 0 : getUserId().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", name=").append(name);
        sb.append(", engName=").append(engName);
        sb.append(", otherNames=").append(otherNames);
        sb.append(", description=").append(description);
        sb.append(", pics=").append(pics);
        sb.append(", symptoms=").append(symptoms);
        sb.append(", pathogens=").append(pathogens);
        sb.append(", infectionCycle=").append(infectionCycle);
        sb.append(", driver=").append(driver);
        sb.append(", prevention=").append(prevention);
        sb.append(", characteristic=").append(characteristic);
        sb.append(", happen=").append(happen);
        sb.append(", distribution=").append(distribution);
        sb.append(", harm=").append(harm);
        sb.append(", typeId=").append(typeId);
        sb.append(", typeName=").append(typeName);
        sb.append(", readNum=").append(readNum);
        sb.append(", xzqhCode=").append(xzqhCode);
        sb.append(", type=").append(type);
        sb.append(", createTime=").append(createTime);
        sb.append(", userId=").append(userId);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}