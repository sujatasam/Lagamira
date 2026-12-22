package RA_POJO;

import java.util.ArrayList;
import java.util.List;

public class Petstore_POJO {
	long id;
	Category_POJO category;
	String name;
	List<String> photoUrls;
	List<Tag_POJO> tags;
	String status;
	
	public Petstore_POJO(){}
	
	

	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public Category_POJO getCategory() {
		return category;
	}
	public void setCategory(Category_POJO category) {
		this.category = category;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	public List<String> getPhotoUrls() {
		return photoUrls;
	}
	public void setPhotoUrls(List<String> photoUrls) {
		this.photoUrls = photoUrls;
	}	
	public List<Tag_POJO> getTags() {
		return tags;
	}
	public void setTags(List<Tag_POJO> tags) {
		this.tags = tags;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
	
}
