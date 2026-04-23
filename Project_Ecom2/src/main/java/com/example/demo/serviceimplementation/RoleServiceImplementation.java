package com.example.demo.serviceimplementation;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.dto.RoleDto;
import com.example.demo.model.Role;
import com.example.demo.payload.ResourceNotFoundException;
import com.example.demo.repository.RoleRepository;
import com.example.demo.service.RoleService;

@Service
public class RoleServiceImplementation implements RoleService{
	
	@Autowired
	RoleRepository roleRepository;
	
	@Autowired
	ModelMapper mapper;

	@Override
	public RoleDto create(RoleDto dto) {
  Role role =	mapper.map(dto, Role.class);
   Role created  = roleRepository.save(role);
		return mapper.map(created, RoleDto.class);
	}

	@Override
	public List<RoleDto> list() {
	  List<Role> roles = 	roleRepository.findAll();
	   List<RoleDto> dtos = roles.stream().map(role->{ return mapper.map(role, RoleDto.class);}).collect(Collectors.toList());
		return dtos;
	}

	@Override
	public RoleDto retirve(Long id) {
	    Role role =  	roleRepository.findById(id).orElseThrow(()-> new  ResourceNotFoundException("Role","ID",id));
		return mapper.map(role, RoleDto.class);
	}

	@Override
	public RoleDto update(RoleDto dto, Long id) {
     Role role = 	roleRepository.findById(id).orElseThrow(()-> new  ResourceNotFoundException("Role","ID",id));
     role.setName(dto.getName());
     role.setCreatedAt(dto.getCreatedAt());
		return mapper.map(roleRepository.save(role), RoleDto.class);
	}

	@Override
	public void delete(Long id) {
	Role role = roleRepository.findById(id).orElseThrow(()-> new  ResourceNotFoundException("Role","ID",id));
	roleRepository.delete(role);		
	}
	
}
