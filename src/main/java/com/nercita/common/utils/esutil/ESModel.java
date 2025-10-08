package com.nercita.common.utils.esutil;

import java.io.Serializable;

public class ESModel implements Serializable {

    private static final long serialVersionUID = -2176331898295262935L;
    // String index(数据库), String type(表), String id(document一行数据id)

    // 类型type(表)
    private String type;
    // id(document一行数据id)
    private String id;
    // 实体对象
    private String jsonString;

    public ESModel(String type, String id, String jsonString) {
        this.id = id;
        this.type = type;
        this.jsonString = jsonString;
    }


    /**
     * 类型type(表名)
     */
    public String getType() {
        return type;
    }

    /**
     * 类型type(表名)
     */
    public void setType(String type) {
        this.type = type;
    }

    /**
     * id(document一行数据id)
     */
    public String getId() {
        return id;
    }

    /**
     * id(document一行数据id)
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * 数据json字符串
     */
    public String getJsonString() {
        return jsonString;
    }

    /**
     * 数据json字符串
     */
    public void setJsonString(String jsonString) {
        this.jsonString = jsonString;
    }

}
