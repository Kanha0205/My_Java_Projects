package com.example.demo.serviceimplementation;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.AddressDto;
import com.example.demo.model.Address;
import com.example.demo.model.User;
import com.example.demo.payload.ResourceNotFoundException;
import com.example.demo.repository.AddressRepository;
import com.example.demo.service.AddressService;
import com.example.demo.service.UserService;

@Service
public class AddressServiceImplementation implements AddressService {
	@Autowired
	ModelMapper mapper;
	
	@Autowired
	AddressRepository addressRepository;
	
	@Autowired
	UserService userSerive;
	
	@Override
	public AddressDto create(AddressDto address) {
	     Address add =	mapper.map(address, Address.class);
		return mapper.map(addressRepository.save(add), AddressDto.class);
	}

	@Override
	public List<AddressDto> list() {
		 List<Address> all =  addressRepository.findAll();
		 List<AddressDto> dtos =   all.stream().map(address->{
			 return mapper.map(address, AddressDto.class);
		 }).collect(Collectors.toList());
		return  dtos;
	}

	@Override
	public AddressDto retrive(Long id) {
	     Address address =    	addressRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Address", "Id", id));
		return mapper.map(address, AddressDto.class);
	}

	@Override
	public AddressDto update(AddressDto dto, Long id) {
		Address address =   addressRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Address", "Id", id));
		dto.setAddressLine(address.getAddressLine());
		dto.setCity(address.getCity());
		dto.setCountry(address.getCountry());
		dto.setDefault(dto.isDefault());
		dto.setPincode(dto.getPincode());
		return mapper.map(address, AddressDto.class);
	}

	@Override
	public void delete(Long id) {
	 Address address =	addressRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Address", "Id", id));
	 addressRepository.delete(address);
	}

	@Override
	public List<AddressDto> addressByUser(Long id) {
	 List<Address> all =   addressRepository.findByUser(mapper.map(userSerive.retirvebyRole(id), User.class));
	  List<AddressDto> users =    all.stream().map(adr->{
		 return mapper.map(adr, AddressDto.class);
	 }).collect(Collectors.toList());
		return users;
	}
	
	
	

}
