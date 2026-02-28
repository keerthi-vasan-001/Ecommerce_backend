package com.keerthi.keerthicart.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

@Entity
@Table(name="products")
public class Product {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY) 
	private Long id;
	
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}

	@Column(nullable=false)
	@NotNull(message="category is missing")
	private String category;
	@Column(nullable=false)
	@NotBlank(message="Name field is Required")
	private String name;
	
	@Column(nullable=false)
	@NotNull(message="Price field is Required")
	@PositiveOrZero(message="value must be greater than zero")
	private Double price;
	
	@NotBlank(message="Description field is Required")
	private String description;
	
	private Double ratings=0.0;
	
	@NotBlank(message="Seller field is required")
	private String seller;
	
	@NotNull(message="stock field is required")
	private Integer stock;
	
	private Integer numOfReviews=0;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	} 
	public Product(Long id, String category,String name, Double price, String description, Double ratings, String seller, Integer stock) {
		super();
		this.id = id;
		this.category=category;
		this.name = name;
		this.price = price;
		this.description = description;
		this.ratings = ratings;
		this.seller = seller;
		this.stock = stock;
	}
	
	public Product() {
		super();
		// TODO Auto-generated constructor stub
	}

	@OneToMany(cascade=CascadeType.ALL, orphanRemoval=true)
	@JoinColumn(name="product_id")
	private List <ProductImage> images;
	
	@OneToMany(cascade=CascadeType.ALL, orphanRemoval=true)
	@JoinColumn(name="product_id")
	private List<ProductReview> reviews; 
	
	public List<ProductReview> getReviews() {
		return reviews;
	}
	public void setReviews(List<ProductReview> reviews) {
		this.reviews = reviews;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Double getPrice() {
		return price;
	}
	public void setPrice(Double price) {
		this.price = price;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public Double getRatings() {
		return ratings;
	}
	public void setRatings(Double ratings) {
		this.ratings = ratings;
	}
	public String getSeller() {
		return seller;
	}
	public void setSeller(String seller) {
		this.seller = seller;
	}
	public Integer getStock() {
		return stock;
	}
	public void setStock(Integer stock) {
		this.stock = stock;
	}
	public Integer getNumOfReviews() {
		return numOfReviews;
	}
	public void setNumOfReviews(Integer numOfReviews) {
		this.numOfReviews = numOfReviews;
	}

}
