package com.nercita.platform.domain;

import com.nercita.framework.aspectj.lang.annotation.Excel;

import java.util.Date;

public class QaQuestion  {
    private static final long serialVersionUID = 1L;

    /** 问题ID */
    private Long id;
    private String userId;
    /** 标题 */
    private String title;
    /** 内容 */
    private String content;
    /** 分类 */
    private String category;
    /** 状态（0待回答，1满意，2不满意） */
    private String status;
    /** 回答内容 */
    private String answerContent;

    /** crop_varieties表id字段 */
    private Long cropVarietyId;

    private Date createTime;

    private Date answerTime;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAnswerContent() {
        return answerContent;
    }

    public void setAnswerContent(String answerContent) {
        this.answerContent = answerContent;
    }

    public Long getCropVarietyId() {
        return cropVarietyId;
    }

    public void setCropVarietyId(Long cropVarietyId) {
        this.cropVarietyId = cropVarietyId;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Date getAnswerTime() {
        return answerTime;
    }

    public void setAnswerTime(Date answerTime) {
        this.answerTime = answerTime;
    }
}
