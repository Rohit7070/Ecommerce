package com.example.demo.controllers;

import com.example.demo.dto.*;
import com.example.demo.services.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService svc;

    public ProductController(ProductService svc) {
        this.svc = svc;
    }

    @PostMapping("/add")
    public ResponseEntity<ProductResponse> AddProduct(@RequestBody ProductRequest request) {
        ProductResponse res = svc.AddProduct(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(res);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<ProductResponse> GetProductById(@PathVariable Long id) {
        return ResponseEntity.ok(svc.GetProductById(id));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> DeleteProductById(@PathVariable Long id) {
        svc.DeleteProductById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ProductResponse> UpdateProduct(@PathVariable Long id,
                                                  @RequestBody ProductRequest request) {
        ProductResponse res = svc.UpdateProduct(id, request);
        return ResponseEntity.ok(res);
    }

    @PatchMapping("/{id}/quantity")
    public ResponseEntity<ProductResponse> ChangeQuantity(@PathVariable Long id,
                                                           @RequestBody QuantityUpdateRequest req) {
        ProductResponse res = svc.UpdateQuantity(id, req);
        return ResponseEntity.ok(res);
    }

    @GetMapping("/getAll")
    public ResponseEntity<Page<ProductResponse>> GetAllProducts(
            @RequestParam(required = false) String type,
            @RequestParam(required = false) Boolean outOfStock,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id,asc") String[] sort) {

        Page<ProductResponse> results = svc.GetAllProducts(type, outOfStock, page, size, sort);
        return ResponseEntity.ok(results);
    }
}
