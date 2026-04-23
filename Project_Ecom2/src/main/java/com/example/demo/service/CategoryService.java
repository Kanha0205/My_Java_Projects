package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.CategoryDto;

// CategoryService layer that define buisness logic methods
public interface CategoryService {

	public CategoryDto create(CategoryDto dto);
	public List<CategoryDto> list();
	public CategoryDto retrive(Long id);
	public CategoryDto update(CategoryDto dto, Long id);
	public void delete(Long id);
	
	
}
