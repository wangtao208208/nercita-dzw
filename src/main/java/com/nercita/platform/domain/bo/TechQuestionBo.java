package com.nercita.platform.domain.bo;

import com.nercita.platform.domain.KnowledgeTechQuestion;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class TechQuestionBo extends KnowledgeTechQuestion {
	private String accountName;
	private String nickname;
	private String username;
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

	private String accountPic;
	private String posttime;
	private boolean allowDelte=false;
	private Integer code;
	private String product;
	private Integer experttype;
	private String remarks;//备注
	private String expertypeName;
	private String classKey="";
	private String tags;
	private List<String> products;
	private List<String> tagss;
	private String cnnickname;
	private String cusername;
	
	public String getCusername() {
		return cusername;
	}

	public void setCusername(String cusername) {
		this.cusername = cusername;
	}

	public String getCnnickname() {
		return cnnickname;
	}

	public void setCnnickname(String cnnickname) {
		this.cnnickname = cnnickname;
	}

	public String getCncontent() {
		return cncontent;
	}

	public String getCnaccountid() {
		return cnaccountid;
	}

	public void setCnaccountid(String cnaccountid) {
		this.cnaccountid = cnaccountid;
	}

	private String cncontent;
	private Date cncreatetime;


	public Date getCncreatetime() {
		return cncreatetime;
	}

	public void setCncreatetime(Date cncreatetime) {
		this.cncreatetime = cncreatetime;
	}

	public void setCncontent(String cncontent) {
		this.cncontent = cncontent;
	}

	private String cnaccountid;

	public String getTags() {
		return tags;
	}

	public void setTags(String tags) {
		this.tags = tags;
	}

	public String getExpertypeName() {
		return expertypeName;
	}

	public void setExpertypeName(String expertypeName) {
		this.expertypeName = expertypeName;
	}

	public Integer getExperttype() {
		return experttype;
	}

	public void setExperttype(Integer experttype) {
		this.experttype = experttype;
	}

	public String getProduct() {
		return product;
	}

	public void setProduct(String product) {
		this.product = product;
	}

	public Integer getCode() {
		return code;
	}

	public void setCode(Integer code) {
		this.code = code;
	}
	
	public String getPosttime() {
		return posttime;
	}

	public void setPosttime(String posttime) {
		this.posttime = posttime;
	}

	public String getAccountName() {
		return accountName;
	}

	public void setAccountName(String accountName) {
		this.accountName = accountName;
	}

	public String getAccountPic() {
		return accountPic;
	}

	public void setAccountPic(String accountPic) {
		this.accountPic = accountPic;
	}

	public boolean isAllowDelte() {
		return allowDelte;
	}

	public void setAllowDelte(boolean allowDelte) {
		this.allowDelte = allowDelte;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getClassKey() {
		return classKey;
	}

	public void setClassKey(String classKey) {
		this.classKey = classKey;
	}

	public List<String> getProducts() {
		if (products == null){
			products = new ArrayList<String>();
		}
		return products;
	}

	public void setProducts(List<String> products) {
		this.products = products;
	}

	public List<String> getTagss() {
		if (tagss == null){
			tagss = new ArrayList<String>();
		}
		return tagss;
	}

	public void setTagss(List<String> tagss) {
		this.tagss = tagss;
	}

	
}
