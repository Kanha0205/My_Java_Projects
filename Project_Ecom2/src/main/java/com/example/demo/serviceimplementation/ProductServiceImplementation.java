package com.example.demo.serviceimplementation;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.demo.dto.ProductDto;
import com.example.demo.model.Product;
import com.example.demo.payload.ResourceNotFoundException;
import com.example.demo.repository.ProductRepository;
import com.example.demo.service.ProductService;

@Service
public class ProductServiceImplementation implements ProductService {

	@Autowired
	ModelMapper mapper;
	
	@Autowired
	ProductRepository productRepository;
	
	@Override
	public ProductDto create(ProductDto pro) {
	   Product dto =  mapper.map(pro, Product.class);
		return mapper.map(productRepository.save(dto), ProductDto.class);
	}

	@Override
	public List<ProductDto> list(int page, int size, String sortby, String sortdir) {
		
		Sort sort = sortdir.equalsIgnoreCase("asc") ?
	            Sort.by(sortby).ascending() :
	            Sort.by(sortby).descending();
		
		Pageable pageable = PageRequest.of(page, size, sort);
		Page<Product> plist = productRepository.findAll(pageable);
		
	     List<ProductDto> dtos = plist.getContent().stream().map(c->{ return mapper.map(c, ProductDto.class);}).collect(Collectors.toList());
		return dtos;
	}	

	@Override
	public ProductDto retirive(Long id) {
	   Product pro = productRepository.findById(id).orElseThrow(()-> new  ResourceNotFoundException("Product","ID",id));
	   return mapper.map(pro, ProductDto.class);
	}

	@Override
	public ProductDto update(ProductDto dto, Long id) {
  	     Product pro = 	productRepository.findById(id).orElseThrow(()-> new  ResourceNotFoundException("Product","ID",id));
  	     pro.setName(pro.getName());
  	     pro.setDescription(dto.getDescription());
  	     pro.setPrice(dto.getPrice());
  	     pro.setStockQty(dto.getStockQty());
  	     pro.setImage(dto.getImage());
  	     pro.setCreatedAt(dto.getCreatedAt());
  	     pro.setActive(dto.isActive());
  	     return mapper.map(pro, ProductDto.class);
	}

	@Override
	public void delete(Long id) {
		Product pro =  productRepository.findById(id).orElseThrow(()-> new  ResourceNotFoundException("Product","ID",id));
		productRepository.delete(pro);
	}

	
}
