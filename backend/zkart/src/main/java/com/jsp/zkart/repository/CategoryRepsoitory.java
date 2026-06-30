package com.jsp.zkart.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.zkart.entity.Category;

public interface CategoryRepsoitory extends JpaRepository<Category, Integer> {

	
	
	boolean existsByCategoryName(String categoryName);
}
