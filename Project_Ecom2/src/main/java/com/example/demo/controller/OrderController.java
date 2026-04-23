	package com.example.demo.controller;

import java.util.List;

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

import com.example.demo.dto.AddressDto;
import com.example.demo.dto.CartDto;
import com.example.demo.dto.CartItemDtoView;
import com.example.demo.dto.OrderDto;
import com.example.demo.dto.OrderItemDto;
import com.example.demo.dto.UserDto;
import com.example.demo.model.User;
import com.example.demo.service.AddressService;
import com.example.demo.service.CartItemService;
import com.example.demo.service.CartService;
import com.example.demo.service.OrderService;
import com.example.demo.service.UserService;

@RestController
@RequestMapping("/order")
public class OrderController {
	
	@Autowired
	ModelMapper mapper;

	@Autowired
	AddressService addressService;
	@Autowired
	UserService userService;
	
	@Autowired
	OrderService  orderService;
	
	@Autowired
	CartService cartService;
	
	@Autowired
	CartItemService cartItemService;
	
	 @PreAuthorize("hasRole('USER')")
	@PostMapping("/")
	public String create(@RequestBody OrderDto dto, @RequestParam("address") Long id ) {
		
		AddressDto address =   addressService.retrive(id);
		UserDto  user = userService.retrive(1l);
		dto.setUser(user);
		dto.setAddress(address);
		
		OrderDto orderCreate =  orderService.create(dto);
		 CartDto cart  = cartService.cartByUser(mapper.map(user, User.class));
		
		 OrderItemDto odto = new OrderItemDto();
		 for(CartItemDtoView cartitem : cart.getItem() ) {
			 odto.setOrder(orderCreate);
			 odto.setProduct(cartitem.getProduct());
			 odto.setQty(cartitem.getQty());
			 odto.setPrice(odto.getPrice());
			 
			 orderService.create(odto);
			cartItemService.delete(cartitem.getId());
			 
		 }
		cartService.delete(cart.getId());		
		return "Order Successfully";
	}
	 @PreAuthorize("hasRole('USER')")
	@GetMapping("/")
	public ResponseEntity<List<OrderDto>> list() {
		 UserDto dto =   userService.retrive(1l);
		 List<OrderDto>  all = orderService.list(dto);
		 	
		 return new ResponseEntity<>(all, HttpStatus.OK);
	}
	
	
	
	
}
