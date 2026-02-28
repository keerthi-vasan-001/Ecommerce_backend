package com.keerthi.keerthicart.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.keerthi.keerthicart.entity.ProductReview;

public interface ProductReviewRepository extends JpaRepository<ProductReview,Long> {

}
