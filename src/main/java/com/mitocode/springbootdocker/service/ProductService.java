package com.mitocode.springbootdocker.service;

import com.mitocode.springbootdocker.model.Product;

import java.util.List;

public interface ProductService {

    Product save(Product product);
    List<Product> findAll();

}