package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.UserDto;

public interface UserService {

	public UserDto create(UserDto dto);
	public List<UserDto> list();
	public UserDto retrive(Long id);
	public UserDto Update(UserDto dto, Long id);
	public void delete(Long id);
	public List<UserDto> retirvebyRole(Long id);

}
