package com.nercita.platform.domain;

import java.io.Serializable;

/**
 * base_idcard
 *
 * @author
 */
public class IdCard implements Serializable {
    private Integer id;

    /**
     * 姓名
     */
    private String name;

    /**
     * 身份证号码
     */
    private String code;

    /**
     * 性别
     */
    private String gender;

    /**
     * 出生年月
     */
    private String birthday;

    /**
     * 名族
     */
    private String nation;

    /**
     * 住址
     */
    private String address;

    /**
     * 签发日期
     */
    private String signDate;

    /**
     * 失效日期
     */
    private String expireDate;

    /**
     * 签发机关
     */
    private String department;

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

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getBirthday() {
        return birthday;
    }

    public void setBirthday(String birthday) {
        this.birthday = birthday;
    }

    public String getNation() {
        return nation;
    }

    public void setNation(String nation) {
        this.nation = nation;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getSignDate() {
        return signDate;
    }

    public void setSignDate(String signDate) {
        this.signDate = signDate;
    }

    public String getExpireDate() {
        return expireDate;
    }

    public void setExpireDate(String expireDate) {
        this.expireDate = expireDate;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}