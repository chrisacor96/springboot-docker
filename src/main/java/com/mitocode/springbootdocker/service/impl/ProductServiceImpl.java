package com.mitocode.springbootdocker.service.impl;

import com.mitocode.springbootdocker.model.Product;
import com.mitocode.springbootdocker.repository.ProductRepository;
import com.mitocode.springbootdocker.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;

    @Override
    public Product save(Product product) {
        return repository.save(product);

    }

    @Override
    public List<Product> findAll() {
        return repository.findAll();
    }

}
