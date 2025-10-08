package com.nercita.platform.domain.bo;



import com.nercita.platform.domain.system.SystemAccountScore;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;

public class SystemAccountScoreBo extends SystemAccountScore {
  
	private String username;
	private String nickname;
	private String metaName;
	private String time;
	private String metaKey;
	private String content;

	private Integer quesid;
	private Integer userid;
	private Integer role;
	private Integer roleType;
	private Integer experttype;
	private Integer xzqhcode;
	private String photo;
	private String address;
    private Integer scoreSort;//积分排名
    private String roleName;
    private String province;
	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}
	
	public String getTime() {
		if(super.getCreatetime() != null){
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			time = formatter.format(super.getCreatetime());
		}
		return time;
	}
	
	public void setTime(String time) {
		this.time = time;
	}

	@Override
	public String getMetaName() {
		return metaName;
	}
	
	@Override
	public void setMetaName(String metaName) {
		this.metaName = metaName;
	}

	public String getNickName() {
		return nickname;
	}

	public void setNickName(String nickname) {
		this.nickname = nickname;
	}

	public String getMetaKey() {
		return metaKey;
	}

	public void setMetaKey(String metaKey) {
		this.metaKey = metaKey;
	}

	public Integer getScoreSort() {
		return scoreSort;
	}

	public void setScoreSort(Integer scoreSort) {
		this.scoreSort = scoreSort;
	}

	public Integer getRole() {
		return role;
	}

	public void setRole(Integer role) {
		this.role = role;
	}

	public String getRoleName() {
		return roleName;
	}

	public void setRoleName(String roleName) {
		this.roleName = roleName;
	}

	public String getNickname() {
		return nickname;
	}

	public void setNickname(String nickname) {
		this.nickname = nickname;
	}

	public Integer getXzqhcode() {
		return xzqhcode;
	}

	public void setXzqhcode(Integer xzqhcode) {
		this.xzqhcode = xzqhcode;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public Integer getExperttype() {
		return experttype;
	}

	public void setExperttype(Integer experttype) {
		this.experttype = experttype;
	}

	public String getPhoto() {
		return photo;
	}

	public void setPhoto(String photo) {
		this.photo = photo;
	}

	@Override
	public Integer getUserid() {
		return userid;
	}

	@Override
	public void setUserid(Integer userid) {
		this.userid = userid;
	}

	public Integer getRoleType() {
		return roleType;
	}

	public void setRoleType(Integer roleType) {
		this.roleType = roleType;
	}
	/**
	 * 给count规范格式为###,###,###
	 */
	public String getFormatScore(){
		if(getScore()!=null){
			DecimalFormat df = new DecimalFormat("#,###");
			return df.format(this.getScore().intValue());
		}
		return "0";
	}

	public String getProvince() {
		return province;
	}

	public void setProvince(String province) {
		this.province = province;
	}

	public Integer getQuesid() {
		return quesid;
	}

	public void setQuesid(Integer quesid) {
		this.quesid = quesid;
	}
}
