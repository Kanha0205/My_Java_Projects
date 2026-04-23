package com.example.demo.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity  // This anotation show database table 
public class Product {
	// Product class
	
	
	@Id  // Id column declreation
	// Id auto-increment
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	// column can't be store null value
	@Column(nullable = false)
	private String name;
	
	@ManyToOne   // show relation bitween product to category
	@JoinColumn(name = "category_id") //  foreign key column
	private Category category;
	
	
//  Strore text datatype of database
	@Column(columnDefinition = "TEXT")
	private String description;
	
	// price can't be null
	@Column(nullable = false)
	private BigDecimal price ;
	
	private Integer stockQty ;
	private String image;
	
	// product Active
	private boolean isActive = true;
	
	// note product creation time
	private LocalDateTime createdAt = LocalDateTime.now();
	
	
	 //  get and set data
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
	public Category getCategory() {
		return category;
	}
	public void setCategory(Category category) {
		this.category = category;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public BigDecimal getPrice() {
		return price;
	}
	public void setPrice(BigDecimal price) {
		this.price = price;
	}
	public Integer getStockQty() {
		return stockQty;
	}
	public void setStockQty(Integer stockQty) {
		this.stockQty = stockQty;
	}
	public String getImage() {
		return image;
	}
	public void setImage(String image) {
		this.image = image;
	}
	public boolean isActive() {
		return isActive;
	}
	public void setActive(boolean isActive) {
		this.isActive = isActive;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	
	
	

}
