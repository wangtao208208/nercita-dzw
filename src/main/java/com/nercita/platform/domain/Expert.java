package com.nercita.platform.domain;

import java.io.Serializable;
import java.util.Date;

/**
 * @author 
 * 农技、专家信息表
 */
public class Expert implements Serializable {
    private Integer id;

    /**
     * 姓名
     */
    private String name;

    /**
     * 性别
     */
    private String sex;

    /**
     * 身份证号
     */
    private String idcardno;

    /**
     * 专家照片
     */
    private String photo;

    /**
     * 出生日期
     */
    private Date birthday;

    /**
     * 民族 
     */
    private String nationality;

    /**
     * 政治面貌
     */
    private String politics;

    /**
     * 学历
     */
    private String education;

    /**
     * 学位
     */
    private String degree;

    /**
     * 专家领域、农技人员岗位
     */
    private String majortype;

    /**
     * 我的关注领域
     */
    private String myattention;

    /**
     * 岗位
     */
    private String posts;

    /**
     * 专业技术职称 
     */
    private String tectitle;

    /**
     * 人员性质
     */
    private String position;

    /**
     * 编制外人员聘用期限
     */
    private String employtime;

    /**
     * 在岗情况
     */
    private String post;

    /**
     * 人员状态
     */
    private String state;

    /**
     * 进入本单位时间
     */
    private Date entrytime;

    /**
     * 离开单位时间
     */
    private Date quittime;

    /**
     * 从事的行业
     */
    private String industry;

    /**
     * 通讯地址
     */
    private String address;

    /**
     * 邮政编码
     */
    private String zipcode;

    /**
     * 手机
     */
    private String telephone;

    /**
     * 办公电话
     */
    private String officephone;

    /**
     * 传真
     */
    private String fax;

    /**
     * 电子邮箱
     */
    private String email;

    /**
     * QQ
     */
    private String qq;

    /**
     * 微信
     */
    private String wechat;

    /**
     * 工作单位
     */
    private String workunit;

    /**
     * 服务区域
     */
    private String servicearea;

    /**
     * 从事推广年限
     */
    private Integer promotedate;

    /**
     * 1专家  2农技人员  3特聘农技员 4示范主体
     */
    private Integer typeid;

    /**
     * 所属农技机构编号
     */
    private String organizationcode;

    /**
     * 问题类型id
     */
    private Integer questypeid;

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
     * 行政区划
     */
    private Integer xzqhcode;

    /**
     * 专家认证属性（0：未认证，1：普通专家，2：认证专家）
     */
    private Integer verify;

    /**
     * 负责品种
     */
    private String products;

    /**
     * 身份证正面
     */
    private String idcardfront;

    /**
     * 身份证反面
     */
    private String idcardback;

    /**
     * 0为正常（待节后替换）
     */
    private String backup;

    /**
     * 1农技系统导入人员;2注册人员
     */
    private Integer isimport;

    /**
     * 是否是产业体系
     */
    private Boolean isindustry;

    /**
     * 1首席科学技术  2岗位科学技术 3试验站站长
     */
    private Integer ischief;

    /**
     * 专家中文，便于首页进行全库搜索
     */
    private String boardindustry;

    /**
     * 产业类型
     */
    private Integer industrytype;

    /**
     * 问题领域ID1,2,3,4
     */
    private String questionfield;

    /**
     * 用户ID
     */
    private Integer accountid;

    /**
     * 机构级别(省、市、县)
     */
    private String orglevel;

    private String verifypic;

    private String verifyname;

    private Date verifydate;

    /**
     * 专家产业类别：0普通专家 1国家产业技术体系专家  2地方专家 3农技专家  4杰出人才 5社会化服务专家
     */
    private Integer partitiontype;

    /**
     * 用户状态(1正常用户/2注销/3审核中/5不认可该农技人员账号)Status等于6（表示地方管理员已进行删除操作，待部级管理员审核操作；Status等于7表示部级管理员同意地方管理员删除操作；Status等于1表示部级管理员退回地方管理员删除操作）
     */
    private Integer status;

    /**
     * 专家提问所需分数
     */
    private Float talkscore;

    /**
     * 专家被访问次数
     */
    private Integer responsespeed;

    /**
     * 专家被点赞的总数
     */
    private Float answerquality;

    /**
     * 答题总数
     */
    private Integer answernumber;

    /**
     * 社会化服务专家有效服务次数
     */
    private Integer answercount;

    /**
     * 社会化服务专家上传视频数量
     */
    private Integer videocount;

    /**
     * 评价总数
     */
    private Integer evaluationcount;

    /**
     * 问题总数
     */
    private Integer expertquescount;
    /**
     * 个人成就
     */
    private String desfulfilment;

    /**
     * 擅长领域
     */
    private String desfield;

    /**
     * 简介
     */
    private String description;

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

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getIdcardno() {
        return idcardno;
    }

    public void setIdcardno(String idcardno) {
        this.idcardno = idcardno;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public Date getBirthday() {
        return birthday;
    }

    public void setBirthday(Date birthday) {
        this.birthday = birthday;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public String getPolitics() {
        return politics;
    }

    public void setPolitics(String politics) {
        this.politics = politics;
    }

    public String getEducation() {
        return education;
    }

    public void setEducation(String education) {
        this.education = education;
    }

    public String getDegree() {
        return degree;
    }

    public void setDegree(String degree) {
        this.degree = degree;
    }

    public String getMajortype() {
        return majortype;
    }

    public void setMajortype(String majortype) {
        this.majortype = majortype;
    }

    public String getMyattention() {
        return myattention;
    }

    public void setMyattention(String myattention) {
        this.myattention = myattention;
    }

    public String getPosts() {
        return posts;
    }

    public void setPosts(String posts) {
        this.posts = posts;
    }

    public String getTectitle() {
        return tectitle;
    }

    public void setTectitle(String tectitle) {
        this.tectitle = tectitle;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getEmploytime() {
        return employtime;
    }

    public void setEmploytime(String employtime) {
        this.employtime = employtime;
    }

    public String getPost() {
        return post;
    }

    public void setPost(String post) {
        this.post = post;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public Date getEntrytime() {
        return entrytime;
    }

    public void setEntrytime(Date entrytime) {
        this.entrytime = entrytime;
    }

    public Date getQuittime() {
        return quittime;
    }

    public void setQuittime(Date quittime) {
        this.quittime = quittime;
    }

    public String getIndustry() {
        return industry;
    }

    public void setIndustry(String industry) {
        this.industry = industry;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getZipcode() {
        return zipcode;
    }

    public void setZipcode(String zipcode) {
        this.zipcode = zipcode;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getOfficephone() {
        return officephone;
    }

    public void setOfficephone(String officephone) {
        this.officephone = officephone;
    }

    public String getFax() {
        return fax;
    }

    public void setFax(String fax) {
        this.fax = fax;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getQq() {
        return qq;
    }

    public void setQq(String qq) {
        this.qq = qq;
    }

    public String getWechat() {
        return wechat;
    }

    public void setWechat(String wechat) {
        this.wechat = wechat;
    }

    public String getWorkunit() {
        return workunit;
    }

    public void setWorkunit(String workunit) {
        this.workunit = workunit;
    }

    public String getServicearea() {
        return servicearea;
    }

    public void setServicearea(String servicearea) {
        this.servicearea = servicearea;
    }

    public Integer getPromotedate() {
        return promotedate;
    }

    public void setPromotedate(Integer promotedate) {
        this.promotedate = promotedate;
    }

    public Integer getTypeid() {
        return typeid;
    }

    public void setTypeid(Integer typeid) {
        this.typeid = typeid;
    }

    public String getOrganizationcode() {
        return organizationcode;
    }

    public void setOrganizationcode(String organizationcode) {
        this.organizationcode = organizationcode;
    }

    public Integer getQuestypeid() {
        return questypeid;
    }

    public void setQuestypeid(Integer questypeid) {
        this.questypeid = questypeid;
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

    public Integer getVerify() {
        return verify;
    }

    public void setVerify(Integer verify) {
        this.verify = verify;
    }

    public String getProducts() {
        return products;
    }

    public void setProducts(String products) {
        this.products = products;
    }

    public String getIdcardfront() {
        return idcardfront;
    }

    public void setIdcardfront(String idcardfront) {
        this.idcardfront = idcardfront;
    }

    public String getIdcardback() {
        return idcardback;
    }

    public void setIdcardback(String idcardback) {
        this.idcardback = idcardback;
    }

    public String getBackup() {
        return backup;
    }

    public void setBackup(String backup) {
        this.backup = backup;
    }

    public Integer getIsimport() {
        return isimport;
    }

    public void setIsimport(Integer isimport) {
        this.isimport = isimport;
    }

    public Boolean getIsindustry() {
        return isindustry;
    }

    public void setIsindustry(Boolean isindustry) {
        this.isindustry = isindustry;
    }

    public Integer getIschief() {
        return ischief;
    }

    public void setIschief(Integer ischief) {
        this.ischief = ischief;
    }

    public String getBoardindustry() {
        return boardindustry;
    }

    public void setBoardindustry(String boardindustry) {
        this.boardindustry = boardindustry;
    }

    public Integer getIndustrytype() {
        return industrytype;
    }

    public void setIndustrytype(Integer industrytype) {
        this.industrytype = industrytype;
    }

    public String getQuestionfield() {
        return questionfield;
    }

    public void setQuestionfield(String questionfield) {
        this.questionfield = questionfield;
    }

    public Integer getAccountid() {
        return accountid;
    }

    public void setAccountid(Integer accountid) {
        this.accountid = accountid;
    }

    public String getOrglevel() {
        return orglevel;
    }

    public void setOrglevel(String orglevel) {
        this.orglevel = orglevel;
    }

    public String getVerifypic() {
        return verifypic;
    }

    public void setVerifypic(String verifypic) {
        this.verifypic = verifypic;
    }

    public String getVerifyname() {
        return verifyname;
    }

    public void setVerifyname(String verifyname) {
        this.verifyname = verifyname;
    }

    public Date getVerifydate() {
        return verifydate;
    }

    public void setVerifydate(Date verifydate) {
        this.verifydate = verifydate;
    }

    public Integer getPartitiontype() {
        return partitiontype;
    }

    public void setPartitiontype(Integer partitiontype) {
        this.partitiontype = partitiontype;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Float getTalkscore() {
        return talkscore;
    }

    public void setTalkscore(Float talkscore) {
        this.talkscore = talkscore;
    }

    public Integer getResponsespeed() {
        return responsespeed;
    }

    public void setResponsespeed(Integer responsespeed) {
        this.responsespeed = responsespeed;
    }

    public Float getAnswerquality() {
        return answerquality;
    }

    public void setAnswerquality(Float answerquality) {
        this.answerquality = answerquality;
    }

    public Integer getAnswernumber() {
        return answernumber;
    }

    public void setAnswernumber(Integer answernumber) {
        this.answernumber = answernumber;
    }

    public Integer getAnswercount() {
        return answercount;
    }

    public void setAnswercount(Integer answercount) {
        this.answercount = answercount;
    }

    public Integer getVideocount() {
        return videocount;
    }

    public void setVideocount(Integer videocount) {
        this.videocount = videocount;
    }

    public Integer getEvaluationcount() {
        return evaluationcount;
    }

    public void setEvaluationcount(Integer evaluationcount) {
        this.evaluationcount = evaluationcount;
    }

    public Integer getExpertquescount() {
        return expertquescount;
    }

    public void setExpertquescount(Integer expertquescount) {
        this.expertquescount = expertquescount;
    }

    public String getDesfulfilment() {
        return desfulfilment;
    }

    public void setDesfulfilment(String desfulfilment) {
        this.desfulfilment = desfulfilment;
    }

    public String getDesfield() {
        return desfield;
    }

    public void setDesfield(String desfield) {
        this.desfield = desfield;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

}