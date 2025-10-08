package com.nercita.platform.domain.bo;

import java.io.Serializable;
import java.text.DecimalFormat;
import java.util.List;

/**
 * 统计
 * @author zht
 *
 */
public class CountBo implements Serializable{
	private Integer id;
	private String name;
	private Integer count=0;
	private Integer status=0;//1上升 0持平 -1下降
	private Integer sort;//排序
	private String province;
	private List<CountBo> bo;
	
	public List<CountBo> getBo() {
		return bo;
	}
	public void setBo(List<CountBo> bo) {
		this.bo = bo;
	}
	public String getProvince() {
		return province;
	}
	public void setProvince(String province) {
		this.province = province;
	}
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
	public Integer getCount() {
		return count;
	}
	public void setCount(Integer count) {
		this.count = count;
	}
	/**
	 * 给count规范格式为###,###,###
	 */
	public String getFormatNum(){
		if(this.count!=null){
			DecimalFormat df = new DecimalFormat("#,###");
			return df.format(this.count);
		}
		return "0";
	}
	public Integer getStatus() {
		return status;
	}
	public void setStatus(Integer status) {
		this.status = status;
	}
	public Integer getSort() {
		return sort;
	}
	public void setSort(Integer sort) {
		this.sort = sort;
	}
}