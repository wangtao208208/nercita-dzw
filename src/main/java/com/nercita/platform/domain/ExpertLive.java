package com.nercita.platform.domain;

import java.io.Serializable;
import java.util.Date;

/**
 * @author 
 * 专家直播表
 */
public class ExpertLive implements Serializable {
    private Integer id;

    /**
     * 直播主题
     */
    private String title;

    /**
     * 不能为空
     */
    private String roomno;

    /**
     * 创建人id,主持人
     */
    private Integer accountid;

    /**
     * 直播人
     */
    private String name;

    /**
     * 状态（1：直播中、2：直播预告、3直播结束、4点播（正在生成点播文件）、5回放(视频文件生成完成）、6时间到未开启直播，自动关闭）、7直播已删除
     */
    private Integer state;

    /**
     * 直播默认图片
     */
    private String picurl;

    /**
     * 直播开始时间
     */
    private Date livebegintime;

    /**
     * 直播结束时间
     */
    private Date liveendtime;

    /**
     * 预直播开始时间
     */
    private Date preparebegintime;

    /**
     * 预直播结束时间
     */
    private Date prepareendtime;

    /**
     * 视频地址
     */
    private String videourl;

    /**
     * 播放数
     */
    private Integer playcount;

    /**
     * 直播模式（1视频直播 2互动直播 3音频直播）
     */
    private Integer livemodel;

    /**
     * 排序
     */
    private Integer sort;

    /**
     * 行政区划code
     */
    private String xzqhcode;

    /**
     * 行业ID
     */
    private String industryid;

    /**
     * 创建时间
     */
    private Date createtime;

    /**
     * 直播模式（0是h5 ;  1是flash）
     */
    private Integer liveplay;

    /**
     * 直播文档
     */
    private String livefile;

    /**
     * 直播流地址
     */
    private String pushaddress;

    /**
     * 直播聊天房间号
     */
    private String chatid;

    /**
     * 回放用户id
     */
    private String vodid;

    /**
     * 生成回放任务ID
     */
    private String taskid;

    /**
     * 互动直播id
     */
    private String inavid;

    /**
     * 嘉宾ID
     */
    private String guests;

    /**
     * 单位
     */
    private String workunit;

    /**
     * 0手机端横屏，1手机端竖屏，2web端直播
     */
    private Integer status;

    /**
     * 专家头像
     */
    private String expertphoto;

    /**
     * 0普通，1轮播
     */
    private Integer istop;

    /**
     * 0默认展示；1不展示
     */
    private Integer isshow;

    /**
     * 直播简介
     */
    private String intro;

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

    public String getRoomno() {
        return roomno;
    }

    public void setRoomno(String roomno) {
        this.roomno = roomno;
    }

    public Integer getAccountid() {
        return accountid;
    }

    public void setAccountid(Integer accountid) {
        this.accountid = accountid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getState() {
        return state;
    }

    public void setState(Integer state) {
        this.state = state;
    }

    public String getPicurl() {
        return picurl;
    }

    public void setPicurl(String picurl) {
        this.picurl = picurl;
    }

    public Date getLivebegintime() {
        return livebegintime;
    }

    public void setLivebegintime(Date livebegintime) {
        this.livebegintime = livebegintime;
    }

    public Date getLiveendtime() {
        return liveendtime;
    }

    public void setLiveendtime(Date liveendtime) {
        this.liveendtime = liveendtime;
    }

    public Date getPreparebegintime() {
        return preparebegintime;
    }

    public void setPreparebegintime(Date preparebegintime) {
        this.preparebegintime = preparebegintime;
    }

    public Date getPrepareendtime() {
        return prepareendtime;
    }

    public void setPrepareendtime(Date prepareendtime) {
        this.prepareendtime = prepareendtime;
    }

    public String getVideourl() {
        return videourl;
    }

    public void setVideourl(String videourl) {
        this.videourl = videourl;
    }

    public Integer getPlaycount() {
        return playcount;
    }

    public void setPlaycount(Integer playcount) {
        this.playcount = playcount;
    }

    public Integer getLivemodel() {
        return livemodel;
    }

    public void setLivemodel(Integer livemodel) {
        this.livemodel = livemodel;
    }

    public Integer getSort() {
        return sort;
    }

    public void setSort(Integer sort) {
        this.sort = sort;
    }

    public String getXzqhcode() {
        return xzqhcode;
    }

    public void setXzqhcode(String xzqhcode) {
        this.xzqhcode = xzqhcode;
    }

    public String getIndustryid() {
        return industryid;
    }

    public void setIndustryid(String industryid) {
        this.industryid = industryid;
    }

    public Date getCreatetime() {
        return createtime;
    }

    public void setCreatetime(Date createtime) {
        this.createtime = createtime;
    }

    public Integer getLiveplay() {
        return liveplay;
    }

    public void setLiveplay(Integer liveplay) {
        this.liveplay = liveplay;
    }

    public String getLivefile() {
        return livefile;
    }

    public void setLivefile(String livefile) {
        this.livefile = livefile;
    }

    public String getPushaddress() {
        return pushaddress;
    }

    public void setPushaddress(String pushaddress) {
        this.pushaddress = pushaddress;
    }

    public String getChatid() {
        return chatid;
    }

    public void setChatid(String chatid) {
        this.chatid = chatid;
    }

    public String getVodid() {
        return vodid;
    }

    public void setVodid(String vodid) {
        this.vodid = vodid;
    }

    public String getTaskid() {
        return taskid;
    }

    public void setTaskid(String taskid) {
        this.taskid = taskid;
    }

    public String getInavid() {
        return inavid;
    }

    public void setInavid(String inavid) {
        this.inavid = inavid;
    }

    public String getGuests() {
        return guests;
    }

    public void setGuests(String guests) {
        this.guests = guests;
    }

    public String getWorkunit() {
        return workunit;
    }

    public void setWorkunit(String workunit) {
        this.workunit = workunit;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getExpertphoto() {
        return expertphoto;
    }

    public void setExpertphoto(String expertphoto) {
        this.expertphoto = expertphoto;
    }

    public Integer getIstop() {
        return istop;
    }

    public void setIstop(Integer istop) {
        this.istop = istop;
    }

    public Integer getIsshow() {
        return isshow;
    }

    public void setIsshow(Integer isshow) {
        this.isshow = isshow;
    }

    public String getIntro() {
        return intro;
    }

    public void setIntro(String intro) {
        this.intro = intro;
    }
}