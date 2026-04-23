package com.example.demo.serviceimplementation;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.CategoryDto;
import com.example.demo.model.Category;
import com.example.demo.payload.ResourceNotFoundException;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.repository.ProductRepository;
import com.example.demo.service.CategoryService;

/* 
    Registers the class as a Spring-managed component (bean)
    Allows it to be automatically injected into other classes (using @Autowired)
    Represents the service layer (business logic layer) in your application.
  */

@Service  
public class CategoryServiceImplementation implements CategoryService {

 
	@Autowired
	ModelMapper mapper;
	
	@Autowired
	CategoryRepository categoryRepository;


	
	@Override
	public CategoryDto create(CategoryDto dto) {
			  Category cat = 	mapper.map(dto, Category.class);
		return mapper.map(categoryRepository.save(cat), CategoryDto.class);
	}

	@Override
	public List<CategoryDto> list() {
    List<Category> cat =   categoryRepository.findAll();
     List<CategoryDto> dtos = cat.stream().map(c->{ return mapper.map(c, CategoryDto.class);}).collect(Collectors.toList());
		return dtos;
	}

	@Override
	public CategoryDto retrive(Long id) {
	    Category cat = categoryRepository.findById(id).orElseThrow(()-> new  ResourceNotFoundException("Category","ID",id));
		return mapper.map(cat, CategoryDto.class);
	}

	@Override
	public CategoryDto update(CategoryDto dto, Long id) {
		Category cat = categoryRepository.findById(id).orElseThrow(()-> new  ResourceNotFoundException("Category","ID",id));
		cat.setName(dto.getName());
		cat.setDescription(dto.getDescription());
		cat.setCratedAt(dto.getCreatedAt());
		return mapper.map(cat, CategoryDto.class);
	}

	@Override
	public void delete(Long id) {
	    Category cat =  	categoryRepository.findById(id).orElseThrow(()-> new  ResourceNotFoundException("Category","ID",id));
	    categoryRepository.delete(cat);
		
	}

}
