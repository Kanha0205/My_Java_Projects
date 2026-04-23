package com.example.demo.dto;

import java.math.BigDecimal;

public class OrderItemDtoView {

	private Long id;
	private ProductDto product;
		private Integer qty;
		private BigDecimal price;
		public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public ProductDto getProduct() {
			return product;
		}
		public void setProduct(ProductDto product) {
			this.product = product;
		}
		public Integer getQty() {
			return qty;
		}
		public void setQty(Integer qty) {
			this.qty = qty;
		}
		public BigDecimal getPrice() {
			return price;
		}
		public void setPrice(BigDecimal price) {
			this.price = price;
		}
		
}
