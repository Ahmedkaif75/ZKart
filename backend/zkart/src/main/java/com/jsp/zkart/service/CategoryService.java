package com.jsp.zkart.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.zkart.dto.CategoryRequestDto;
import com.jsp.zkart.dto.CategoryResponseDto;
import com.jsp.zkart.entity.Category;
import com.jsp.zkart.exception.CategoryAlreadyExistsException;
import com.jsp.zkart.exception.CategoryNotFoundException;
import com.jsp.zkart.repository.CategoryRepsoitory;

@Service
public class CategoryService {

	@Autowired
	private CategoryRepsoitory repo;

	public CategoryResponseDto saveCategory(CategoryRequestDto dto) {

		// mapping
		if (repo.existsByCategoryName(dto.getCategoryName())) {
			throw new CategoryAlreadyExistsException("category already exists");
		}
		Category category = new Category();
		category.setCategoryName(dto.getCategoryName());
		category.setDescription(dto.getDescription());

		category.setActive(true);

		Category save = repo.save(category);

		CategoryResponseDto response = new CategoryResponseDto();
		response.setId(save.getId());
		response.setCategoryName(save.getCategoryName());
		response.setDescription(save.getDescription());

		return response;
	}

	public List<Category> findAllCategories() {
		return repo.findAll();
	}

	public Category findCategoryById(Integer id) {
		return repo.findById(id).orElseThrow(() -> new CategoryNotFoundException("category not found"));

	}

	public Category updateCategory(Integer id, CategoryRequestDto dto) {
		Category category = findCategoryById(id);
		category.setCategoryName(dto.getCategoryName());
		category.setDescription(dto.getDescription());

		return repo.save(category);
	}

}
