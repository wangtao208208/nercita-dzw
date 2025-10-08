package com.nercita.platform.domain.bo;

import com.nercita.platform.domain.Expert;
import com.nercita.platform.domain.ServiceRecord;
import org.springframework.web.multipart.MultipartFile;

import java.io.Serializable;
import java.util.List;

public class ServiceRecordBo extends ServiceRecord implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String accountName;
	private String orgName;
	private String roleName;
	private String photo;
	private String products;
	private List<String> productList;
	private List<MultipartFile> fileup;
	private String province;
	private String city;
	private String county;
	private Long XzqhCode;
	private String pics_small;
	private String serviceArea;
	private Integer roleType;
	private boolean isPraise=false;
	private String accountUserName;
	private String nickname;
	private String username;
	private Expert expert;
	private String typeName;

	public Expert getExpert() {
		return expert;
	}

	public void setExpert(Expert expert) {
		this.expert = expert;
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
	public Integer getRoleType() {
		return roleType;
	}
	public void setRoleType(Integer roleType) {
		this.roleType = roleType;
	}
	public String getServiceArea() {
		return serviceArea;
	}
	public void setServiceArea(String serviceArea) {
		this.serviceArea = serviceArea;
	}
	public String getPics_small() {
		return pics_small;
	}
	public void setPics_small(String pics_small) {
		this.pics_small = pics_small;
	}
	public String getProducts() {
		return products;
	}
	public void setProducts(String products) {
		this.products = products;
	}
	public List<String> getProductList() {
		return productList;
	}
	public void setProductList(List<String> productList) {
		this.productList = productList;
	}
	public String getPhoto() {
		return photo;
	}
	public void setPhoto(String photo) {
		this.photo = photo;
	}
	public String getRoleName() {
		return roleName;
	}
	public void setRoleName(String roleName) {
		this.roleName = roleName;
	}
	public Long getXzqhCode() {
		return XzqhCode;
	}
	public void setXzqhCode(Long xzqhCode) {
		XzqhCode = xzqhCode;
	}
	public String getOrgName() {
		return orgName;
	}
	public void setOrgName(String orgName) {
		this.orgName = orgName;
	}
	public List<MultipartFile> getFileup() {
		return fileup;
	}
	public void setFileup(List<MultipartFile> fileup) {
		this.fileup = fileup;
	}
	public String getAccountName() {
		return accountName;
	}
	public void setAccountName(String accountName) {
		this.accountName = accountName;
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
	public String getAccountUserName() {
		return accountUserName;
	}
	public void setAccountUserName(String accountUserName) {
		this.accountUserName = accountUserName;
	}
	public boolean isPraise() {
		return isPraise;
	}
	public void setPraise(boolean isPraise) {
		this.isPraise = isPraise;
	}

	public String getTypeName(){
		if(getServicetype()!=null){
			if(getServicetype()==1)return "业务包村";
			if(getServicetype()==2)return "进村入户";
			if(getServicetype()==3)return "学习观摩";
			if(getServicetype()==4)return "技术培训";
			if(getServicetype()==5)return "技术咨询";
			if(getServicetype()==6)return "灾害应急";
			if(getServicetype()==7)return "购销服务";
			if(getServicetype()==8)return "政策宣传";
			if(getServicetype()==9)return "其他";
		}
		return null;
	}
}
