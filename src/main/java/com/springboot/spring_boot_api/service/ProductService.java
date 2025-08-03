package com.springboot.spring_boot_api.service;

import com.springboot.spring_boot_api.model.Product;
import com.springboot.spring_boot_api.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    //find all the product
    public List<Product> getAllProduct() {
        return productRepository.findAll();
    }
    //find product by id
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }
    //find product by category
    public List<Product> getProductByCategory(String categoryName) {
        return productRepository.findProductByCategory(categoryName);
    }



    public List<Product> getProductsByProductName(String name) {
        return productRepository.findProductByCategory(name);
    }

    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    public void deleteProduct(Product  product){
        productRepository.delete(product);
    }

}
