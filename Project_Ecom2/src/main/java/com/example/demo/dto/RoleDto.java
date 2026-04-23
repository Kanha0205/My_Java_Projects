package com.example.demo.dto;

import java.time.LocalDateTime;

public class RoleDto {
	
	private Long id;
	private String name;
	private LocalDateTime createdAt = LocalDateTime.now();
	
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	public Long getId() {
		
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	

}
