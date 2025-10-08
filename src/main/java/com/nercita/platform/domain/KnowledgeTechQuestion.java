package com.nercita.platform.domain;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class KnowledgeTechQuestion implements Serializable {
	private static final long serialVersionUID = 1L;
    private Integer id;

    private Integer expertid;

    private Integer accountid;

    private String title;

    private Date createtime;

    protected String pics;

    private String address;

    private Integer parentid;

    private Integer state;

    private Integer typeid;

    private String keywords;

    private Integer xzqhcode;

    private Integer readcount;

    private String content;
    
    private String smallPics;
    
    private Integer isques;
    
    public Integer getIsques() {
		return isques;
	}

	public void setIsques(Integer isques) {
		this.isques = isques;
	}

	public Integer getAudiolen() {
		return audiolen;
	}

	public void setAudiolen(Integer audiolen) {
		this.audiolen = audiolen;
	}

	public Integer getVideolen() {
		return videolen;
	}

	public void setVideolen(Integer videolen) {
		this.videolen = videolen;
	}
	private Integer audiolen;

    private Integer videolen;
    
    private Integer istop;
    
    public Integer getIstop() {
		return istop;
	}

	public void setIstop(Integer istop) {
		this.istop = istop;
	}
	private String systemid;

    private String phonename;
    
    private boolean isdelete;    
    private Date deletetime;
    private Integer deleteaccountid;
    private Integer likeCount;
    private Integer replyCount;
    private Boolean isnothot;
    private String thumb;
    private Integer audit;
    private Integer auditaccoutid;
    private Date audittime;

    public Integer getAuditaccoutid() {
        return auditaccoutid;
    }

    public void setAuditaccoutid(Integer auditaccoutid) {
        this.auditaccoutid = auditaccoutid;
    }

    public Date getAudittime() {
        return audittime;
    }

    public void setAudittime(Date audittime) {
        this.audittime = audittime;
    }

    public Integer getAudit() {
        return audit;
    }

    public void setAudit(Integer audit) {
        this.audit = audit;
    }

    public String getThumb() {
        return thumb;
    }

    public void setThumb(String thumb) {
        this.thumb = thumb;
    }

	public boolean getIsdelete() {
		return isdelete;
	}

	public void setIsdelete(boolean isdelete) {
		this.isdelete = isdelete;
	}

	public Date getDeletetime() {
		return deletetime;
	}

	public void setDeletetime(Date deletetime) {
		this.deletetime = deletetime;
	}

	public Integer getDeleteaccountid() {
		return deleteaccountid;
	}

	public void setDeleteaccountid(Integer deleteaccountid) {
		this.deleteaccountid = deleteaccountid;
	}

	public Integer getLikeCount() {
		return likeCount;
	}

	public void setLikeCount(Integer likeCount) {
		this.likeCount = likeCount;
	}

	public Integer getReplyCount() {
		return replyCount;
	}

	public void setReplyCount(Integer replyCount) {
		this.replyCount = replyCount;
	}

	public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getExpertid() {
        return expertid;
    }

    public void setExpertid(Integer expertid) {
        this.expertid = expertid;
    }

    public Integer getAccountid() {
        return accountid;
    }

    public void setAccountid(Integer accountid) {
        this.accountid = accountid;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title == null ? null : title.trim();
    }

    public Date getCreatetime() {
        return createtime;
    }

    public void setCreatetime(Date createtime) {
        this.createtime = createtime;
    }

    public String getPics() {
        return pics;
    }

    public void setPics(String pics) {
        this.pics = pics == null ? null : pics.trim();
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address == null ? null : address.trim();
    }

    public Integer getParentid() {
        return parentid;
    }

    public void setParentid(Integer parentid) {
        this.parentid = parentid;
    }

    public Integer getState() {
        return state;
    }

    public void setState(Integer state) {
        this.state = state;
    }

    public Integer getTypeid() {
        return typeid;
    }

    public void setTypeid(Integer typeid) {
        this.typeid = typeid;
    }

    public String getKeywords() {
        return keywords;
    }

    public void setKeywords(String keywords) {
        this.keywords = keywords == null ? null : keywords.trim();
    }

    public Integer getXzqhcode() {
        return xzqhcode;
    }

    public void setXzqhcode(Integer xzqhcode) {
        this.xzqhcode = xzqhcode;
    }

    public Integer getReadcount() {
        return readcount;
    }

    public void setReadcount(Integer readcount) {
        this.readcount = readcount;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content == null ? null : content.trim();
    }
    
    public Boolean getIsnothot() {
		return isnothot;
	}

	public void setIsnothot(Boolean isnothot) {
		this.isnothot = isnothot;
	}

    public void getSmallPics(String pre){
    	
    }

	public String getSmallPics() {
		List<String> list = new ArrayList<String>();
    	if(this.pics!=null&&!"".equals(this.pics)){
    		String[] ps=this.pics.split(",");
    		for (int i = 0; i < ps.length; i++) {    			
    			String path = ps[i].substring(0,ps[i].lastIndexOf('/'))+"/small"+ps[i].substring(ps[i].lastIndexOf('/'));
    			list.add(path);
    		}
    	}
    	return org.apache.commons.lang.StringUtils.join(list,",");
	}

	public void setSmallPics(String smallPics) {
		this.smallPics = smallPics;
	}

	public String getSystemid() {
		if(systemid==null||systemid.equals("")){
			systemid="Mobile";
		}
		return systemid;
	}
	public void setSystemid(String systemid) {
		this.systemid = systemid;
	}
	public String getPhonename() {
		if(phonename==null||phonename.equals("")){
			return getSystemid();
		}
		return phonename;
	}
	public void setPhonename(String phonename) {
		this.phonename = phonename;
	}
}