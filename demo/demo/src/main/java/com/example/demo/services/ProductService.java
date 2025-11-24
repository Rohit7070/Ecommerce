package com.example.demo.services;

import com.example.demo.dto.*;
import org.springframework.data.domain.*;


public interface ProductService {
    ProductResponse AddProduct(ProductRequest request);
    ProductResponse GetProductById(Long id);
    ProductResponse UpdateProduct(Long id, ProductRequest request);
    void DeleteProductById(Long id);
    ProductResponse UpdateQuantity(Long id, QuantityUpdateRequest request);
    Page<ProductResponse> GetAllProducts(String type, Boolean outOfStock, int page, int size, String[] sort);
}


