package com.example.demo.controller;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.CartDto;
import com.example.demo.dto.CartItemDto;
import com.example.demo.dto.UserDto;
import com.example.demo.model.User;
import com.example.demo.service.CartItemService;
import com.example.demo.service.CartService;
import com.example.demo.service.ProductService;
import com.example.demo.service.UserService;

@RestController
@RequestMapping("/carts")
public class CartController {
	
	@Autowired
	ModelMapper mapper;
	
	@Autowired
	UserService userService;
	
	@Autowired
	ProductService productService;
		
	@Autowired
	CartService cartService;
	
	@Autowired
	 CartItemService cartItemService;
	
	 @PreAuthorize("hasRole('USER')")
	@PostMapping("/")
	public ResponseEntity<CartItemDto> create( @RequestBody CartItemDto dto, @RequestParam("product")Long id ) {
		dto.setProduct(productService.retirive(id));
		
		
		 UserDto user =  userService.retrive(1l);
	       CartDto isExist = 	 cartService.cartByUser(mapper.map(user, User.class));
	       if(isExist == null) {
	    	   CartDto cart = new CartDto();
	    	   cart.setUser(user);
	    	     isExist =  cartService.create(cart);
	       }
	       dto.setCart(isExist);
	       
	       
	        CartItemDto created =  cartItemService.create(dto);
	        return new ResponseEntity<>(created, HttpStatus.CREATED);		
	}
	
	
	@GetMapping("/")
	public ResponseEntity<CartDto> retrive() {
	        UserDto user =		userService.retrive(1l);	
	          User u =  mapper.map(user, User.class);
	       CartDto cart =   cartService.cartByUser(u);
	       
	       return new ResponseEntity<>(cart,HttpStatus.OK);
	        
	}

}
