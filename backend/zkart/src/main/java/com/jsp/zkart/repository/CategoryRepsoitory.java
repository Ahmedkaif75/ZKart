package com.jsp.zkart.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.zkart.entity.Category;

public interface CategoryRepsoitory extends JpaRepository<Category, Integer> {

	boolean existsByCategoryName(String categoryName);
	List<Category> findByActiveTrue();
	List<Category> findByActiveFalse();
}
