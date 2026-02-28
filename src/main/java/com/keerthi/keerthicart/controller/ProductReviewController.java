package com.keerthi.keerthicart.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.keerthi.keerthicart.dto.ProductReviewDto;
import com.keerthi.keerthicart.service.ProductService;

@RestController
@RequestMapping("api/products/reviews")
public class ProductReviewController {
	@Autowired
	ProductService productService;
	
	@PostMapping
	public ResponseEntity<?> addReview(@RequestBody ProductReviewDto reviewDto){
		productService.addReview(reviewDto);
		return ResponseEntity.status(HttpStatus.CREATED).body("review added");
	}

}
