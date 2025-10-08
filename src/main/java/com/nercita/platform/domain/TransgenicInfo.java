package com.nercita.platform.domain;

import java.util.Date;

public class TransgenicInfo {
    private Integer id;

    private String title;

    private Integer typeid;
    private Integer typeid2;
    private String source;

    private String author;

    public Integer getIstop() {
        return istop;
    }

    public void setIstop(Integer istop) {
        this.istop = istop;
    }

    private Integer istop;

    private String tag;

    private String pic;

    private String leadmsg;

    private String videofile;

    private Integer readcount;

    private Date createtime;

    private Integer accountid;

    public String getIndustry() {
        return industry;
    }

    public void setIndustry(String industry) {
        this.industry = industry;
    }

    private String industry;

    private String shareUrl;
    
    public String getShareUrl() {
		return shareUrl;
	}

	public void setShareUrl(String shareUrl) {
		this.shareUrl = shareUrl;
	}

	private String content;
    
    private String fulllinkurl;

    public Integer getTypeid2() {
        return typeid2;
    }

    public void setTypeid2(Integer typeid2) {
        this.typeid2 = typeid2;
    }

    private Integer reply;

    public Integer getReply() {
		return reply;
	}

	public void setReply(Integer reply) {
		this.reply = reply;
	}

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
        this.title = title == null ? null : title.trim();
    }

    public Integer getTypeid() {
        return typeid;
    }

    public void setTypeid(Integer typeid) {
        this.typeid = typeid;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source == null ? null : source.trim();
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author == null ? null : author.trim();
    }

    public String getTag() {
		return tag;
	}

	public void setTag(String tag) {
		this.tag = tag;
	}

	public String getPic() {
        return pic;
    }

    public void setPic(String pic) {
        this.pic = pic == null ? null : pic.trim();
    }

    public String getLeadmsg() {
        return leadmsg;
    }

    public void setLeadmsg(String leadmsg) {
        this.leadmsg = leadmsg == null ? null : leadmsg.trim();
    }

    public String getVideofile() {
        return videofile;
    }

    public void setVideofile(String videofile) {
        this.videofile = videofile == null ? null : videofile.trim();
    }

    public Integer getReadcount() {
        return readcount;
    }

    public void setReadcount(Integer readcount) {
        this.readcount = readcount;
    }

    public Date getCreatetime() {
        return createtime;
    }

    public void setCreatetime(Date createtime) {
        this.createtime = createtime;
    }

    public Integer getAccountid() {
        return accountid;
    }

    public void setAccountid(Integer accountid) {
        this.accountid = accountid;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content == null ? null : content.trim();
    }
    //1前沿 2要闻 3视频 4专题 5图说
    public String getTypename(){
    	if(this.typeid!=null){
    		switch (this.typeid) {
			case 1:return "前沿";
			case 2:return "要闻";
			case 3:return "视频";
			case 4:return "专题";
			case 5:return "图说";
			default:return null;
			}
    	}
    	return null;
    }

	public String getFulllinkurl() {
		return fulllinkurl;
	}

	public void setFulllinkurl(String fulllinkurl) {
		this.fulllinkurl = fulllinkurl;
	}
}