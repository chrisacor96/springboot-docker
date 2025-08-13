package com.mitocode.springbootdocker.repository;

import com.mitocode.springbootdocker.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository  extends JpaRepository<Product, Integer> {
}
