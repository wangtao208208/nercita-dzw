package com.nercita.platform.domain;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * pest_disease_info
 * @author 
 */
public class PestDiseaseInfo implements Serializable {
    private Integer id;

    /**
     * 病状名
     */
    private String name;

    /**
     * 病状特征
     */
    private String feature;

    /**
     * 原因
     */
    private String reation;

    /**
     * 防治
     */
    private String prevention;

    /**
     * 封面图
     */
    private String coverPic;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 添加人
     */
    private String addMan;

    /**
     * 关联类型
     */
    private Integer linkPlantType;

    /**
     * 关联作物
     */
    private Integer linkPlant;

    /**
     * 图片列表
     */
//    private List<BasicAnnex> annexlist;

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

    public String getFeature() {
        return feature;
    }

    public void setFeature(String feature) {
        this.feature = feature;
    }

    public String getReation() {
        return reation;
    }

    public void setReation(String reation) {
        this.reation = reation;
    }

    public String getPrevention() {
        return prevention;
    }

    public void setPrevention(String prevention) {
        this.prevention = prevention;
    }

    public String getCoverPic() {
        return coverPic;
    }

    public void setCoverPic(String coverPic) {
        this.coverPic = coverPic;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public String getAddMan() {
        return addMan;
    }

    public void setAddMan(String addMan) {
        this.addMan = addMan;
    }

    public Integer getLinkPlantType() {
        return linkPlantType;
    }

    public void setLinkPlantType(Integer linkPlantType) {
        this.linkPlantType = linkPlantType;
    }

    public Integer getLinkPlant() {
        return linkPlant;
    }

    public void setLinkPlant(Integer linkPlant) {
        this.linkPlant = linkPlant;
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
        PestDiseaseInfo other = (PestDiseaseInfo) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
            && (this.getName() == null ? other.getName() == null : this.getName().equals(other.getName()))
            && (this.getFeature() == null ? other.getFeature() == null : this.getFeature().equals(other.getFeature()))
            && (this.getReation() == null ? other.getReation() == null : this.getReation().equals(other.getReation()))
            && (this.getPrevention() == null ? other.getPrevention() == null : this.getPrevention().equals(other.getPrevention()))
            && (this.getCoverPic() == null ? other.getCoverPic() == null : this.getCoverPic().equals(other.getCoverPic()))
            && (this.getCreateTime() == null ? other.getCreateTime() == null : this.getCreateTime().equals(other.getCreateTime()))
            && (this.getAddMan() == null ? other.getAddMan() == null : this.getAddMan().equals(other.getAddMan()))
            && (this.getLinkPlantType() == null ? other.getLinkPlantType() == null : this.getLinkPlantType().equals(other.getLinkPlantType()))
            && (this.getLinkPlant() == null ? other.getLinkPlant() == null : this.getLinkPlant().equals(other.getLinkPlant()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
        result = prime * result + ((getName() == null) ? 0 : getName().hashCode());
        result = prime * result + ((getFeature() == null) ? 0 : getFeature().hashCode());
        result = prime * result + ((getReation() == null) ? 0 : getReation().hashCode());
        result = prime * result + ((getPrevention() == null) ? 0 : getPrevention().hashCode());
        result = prime * result + ((getCoverPic() == null) ? 0 : getCoverPic().hashCode());
        result = prime * result + ((getCreateTime() == null) ? 0 : getCreateTime().hashCode());
        result = prime * result + ((getAddMan() == null) ? 0 : getAddMan().hashCode());
        result = prime * result + ((getLinkPlantType() == null) ? 0 : getLinkPlantType().hashCode());
        result = prime * result + ((getLinkPlant() == null) ? 0 : getLinkPlant().hashCode());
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
        sb.append(", feature=").append(feature);
        sb.append(", reation=").append(reation);
        sb.append(", prevention=").append(prevention);
        sb.append(", coverPic=").append(coverPic);
        sb.append(", createTime=").append(createTime);
        sb.append(", addMan=").append(addMan);
        sb.append(", linkPlantType=").append(linkPlantType);
        sb.append(", linkPlant=").append(linkPlant);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
//
//    public List<BasicAnnex> getAnnexlist() {
//        return annexlist;
//    }

//    public void setAnnexlist(List<BasicAnnex> annexlist) {
//        this.annexlist = annexlist;
//    }
}