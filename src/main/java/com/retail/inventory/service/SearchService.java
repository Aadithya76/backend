package com.retail.inventory.service;

import com.retail.inventory.model.Product;
import com.retail.inventory.model.Category;
import com.retail.inventory.model.Warehouse;
import com.retail.inventory.repository.ProductRepository;
import com.retail.inventory.repository.CategoryRepository;
import com.retail.inventory.repository.WarehouseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class SearchService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private WarehouseRepository warehouseRepository;

    public Map<String, Object> globalSearch(String query) {
        Map<String, Object> results = new HashMap<>();
        results.put("products", productRepository.findByProductNameContainingIgnoreCase(query));
        results.put("categories", categoryRepository.findByCategoryNameContainingIgnoreCase(query));
        results.put("warehouses", warehouseRepository.findByNameContainingIgnoreCase(query));
        return results;
    }
}
