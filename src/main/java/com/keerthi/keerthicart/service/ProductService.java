package com.keerthi.keerthicart.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.keerthi.keerthicart.dto.ProductReviewDto;
import com.keerthi.keerthicart.entity.Product;
import com.keerthi.keerthicart.entity.ProductReview;
import com.keerthi.keerthicart.repository.ProductRepository;
import com.keerthi.keerthicart.repository.ProductReviewRepository;
import com.keerthi.keerthicart.spec.ProductSpecification;

@Service
public class ProductService {
	
	@Autowired
	private ProductRepository productRepository;
	
	@Autowired
	private ProductReviewRepository productReviewRepository;
	
	public Map<String, Object> getAllProducts(int page,int size){
		Pageable pageable=PageRequest.of(page, size); 
		Page<Product>products= productRepository.findAll(pageable);
		Map<String,Object>response=new HashMap<>();
		response.put("products",products.getContent());
		response.put("total count", products.getTotalElements());
		return response;
	}
	
	public Product getProductById(long id)
	{
		return productRepository.findById(id).orElseThrow(()-> new RuntimeException("Product not found with id:"+id));
	}
	public List<Product> searchProducts(String category,Double minPrice,Double maxPrice,String keyword,Double rating) {
		Specification <Product> spec= Specification.where(ProductSpecification.hasCategory(category).and(ProductSpecification.priceBetween(minPrice, maxPrice))
				.and(ProductSpecification.hasNameorDescription(keyword))
				.and(ProductSpecification.ratingGreaterthan(rating)));
		return productRepository.findAll(spec);
		
	}

	public void addReview(ProductReviewDto reviewDto) {
		// TODO Auto-generated method stub
	Product product=	productRepository.findById( reviewDto.getProductId()).orElseThrow(()-> new RuntimeException("Product not found "));
	ProductReview review = new ProductReview();
	review.setComment(reviewDto.getComment());
	review.setRating(reviewDto.getRating());
	review.setProduct(product);
	productReviewRepository.save(review);
	
		 
	}
}
