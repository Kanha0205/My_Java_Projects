package com.example.demo.serviceimplementation;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.RoleDto;
import com.example.demo.dto.UserDto;
import com.example.demo.model.Role;
import com.example.demo.model.User;
import com.example.demo.payload.ResourceNotFoundException;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.RoleService;
import com.example.demo.service.UserService;

@Service
public class UserServiceImplementation implements UserService{
	
	@Autowired
	ModelMapper mapper;
	@Autowired
	UserRepository userRepository;
	
	@Autowired
	RoleService roleService;

	@Override
	public UserDto create(UserDto dto) {
	     User use =	mapper.map(dto, User.class);
	    User created =  userRepository.save(use);
		return mapper.map(created, UserDto.class);
	}

	@Override
	public List<UserDto> list() {
		 List<User>  all =  userRepository.findAll();
		 List<UserDto> dtos =  all.stream().map(user->{return mapper.map(user, UserDto.class);}).collect(Collectors.toList());
		return dtos;
	}

	@Override
	public UserDto retrive(Long id) {
	 User user =  userRepository.findById(id).orElseThrow(()-> new  ResourceNotFoundException("User","ID",id));
		return mapper.map(user, UserDto.class);
	}

	@Override
	public UserDto Update(UserDto dto, Long id) {
		User user = userRepository.findById(id).orElseThrow(()-> new  ResourceNotFoundException("User","ID",id));
		user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setIsActive(dto.getIsActive());
        user.setCreatedAt(dto.getCreatedAt());
        user.setRole(mapper.map(user.getRole(), Role.class));
		return mapper.map(userRepository.save(user), UserDto.class);
	}

	@Override
	public void delete(Long id) {
	User user  =	  userRepository.findById(id).orElseThrow(()-> new  ResourceNotFoundException("User","ID",id));
		userRepository.delete(user);
	}

	@Override
	public List<UserDto> retirvebyRole(Long id) {
			 RoleDto dto =  roleService.retirve(id);
		    Role role = 	mapper.map(dto, Role.class);
          List<User> users =    userRepository.findByRole(role);
          List<UserDto> dtos =  users.stream().map(u->{
        	  return mapper.map(u, UserDto.class);
          }).collect(Collectors.toList());
		return dtos;
	}

}
