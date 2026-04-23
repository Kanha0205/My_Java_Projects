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
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.RoleDto;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.RoleService;

@RestController
@RequestMapping("/role")
public class RoleController {

    private final UserRepository userRepository;
	
	@Autowired
	ModelMapper mapper;
	
	@Autowired
	RoleService roleService;

    RoleController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/")
		public ResponseEntity<RoleDto> create(@RequestBody RoleDto dto) {
			RoleDto createRole =   roleService.create(dto);
			return new ResponseEntity<>(createRole, HttpStatus.CREATED);
		}
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/")
		public ResponseEntity<List<RoleDto>> list() {
		  List<RoleDto> roles = 	roleService.list();
		  return new ResponseEntity<>(roles, HttpStatus.OK);
		}
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public ResponseEntity<RoleDto> retirve(@PathVariable("id") Long id) {
    	RoleDto dto = roleService.retirve(id);
    	return new ResponseEntity<>(dto, HttpStatus.OK);
    }
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<RoleDto> update(@RequestBody RoleDto dto, @PathVariable("id") Long id) {
    		 RoleDto updated =  roleService.update(dto, id);
    		 return new ResponseEntity<>(updated, HttpStatus.CREATED);
    }
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable("id") Long id) {
      roleService.delete(id);
       return new ResponseEntity<>("Delete successfully", HttpStatus.OK);
    }
    
    
		
		
		
}
 