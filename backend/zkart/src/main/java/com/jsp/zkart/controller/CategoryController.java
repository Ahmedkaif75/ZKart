package com.jsp.zkart.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.zkart.dto.CategoryRequestDto;
import com.jsp.zkart.dto.CategoryResponseDto;
import com.jsp.zkart.entity.Category;
import com.jsp.zkart.service.CategoryService;

@RestController
@RequestMapping("/categories")
public class CategoryController {

	@Autowired
	private CategoryService service;

//	@PostMapping
//	public Category saveCategory(@RequestBody CategoryDto dto) {
//		return  service.saveCategory(dto);
//	}

	@PostMapping
	public ResponseEntity<CategoryResponseDto> saveCategory(@RequestBody CategoryRequestDto dto) {
		CategoryResponseDto saveCategory = service.saveCategory(dto);

		return ResponseEntity.status(HttpStatus.CREATED).body(saveCategory);
	}

	@GetMapping
	public ResponseEntity<List<Category>> findAllCategories() {

		List<Category> allCategories = service.findAllCategories();

		return ResponseEntity.ok(allCategories);

	}

	@GetMapping("{id}")
	public ResponseEntity<Category> findCategoryById(@PathVariable Integer id) {

		return ResponseEntity.ok(service.findCategoryById(id));

	}

	@PutMapping("/{id}")
	public ResponseEntity<Category> updateCategory(@PathVariable Integer id, @RequestBody CategoryRequestDto dto) {

		return ResponseEntity.ok(service.updateCategory(id, dto));

	}
}
