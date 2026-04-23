package com.example.demo.serviceimplementation;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.CartDto;
import com.example.demo.model.Cart;
import com.example.demo.model.User;
import com.example.demo.repository.CartRepository;
import com.example.demo.service.CartService;

@Service
public class CartServiceImplementation implements CartService	 {
	
	@Autowired
	CartRepository cartRepository;
	
	@Autowired
	ModelMapper mapper;
	

	@Override
	public CartDto create(CartDto dto) {
	Cart cart =	mapper.map(dto, Cart.class);
		return mapper.map(cartRepository.save(cart), CartDto.class);
	}

	@Override
	public CartDto cartByUser(User user) {
		
		CartDto dt = null;
		Cart cart =   cartRepository.findByUser(user);
		if(cart != null) {
		     dt = 	mapper.map(cart, CartDto.class);
		}
		return dt;
	}

	@Override
	public void delete(Long id) {
		cartRepository.deleteById(id);	
	}

}
