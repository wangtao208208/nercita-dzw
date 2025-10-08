package com.nercita.platform.domain.system;

import java.io.Serializable;
import java.util.Date;

/**
 * @author 
 * 系统账户表
 */
public class SystemAccount implements Serializable {

    public boolean isRoot() {
        return isRoot(this.role);
    }

    public static boolean isRoot(Integer role) {
        return role != null && role == 30004L;
    }

    private Long id;

    /**
     * 账号
     */
    private String username;

    /**
     * 昵称
     */
    private String nickname;

    /**
     * 邮件
     */
    private String email;

    /**
     * 密码
     */
    private String password;

    /**
     * 原始密码
     */
    private String originalpass;

    /**
     * 注册时间
     */
    private Date registertime;

    /**
     * 最后登录时间
     */
    private Date lastlogintime;

    /**
     * 1启用/0禁用/2注销/3禁言/4禁止问答/5禁止意见反馈/6注册待审核/7审核未通过/8被地方管理员删除
     */
    private Integer isenabled;

    /**
     * 对应社员信息(档案)表/技术团队表ID
     */
    private Integer userid;

    /**
     * 连续登陆天数
     */
    private Integer loginnum;

    /**
     * 总登陆次数
     */
    private Integer allloginnum;

    /**
     * 创建时间
     */
    private Date createtime;

    /**
     * 省
     */
    private String province;

    /**
     * 市
     */
    private String city;

    /**
     * 县
     */
    private String county;

    /**
     * 省市县外键-dict_position
     */
    private Integer xzqhcode;

    /**
     * 总积分
     */
    private Float score;

    private Float hscore;

    /**
     * 历史积分排名
     */
    private Integer hrank;

    private String tocken;

    /**
     * 角色id-30005特聘农技员 30006示范主体
     */
    private Integer role;

    /**
     * 账户头像（与用户表里照片一致）
     */
    private String photo;

    /**
     * 1专家/2农技人员3特聘农技员4示范主体
     */
    private Integer experttype;

    private Float shopcost;

    private Integer servicecount;

    private Integer questioncount;

    private Integer replycount;

    private Integer commentscount;

    private Integer likecount;

    private Integer agricount;

    /**
     * 99隆平用户 370农技汇，江苏320， 202安徽农大用户, 农业网:537,110117平谷互联农业用户
     */
    private Integer userarea;

    private Integer identitycode;

    /**
     * 昨日积分(根据积分明细计算得出)
     */
    private Integer lastdayscore;

    /**
     * 手机号码
     */
    private String telphone;

    /**
     * 多重角色对应Role Code
     */
    private Integer multirole;

    /**
     * 如果有多重身份，则记录管理账号Id
     */
    private Integer departid;

    /**
     * 默认为0；1APP登录；2web平台登录；3其他登录;
     */
    private Integer loginway;

    private Integer islive;

    private Integer loginday;

    private static final long serialVersionUID = 1L;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getOriginalpass() {
        return originalpass;
    }

    public void setOriginalpass(String originalpass) {
        this.originalpass = originalpass;
    }

    public Date getRegistertime() {
        return registertime;
    }

    public void setRegistertime(Date registertime) {
        this.registertime = registertime;
    }

    public Date getLastlogintime() {
        return lastlogintime;
    }

    public void setLastlogintime(Date lastlogintime) {
        this.lastlogintime = lastlogintime;
    }

    public Integer getIsenabled() {
        return isenabled;
    }

    public void setIsenabled(Integer isenabled) {
        this.isenabled = isenabled;
    }

    public Integer getUserid() {
        return userid;
    }

    public void setUserid(Integer userid) {
        this.userid = userid;
    }

    public Integer getLoginnum() {
        return loginnum;
    }

    public void setLoginnum(Integer loginnum) {
        this.loginnum = loginnum;
    }

    public Integer getAllloginnum() {
        return allloginnum;
    }

    public void setAllloginnum(Integer allloginnum) {
        this.allloginnum = allloginnum;
    }

    public Date getCreatetime() {
        return createtime;
    }

    public void setCreatetime(Date createtime) {
        this.createtime = createtime;
    }

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCounty() {
        return county;
    }

    public void setCounty(String county) {
        this.county = county;
    }

    public Integer getXzqhcode() {
        return xzqhcode;
    }

    public void setXzqhcode(Integer xzqhcode) {
        this.xzqhcode = xzqhcode;
    }

    public Float getScore() {
        return score;
    }

    public void setScore(Float score) {
        this.score = score;
    }

    public Float getHscore() {
        return hscore;
    }

    public void setHscore(Float hscore) {
        this.hscore = hscore;
    }

    public Integer getHrank() {
        return hrank;
    }

    public void setHrank(Integer hrank) {
        this.hrank = hrank;
    }

    public String getTocken() {
        return tocken;
    }

    public void setTocken(String tocken) {
        this.tocken = tocken;
    }

    public Integer getRole() {
        return role;
    }

    public void setRole(Integer role) {
        this.role = role;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public Integer getExperttype() {
        return experttype;
    }

    public void setExperttype(Integer experttype) {
        this.experttype = experttype;
    }

    public Float getShopcost() {
        return shopcost;
    }

    public void setShopcost(Float shopcost) {
        this.shopcost = shopcost;
    }

    public Integer getServicecount() {
        return servicecount;
    }

    public void setServicecount(Integer servicecount) {
        this.servicecount = servicecount;
    }

    public Integer getQuestioncount() {
        return questioncount;
    }

    public void setQuestioncount(Integer questioncount) {
        this.questioncount = questioncount;
    }

    public Integer getReplycount() {
        return replycount;
    }

    public void setReplycount(Integer replycount) {
        this.replycount = replycount;
    }

    public Integer getCommentscount() {
        return commentscount;
    }

    public void setCommentscount(Integer commentscount) {
        this.commentscount = commentscount;
    }

    public Integer getLikecount() {
        return likecount;
    }

    public void setLikecount(Integer likecount) {
        this.likecount = likecount;
    }

    public Integer getAgricount() {
        return agricount;
    }

    public void setAgricount(Integer agricount) {
        this.agricount = agricount;
    }

    public Integer getUserarea() {
        return userarea;
    }

    public void setUserarea(Integer userarea) {
        this.userarea = userarea;
    }

    public Integer getIdentitycode() {
        return identitycode;
    }

    public void setIdentitycode(Integer identitycode) {
        this.identitycode = identitycode;
    }

    public Integer getLastdayscore() {
        return lastdayscore;
    }

    public void setLastdayscore(Integer lastdayscore) {
        this.lastdayscore = lastdayscore;
    }

    public String getTelphone() {
        return telphone;
    }

    public void setTelphone(String telphone) {
        this.telphone = telphone;
    }

    public Integer getMultirole() {
        return multirole;
    }

    public void setMultirole(Integer multirole) {
        this.multirole = multirole;
    }

    public Integer getDepartid() {
        return departid;
    }

    public void setDepartid(Integer departid) {
        this.departid = departid;
    }

    public Integer getLoginway() {
        return loginway;
    }

    public void setLoginway(Integer loginway) {
        this.loginway = loginway;
    }

    public Integer getIslive() {
        return islive;
    }

    public void setIslive(Integer islive) {
        this.islive = islive;
    }

    public Integer getLoginday() {
        return loginday;
    }

    public void setLoginday(Integer loginday) {
        this.loginday = loginday;
    }
}