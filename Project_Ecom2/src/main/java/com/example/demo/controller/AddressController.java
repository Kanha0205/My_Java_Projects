package com.example.demo.controller;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.AddressDto;
import com.example.demo.service.AddressService;
import com.example.demo.service.UserService;

@RestController
@RequestMapping("/address")
public class AddressController {
	
	@Autowired
		UserService userService;
	
	@Autowired
	AddressService addressService;
	
	@Autowired
	ModelMapper mapper;
	
	 @PreAuthorize("hasAnyRole ('ADMIN','USER')")
	@PostMapping("/")
	public ResponseEntity<AddressDto> create(@RequestBody AddressDto dto,@RequestParam("user")Long id) {
		dto.setUser(userService.retrive(id));
		 AddressDto created =   addressService.create(dto);
		 return new ResponseEntity<>(created, HttpStatus.OK);		
	}

	 @PreAuthorize("hasAnyRole ('ADMIN','USER')")
	@GetMapping("/")
	public ResponseEntity<List<AddressDto>> lis() {
    List<AddressDto> all =  addressService.list();
    return new ResponseEntity<>(all,HttpStatus.OK);
	}
	 @PreAuthorize("hasAnyRole ('ADMIN','USER')")
	@GetMapping("/{id}")
	public ResponseEntity<AddressDto> retrive(@PathVariable("id")Long id) {
		AddressDto dto  =addressService.retrive(id);
		return new ResponseEntity<>(dto, HttpStatus.OK);
	}
	 @PreAuthorize("hasAnyRole ('ADMIN','USER')")
	@PutMapping("/{id}")
	public ResponseEntity<AddressDto> update(@RequestBody AddressDto ado, @PathVariable("id") Long id) {
	    AddressDto updated = addressService.update(ado, id);
	    return new ResponseEntity<>(updated, HttpStatus.CREATED);
	}
	 @PreAuthorize("hasAnyRole ('ADMIN','USER')")
	@DeleteMapping("/{id}")
	public ResponseEntity<String> delete(@PathVariable("id") Long id) {
	addressService.delete(id);
	return new ResponseEntity<>("Delete Successfully", HttpStatus.OK);
	}
	
}
