package com.example.demo.serviceimplementation;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.OrderDto;
import com.example.demo.dto.OrderItemDto;
import com.example.demo.dto.UserDto;
import com.example.demo.model.Order;
import com.example.demo.model.OrderItem;
import com.example.demo.model.User;
import com.example.demo.repository.OrderItemRepository;
import com.example.demo.repository.OrderRepository;
import com.example.demo.service.OrderService;

@Service
public class OrderServiceImplementation implements OrderService {
	
	@Autowired
	ModelMapper mapper;
	
	@Autowired
		OrderRepository orderRepository;
	
	@Autowired
	OrderItemRepository orderItemRepository; 
	
	@Override
	public OrderDto create(OrderDto dto) {
		Order order = orderRepository.save(mapper.map(dto, Order.class));
		return mapper.map(order, OrderDto.class);
	}

	@Override
	public OrderItemDto create(OrderItemDto dto) {
		OrderItem item = orderItemRepository.save(mapper.map(dto, OrderItem.class));
		return mapper.map(item, OrderItemDto.class);
	}

	@Override
	public List<OrderDto> list(UserDto dto) {
       List<Order>  orders =   orderRepository.findByUser(mapper.map(dto, User.class));
        List<OrderDto> items =   orders.stream().map(o->{
    	   return mapper.map(o, OrderDto.class);
       }).collect(Collectors.toList());
		return items;
	}


}
