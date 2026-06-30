package com.jsp.zkart.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CategoryRequestDto {

	private String categoryName;
	private String description;

	public CategoryRequestDto(String categoryName, String description) {
		super();
		this.categoryName = categoryName;
		this.description = description;
	}

	public CategoryRequestDto() {
		// TODO Auto-generated constructor stub
	}

	public String getCategoryName() {
		return categoryName;
	}

	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Override
	public String toString() {
		return "CategoryDto [categoryName=" + categoryName + ", description=" + description + "]";
	}

}
