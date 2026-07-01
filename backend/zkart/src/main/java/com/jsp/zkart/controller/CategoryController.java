package com.jsp.zkart.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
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
import com.jsp.zkart.util.ApiResponse;

@RestController
@RequestMapping("/categories")
public class CategoryController {

	@Autowired
	private CategoryService service;

//	@PostMapping
//	public Category saveCategory(@RequestBody CategoryDto dto) {
//		return  service.saveCategory(dto);
//	}

//	// CREATE----------------
//	@PostMapping
//	public ResponseEntity<CategoryResponseDto> saveCategory(@RequestBody CategoryRequestDto dto) {
//		CategoryResponseDto saveCategory = service.saveCategory(dto);
//
//		return ResponseEntity.status(HttpStatus.CREATED).body(saveCategory);
//	}

	// CREATE----------------
	@PostMapping
	public ResponseEntity<ApiResponse<CategoryResponseDto>> saveCategory(@RequestBody CategoryRequestDto dto) {
//		CategoryResponseDto saveCategory = service.saveCategory(dto);
		ApiResponse<CategoryResponseDto> apiResponse = new ApiResponse<>(true, "Category created successfully",
				service.saveCategory(dto));

		return ResponseEntity.status(HttpStatus.CREATED).body(apiResponse);
	}

	// READ----------------
	@GetMapping
	public ResponseEntity<ApiResponse<List<CategoryResponseDto>>> findAllCategories() {

		List<CategoryResponseDto> allCategories = service.findAllCategories();

		ApiResponse<List<CategoryResponseDto>> apiResponse = new ApiResponse<>(true,
				"All categories fetched successfully", allCategories);
		return ResponseEntity.ok(apiResponse);

	}

	// READ----------------
	@GetMapping("{id}")
	public ResponseEntity<Category> findCategoryById(@PathVariable Integer id) {

		return ResponseEntity.ok(service.findCategoryById(id));

	}

	// UPDATE----------------
	@PutMapping("/{id}")
	public ResponseEntity<Category> updateCategory(@PathVariable Integer id, @RequestBody CategoryRequestDto dto) {

		return ResponseEntity.ok(service.updateCategory(id, dto));

	}

	// DELETE----------------
	// here we are not using request body because we are not sending any data in the
	// body of the request, we are just sending the id of the category to be deleted
	// in the path variable.
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteCategory(@PathVariable Integer id) {
		CategoryResponseDto deletedCategory = service.deleteCategory(id);
		return ResponseEntity.ok("Category deleted successfully with id: " + id);
//		return ResponseEntity.ok(deletedCategory);
	}

}
