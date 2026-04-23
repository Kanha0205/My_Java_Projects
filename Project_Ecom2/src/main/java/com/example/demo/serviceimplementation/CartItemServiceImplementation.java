package com.example.demo.serviceimplementation;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.CartItemDto;
import com.example.demo.model.CartItem;
import com.example.demo.repository.CartItemRepository;
import com.example.demo.service.CartItemService;

@Service
public class CartItemServiceImplementation implements CartItemService {

	@Autowired
	CartItemRepository cartItemRepo;
	
	@Autowired
	ModelMapper mapper;
	
	@Override
	public CartItemDto create(CartItemDto dto) {
	    CartItem item	= mapper.map(dto, CartItem.class);
	     CartItem created = 	cartItemRepo.save(item);
		return mapper.map(created, CartItemDto.class);
	}

	@Override
	public void delete(Long id) {
		cartItemRepo.findByCartId(id);
	}

}
