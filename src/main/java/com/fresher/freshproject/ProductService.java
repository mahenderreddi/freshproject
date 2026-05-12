package com.fresher.freshproject;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ProductService {
@Autowired
    ProductRepo repo;

    public List<Product> getProducts () {
        return repo.findAll();
    }

    public Product getPrdoductById(int prodId) {
       return repo.findById(prodId).orElse(new Product());

    }


    public void addProduct(Product prod) {
        repo.save(prod);
    }
}
