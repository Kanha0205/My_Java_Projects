package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.CategoryDto;
import com.example.demo.service.CategoryService;



@RestController 
@RequestMapping("/categories")
public class CategoryController {
	
	@Autowired  
	CategoryService categoryService;
	
	@PreAuthorize("hasRole('ADMIN')")
@PostMapping("/")
	public ResponseEntity<CategoryDto> create(@RequestBody CategoryDto dto) {
	  CategoryDto created =	 categoryService.create(dto);
	  return new ResponseEntity<>(created, HttpStatus.CREATED);
	}
	@PreAuthorize("hasRole('ADMIN')")
@GetMapping("/")
public ResponseEntity<List<CategoryDto>> list() {
    List<CategoryDto> dtos = 	categoryService.list();
    return new ResponseEntity<>(dtos,HttpStatus.OK);
}
	@PreAuthorize("hasRole('ADMIN')")
@PutMapping("/{id}")
public ResponseEntity<CategoryDto> update(@RequestBody   CategoryDto dto,  @PathVariable("id")  Long id) {
	 CategoryDto updated =    categoryService.update(dto, id);
	 return new ResponseEntity<>(updated, HttpStatus.CREATED);
}
	@PreAuthorize("hasRole('ADMIN')")
@GetMapping("/{id}")
	public ResponseEntity<CategoryDto> retrive(@PathVariable("id") Long id) {
	 CategoryDto cat = categoryService.retrive(id);
	 return new ResponseEntity<>(cat, HttpStatus.OK);
}
	@PreAuthorize("hasRole('ADMIN')")
@DeleteMapping("/{id}")
public ResponseEntity<String> destory(@PathVariable("id") Long id)
{
	categoryService.delete(id);
	return ResponseEntity.ok("Category deleted");
}





}
