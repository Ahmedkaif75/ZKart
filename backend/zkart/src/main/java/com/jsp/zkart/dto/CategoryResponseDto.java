package com.jsp.zkart.dto;

public class CategoryResponseDto {
	
	private Integer id;
	private String description;
	private String categoryName;
	
	public CategoryResponseDto() {
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return super.toString();
	}
	public CategoryResponseDto(Integer id, String description, String categoryName) {
		super();
		this.id = id;
		this.description = description;
		this.categoryName = categoryName;
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getCategoryName() {
		return categoryName;
	}
	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}
	

}
