package com.fresher.freshproject;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
public class ProductController {

    @Autowired
ProductService service;
@GetMapping("/test")
    public List<Product > getproducts () {
        return service.getProducts();
    }

    @GetMapping("/test/{prodId}")
    public Product getPrdoductById(@PathVariable int prodId) {
    return service.getPrdoductById(prodId);
    }

    @PostMapping ("/MAHI")
    public void addProduct (@RequestBody Product prod) {
        service.addProduct (prod);
    }

}
