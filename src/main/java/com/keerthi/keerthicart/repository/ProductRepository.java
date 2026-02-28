package com.keerthi.keerthicart.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.keerthi.keerthicart.entity.Product;

public interface ProductRepository extends JpaRepository<Product,Long>,JpaSpecificationExecutor<Product>{

}
