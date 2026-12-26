package com.yash.gwshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.yash.gwshop.entity.Product;

public interface ProductRepository  extends JpaRepository<Product ,Long>{

}
