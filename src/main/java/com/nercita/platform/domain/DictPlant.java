package com.nercita.platform.domain;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

/**
 * dict_plant
 *
 * @author
 */
public class DictPlant implements Serializable {
    private Integer id;

    /**
     * 植物名
     */
    private String name;

    /**
     * 添加时间
     */
    private Date createTime;

    /**
     * 封面图
     */
    private String coverPic;

    /**
     * 描述
     */
    private String description;

    /**
     * 排序
     */
    private Integer sort;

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

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public String getCoverPic() {
        return coverPic;
    }

    public void setCoverPic(String coverPic) {
        this.coverPic = coverPic;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getSort() {
        return sort;
    }

    public void setSort(Integer sort) {
        this.sort = sort;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DictPlant dictPlant = (DictPlant) o;
        return Objects.equals(id, dictPlant.id) && Objects.equals(name, dictPlant.name) && Objects.equals(createTime, dictPlant.createTime) && Objects.equals(coverPic, dictPlant.coverPic) && Objects.equals(description, dictPlant.description) && Objects.equals(sort, dictPlant.sort);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, createTime, coverPic, description, sort);
    }

    @Override
    public String toString() {
        return "DictPlant{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", createTime=" + createTime +
                ", coverPic='" + coverPic + '\'' +
                ", description='" + description + '\'' +
                ", sort=" + sort +
                '}';
    }
}