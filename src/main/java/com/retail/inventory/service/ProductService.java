package com.retail.inventory.service;

import com.retail.inventory.model.Product;
import com.retail.inventory.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    public Product updateProduct(Long id, Product productDetails) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id " + id));
        product.setProductName(productDetails.getProductName());
        product.setDescription(productDetails.getDescription());
        product.setCategory(productDetails.getCategory());
        product.setMinThreshold(productDetails.getMinThreshold());
        return productRepository.save(product);
    }

    public List<Product> getProductsByCategoryName(String categoryName) {
        return productRepository.findByCategoryName(categoryName);
    }

    public List<Product> getProductsByProductName(String name) {
        return productRepository.findByProductName(name);
    }

    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new com.retail.inventory.exception.ResourceNotFoundException("Product not found with id " + id);
        }
        productRepository.deleteById(id);
    }
}
