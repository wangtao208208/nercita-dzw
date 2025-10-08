package com.nercita.platform.domain;


import java.util.Date;

/**
 * 作物品种实体类（对应 crop_varieties 表）
 */
public class CropVarieties {
    private String id;
    private String registrationNumber;
    private String cropType; //作物类型	比如水稻、小麦等
    private String varietyName; //品种名称
    private String applicant;
    private String breeder;
    private String varietyOrigin;
    private String characteristics;
    private String cultivationTechniques;
    private String suitablePlantingArea;
    private String precautions;
    private Date createtime;
    private Date updatetime;


    public Date getUpdatetime() {
        return updatetime;
    }

    public void setUpdatetime(Date updatetime) {
        this.updatetime = updatetime;
    }

    public Date getCreatetime() {
        return createtime;
    }

    public void setCreatetime(Date createtime) {
        this.createtime = createtime;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public String getCropType() {
        return cropType;
    }
    public void setCropType(String cropType) {
        this.cropType = cropType;
    }

    public String getVarietyName() {
        return varietyName;
    }

    public void setVarietyName(String varietyName) {
        this.varietyName = varietyName;
    }

    public String getApplicant() {
        return applicant;
    }

    public void setApplicant(String applicant) {
        this.applicant = applicant;
    }

    public String getBreeder() {
        return breeder;
    }

    public void setBreeder(String breeder) {
        this.breeder = breeder;
    }

    public String getVarietyOrigin() {
        return varietyOrigin;
    }

    public void setVarietyOrigin(String varietyOrigin) {
        this.varietyOrigin = varietyOrigin;
    }

    public String getCharacteristics() {
        return characteristics;
    }

    public void setCharacteristics(String characteristics) {
        this.characteristics = characteristics;
    }

    public String getCultivationTechniques() {
        return cultivationTechniques;
    }

    public void setCultivationTechniques(String cultivationTechniques) {
        this.cultivationTechniques = cultivationTechniques;
    }

    public String getSuitablePlantingArea() {
        return suitablePlantingArea;
    }

    public void setSuitablePlantingArea(String suitablePlantingArea) {
        this.suitablePlantingArea = suitablePlantingArea;
    }

    public String getPrecautions() {
        return precautions;
    }

    public void setPrecautions(String precautions) {
        this.precautions = precautions;
    }

}