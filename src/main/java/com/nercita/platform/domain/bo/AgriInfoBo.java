package com.nercita.platform.domain.bo;


import com.nercita.platform.domain.BaseAgriInfo;

import java.text.SimpleDateFormat;

public class AgriInfoBo extends BaseAgriInfo {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String accountName;
	private String nickname;
	private String username;
	private Long xzqhCode;
	private Integer ispublic;
	private String accountPic;

	public String getPhoto() {
		return photo;
	}

	public void setPhoto(String photo) {
		this.photo = photo;
	}

	public Integer getRole() {
		return role;
	}

	public void setRole(Integer role) {
		this.role = role;
	}

	public BaseAgriInfo getInfo() {
		return info;
	}

	public void setInfo(BaseAgriInfo info) {
		this.info = info;
	}

	public Integer getExperttype() {
		return experttype;
	}

	public void setExperttype(Integer experttype) {
		this.experttype = experttype;
	}

	private String photo;
	private Integer role;
	private BaseAgriInfo info;
	private Integer experttype;

	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public Integer getIspublic() {
		return ispublic;
	}
	public void setIspublic(Integer ispublic) {
		this.ispublic = ispublic;
	}
	public Long getXzqhCode() {
		return xzqhCode;
	}
	public void setXzqhCode(Long xzqhCode) {
		this.xzqhCode = xzqhCode;
	}
	public String getNickname() {
		return nickname;
	}
	public void setNickname(String nickname) {
		this.nickname = nickname;
	}
	public String getAccountName() {
		return accountName;
	}
	public void setAccountName(String accountName) {
		this.accountName = accountName;
	}
	public String getFmtDate(){
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy.MM.dd");
		return sdf.format(getCreatetime());
	}
	public String getTypename() {
		String[] list = {"","病虫草害","苗情 ","自然灾害 ","墒情 ","疫情"};
		if(this.getTypeid()!=null&&this.getTypeid()>0&&this.getTypeid()<6){
			return list[this.getTypeid()];
		}
		return "";
	}
	public void setTypename(String typename) {
	}
	public String getAccountPic() {
		return accountPic;
	}
	public void setAccountPic(String accountPic) {
		this.accountPic = accountPic;
	}
}
