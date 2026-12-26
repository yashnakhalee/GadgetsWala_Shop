package com.yash.gwshop.entity;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

@Entity
@Table(name = "products")
public class Product {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@NotBlank
	private String name;
	private String description;
	@NotNull
	@Positive
	private BigDecimal price;
	private String brand;
	private String imageUrl;
	
	@NotNull
	@PositiveOrZero
	private Integer stock;
	
	@ManyToOne 
	@JoinColumn(name = "category_id")
	private Category category;
	
	public Long getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public String getDescription () {
		return description;
	}
	public BigDecimal getPrice() {
		return price;
	}
	public String getBrand () {
		return brand;
	}
	public String getImageUrl() {
		return imageUrl;
	}
	public Integer getStock() {
		return stock;
	}
	public Category getCategory() {
		return category;
	}
   public void setName(String name) {
	   this.name =name;
   }
   public void setPrice(BigDecimal price) {
	   this.price =price;
   }
   public void setId(Long id) {
	this.id = id;
   }
   public void setDescription(String description) {
	this.description = description;
   }
   public void setBrand(String brand) {
	this.brand = brand;
   }
   public void setImageUrl(String imageUrl) {
	this.imageUrl = imageUrl;
   }
   public void setStock(Integer stock) {
	this.stock = stock;
   }
   public void setCategory(Category category) {
	this.category = category;
   }
   
}
