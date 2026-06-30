package com.jsp.zkart.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="categories")
public class Category {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer id;
	
	
	@NotBlank(message="Category name is required")
	@Size(max=100)
	@Column( name="category_name",nullable = false,unique = true,length = 100)
	private String categoryName;
	
	@Column(name="description",length=500)
	private String description;
	
	@Column(name="is_active",nullable = false)
	private boolean active =true;
	
	@CreationTimestamp
	@Column(name = "created_at",updatable = false)
	private LocalDateTime createdAt;
	
	@UpdateTimestamp
	@Column(name = "update_at")
	private LocalDateTime updateAt;

	public Category(Integer id, @NotBlank(message = "Category name is required") @Size(max = 100) String categoryName,
			String description, boolean active, LocalDateTime createdAt, LocalDateTime updateAt) {
		super();
		this.id = id;
		this.categoryName = categoryName;
		this.description = description;
		this.active = active;
		this.createdAt = createdAt;
		this.updateAt = updateAt;
	}
	
	public Category() {
		// TODO Auto-generated constructor stub
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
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

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getUpdateAt() {
		return updateAt;
	}

	public void setUpdateAt(LocalDateTime updateAt) {
		this.updateAt = updateAt;
	}

	@Override
	public String toString() {
		return "Category [id=" + id + ", categoryName=" + categoryName + ", description=" + description + ", active="
				+ active + ", createdAt=" + createdAt + ", updateAt=" + updateAt + "]";
	}
	
	
	
	

}
