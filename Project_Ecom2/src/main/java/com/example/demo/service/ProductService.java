package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.ProductDto;

//ProductService layer that define buisness logic methods
public interface ProductService {

	public ProductDto create(ProductDto pro);
	public List<ProductDto> list(int page, int size, String sortby, String sortdir);
	public ProductDto retirive(Long id);
	public ProductDto update(ProductDto dto, Long id);
	public void delete(Long id);
}
