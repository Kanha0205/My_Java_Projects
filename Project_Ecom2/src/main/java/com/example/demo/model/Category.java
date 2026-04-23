package com.example.demo.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;



@Entity // This anotation show database table 
public class Category {
	// This is the category class
	
	
	
	@Id // Id column declreation
	// Id auto-increment
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	// name must be unique
	// name column can't be null
	@Column(unique = true, nullable = false)
	private String name;
	
	//  Strore text datatype in databse
	@Column(columnDefinition = "TEXT")
	private String description;
	
	//Time automaticly create when category create
	private LocalDateTime cratedAt = LocalDateTime.now();

	
	// get data and set data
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



	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public LocalDateTime getCratedAt() {
		return cratedAt;
	}

	public void setCratedAt(LocalDateTime cratedAt) {
		this.cratedAt = cratedAt;
	}
	
	

}
