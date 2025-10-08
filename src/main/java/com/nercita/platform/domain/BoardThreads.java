package com.nercita.platform.domain;

import java.io.Serializable;
import java.util.Date;

/**
 * 
 * @author 尚泽宇 2017-9-6
 *
 */
public class BoardThreads implements Serializable {
    
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private Integer id;/*编号，自增*/

    private String title;/*主题名称*/

    private Integer forumid;/*版块编号*/

    private String fileurls;/*附件编号（多个逗号隔开）*/

    private Integer typeid;/*帖子类别（主题类别表）*/

    private Integer toplevel;/*置顶级别（不置顶默认为0,本版置顶1，社区置顶2，全站置顶3）*/

    private Boolean isdigest;/*是否精华帖*/

    private Boolean isrecommend;/*是否推荐贴*/

    private Integer readcount;/*阅读量*/

    private Integer replycount;/*回复数*/

    private Integer state;/*帖子状态（1打开、2结贴、0删除）*/

    private Integer accountid;/*发帖人编号*/

    private String accountname;/*发帖人昵称*/

    private Date createtime;/*创建时间*/

    private String content;/*主题内容*/

    public Integer getAdopt() {
        return adopt;
    }

    public void setAdopt(Integer adopt) {
        this.adopt = adopt;
    }

    private Integer adopt;
    
    private Integer pointpraise;/*点赞数*/
    
    public String getThumb() {
		return thumb;
	}

	public void setThumb(String thumb) {
		this.thumb = thumb;
	}

	private String thumb;
	
	private String sourcename;
    
    public String getSourcename() {
		return sourcename;
	}

	public void setSourcename(String sourcename) {
		this.sourcename = sourcename;
	}

	/**
     * 尚泽宇 2017-9-8 增加字段判断是否有图片视频文件
     */
   /* private Boolean includePics = false;是否有图片
    
    private Boolean includeVideos = false;是否有视频
    
    private Boolean includeFiles = false;是否有文件*/
    /**
     * 尚泽宇  2017-9-11 增加所属主贴和父贴节点
     */
    private Integer rootid;/*所属主贴id*/
    
    private Integer parentid;/*所属父节点id*/
    
    private String images;/*图片*/
    
    private String videos;/*视频*/
    
    private String files;/*附件*/
    
    private String videopics;
    
    private Date replytime;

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

    public Integer getForumid() {
        return forumid;
    }

    public void setForumid(Integer forumid) {
        this.forumid = forumid;
    }

    public String getFileurls() {
    	/**
    	 * 尚泽宇 2017-9-8
    	 * 同时更新三个变量就你了 尝试第一次
    	 *//*
    	if (fileurls!=null && !"".equals(fileurls)) {
    		String[] list = fileurls.split(",");
    		if (list.length>0) {
				for (String string : list) {
					String suffix = string.substring(string.lastIndexOf(".")+1).toLowerCase();
					//确定是不是图片
					if(suffix.equals("jpg")||suffix.equals("png")||suffix.equals("jpeg")){
						setIncludePics(true);
					}else if (suffix.equals("avi")||suffix.equals("mp4")||suffix.equals("wmv")) {
						setIncludeVideos(true);
					}else{
						setIncludeFiles(true);
					}
					
				}
			}
		}*/
        return fileurls;
    }
    

    public void setFileurls(String fileurls) {
        this.fileurls = fileurls == null ? null : fileurls.trim();
    }

    public Integer getTypeid() {
        return typeid;
    }

    public void setTypeid(Integer typeid) {
        this.typeid = typeid;
    }

    public Integer getToplevel() {
        return toplevel;
    }

    public void setToplevel(Integer toplevel) {
        this.toplevel = toplevel;
    }

    public Boolean getIsdigest() {
        return isdigest;
    }

    public void setIsdigest(Boolean isdigest) {
        this.isdigest = isdigest;
    }

    public Boolean getIsrecommend() {
        return isrecommend;
    }

    public void setIsrecommend(Boolean isrecommend) {
        this.isrecommend = isrecommend;
    }

    public Integer getReadcount() {
        return readcount;
    }

    public void setReadcount(Integer readcount) {
        this.readcount = readcount;
    }

    public Integer getReplycount() {
        return replycount;
    }

    public void setReplycount(Integer replycount) {
        this.replycount = replycount;
    }

    public Integer getState() {
        return state;
    }

    public void setState(Integer state) {
        this.state = state;
    }

    public Integer getAccountid() {
        return accountid;
    }

    public void setAccountid(Integer accountid) {
        this.accountid = accountid;
    }

    public String getAccountname() {
        return accountname;
    }

    public void setAccountname(String accountname) {
        this.accountname = accountname == null ? null : accountname.trim();
    }

    public Date getCreatetime() {
        return createtime;
    }

    public void setCreatetime(Date createtime) {
        this.createtime = createtime;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content == null ? null : content.trim();
    }

	/*public Boolean getIncludePics() {
		return includePics;
	}

	public void setIncludePics(Boolean includePics) {
		this.includePics = includePics;
	}

	public Boolean getIncludeVideos() {
		return includeVideos;
	}

	public void setIncludeVideos(Boolean includeVideos) {
		this.includeVideos = includeVideos;
	}

	public Boolean getIncludeFiles() {
		return includeFiles;
	}

	public void setIncludeFiles(Boolean includeFiles) {
		this.includeFiles = includeFiles;
	}*/

	public Integer getRootid() {
		return rootid;
	}

	public void setRootid(Integer rootid) {
		this.rootid = rootid;
	}

	public Integer getParentid() {
		return parentid;
	}

	public void setParentid(Integer parentid) {
		this.parentid = parentid;
	}

	public String getImages() {
		return images;
	}

	public void setImages(String images) {
		this.images = images;
	}

	public String getVideos() {
		return videos;
	}

	public void setVideos(String videos) {
		this.videos = videos;
	}

	public String getFiles() {
		return files;
	}

	public void setFiles(String files) {
		this.files = files;
	}

	

	public String getVideopics() {
		return videopics;
	}

	public void setVideopics(String videopics) {
		this.videopics = videopics;
	}

	public Date getReplytime() {
		return replytime;
	}

	public void setReplytime(Date replytime) {
		this.replytime = replytime;
	}

	public Integer getPointpraise() {
		return pointpraise;
	}

	public void setPointpraise(Integer pointpraise) {
		this.pointpraise = pointpraise;
	}


	private Integer typeid2;

    public Integer getTypeid2() {
        return typeid2;
    }

    public void setTypeid2(Integer typeid2) {
        this.typeid2 = typeid2;
    }
}