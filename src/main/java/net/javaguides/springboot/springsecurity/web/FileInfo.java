package net.javaguides.springboot.springsecurity.web;


public class FileInfo {
	private String filename;
	private String url;
	private String parentFolder ; 
	private String ext;
	
	
	
	public FileInfo() {
		super();
		// TODO Auto-generated constructor stub
	}

	public FileInfo(String filename, String url, String ext) {
		super();
		this.filename = filename;
		this.url = url;
		this.parentFolder = parentFolder;
		this.ext = ext;
	}

	public String getFilename() {
		return this.filename;
	}
	
	public void setFilename(String filename) {
		this.filename = filename;
	}
	
	public String getUrl() {
		return this.url;
	}
	
	public void setUrl(String url) {
		this.url = url;
	}

	public String getParentFolder() {
		return parentFolder;
	}

	public void setParentFolder(String parentFolder) {
		this.parentFolder = parentFolder;
	}

	public String getExt() {
		return ext;
	}

	public void setExt(String ext) {
		this.ext = ext;
	}

	
	
}
