package com.example.demo.controller;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.UserDto;
import com.example.demo.service.RoleService;
import com.example.demo.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {

	@Autowired
	UserService  userService;
	
	@Autowired
	ModelMapper mapper;
	@Autowired
	RoleService roleService;
	
	@Autowired
	PasswordEncoder encoder;
	

	 @PreAuthorize("hasRole('ADMIN')")
	@PostMapping("/")
	public ResponseEntity<UserDto> create(@RequestBody UserDto dto, @RequestParam("role") Long id) {
		dto.setRole(roleService.retirve(id));
		dto.setPassword(encoder.encode(dto.getPassword()));
	   UserDto created = 	userService.create(dto);
	   return new ResponseEntity<>(created, HttpStatus.CREATED);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping("/")
	public ResponseEntity<List<UserDto>> list() {
		List<UserDto> dtos = userService.list();
		return new ResponseEntity<>(dtos, HttpStatus.OK);
	}
	
	/*
	 * @PreAuthorize("hasRole('USER','ADMIN')")
	 * 
	 * @GetMapping("/{id}") public ResponseEntity<UserDto>
	 * update(@PathVariable("id") Long id) { UserDto dto = userService.retrive(id);
	 * return new ResponseEntity<>(dto, HttpStatus.OK); }
	 */
	@PreAuthorize("hasRole('ADMIN')")
	@PutMapping("/{id}")
	public ResponseEntity<UserDto> update(@RequestBody UserDto dto, @PathVariable("id") Long id, @RequestParam("role") Long rid) {
		dto.setRole(roleService.retirve(rid));
		 UserDto updated =  userService.Update(dto, id);
		 return new ResponseEntity<>(updated,HttpStatus.CREATED);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@DeleteMapping("/{id}")
	public ResponseEntity<String> delete(@PathVariable("id") Long id) {
		userService.delete(id);
		return new ResponseEntity<>("Delete Successfully", HttpStatus.OK);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping("/role/{id}") 
	public ResponseEntity<List<UserDto>>  retrivebyrole(@PathVariable("id") Long id) {
	  List<UserDto> users =	userService.retirvebyRole(id);
	  return new ResponseEntity<>(users, HttpStatus.OK);
	}
	
}
