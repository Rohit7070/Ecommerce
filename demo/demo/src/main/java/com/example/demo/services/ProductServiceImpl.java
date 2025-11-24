package com.example.demo.services;

import com.example.demo.dto.ProductRequest;
import com.example.demo.dto.ProductResponse;
import com.example.demo.dto.QuantityUpdateRequest;
import com.example.demo.entities.Category;
import com.example.demo.entities.Tag;
import com.example.demo.exceptionHandler.ApiException;
import com.example.demo.repositories.CategoryRepository;
import com.example.demo.repositories.ProductRepository;
import com.example.demo.entities.Product;
import com.example.demo.repositories.TagRepository;
import com.example.demo.utils.ProductMapper;
import com.example.demo.utils.ProductSpecification;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepo;
    private final CategoryRepository categoryRepo;
    private final TagRepository tagRepo;

    @Autowired
    public ProductServiceImpl(ProductRepository repo,
                              CategoryRepository categoryRepo,
                              TagRepository tagRepo) {
        this.productRepo = repo;
        this.categoryRepo = categoryRepo;
        this.tagRepo = tagRepo;
    }

    @Override
    public ProductResponse AddProduct(ProductRequest request) {

        Product p = ProductMapper.toEntity(request);

        // Attach Category
        if (request.getCategoryId() != null) {
            Category cat = categoryRepo.findById(request.getCategoryId())
                    .orElseThrow(() -> new EntityNotFoundException("Category not found"));
            p.setCategory(cat);
        }

        // Attach Tags
        if (request.getTagIds() != null && !request.getTagIds().isEmpty()) {
            Set<Tag> tags = tagRepo.findAllById(request.getTagIds())
                    .stream().collect(Collectors.toSet());
            p.setTags(tags);
        }

        Product saved = productRepo.save(p);
        return ProductMapper.toResponse(saved);
    }

    // =====================================================================
    // GET BY ID
    // =====================================================================
    @Override
    @Transactional
    public ProductResponse GetProductById(Long id) {
        Product p = productRepo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Product not found"));

        return ProductMapper.toResponse(p);
    }

    @Override
    public ProductResponse UpdateProduct(Long id, ProductRequest request) {

        Product p = productRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product not found: " + id));

        ProductMapper.updateEntityFromRequest(p, request);

        if (request.getCategoryId() != null) {
            Category cat = categoryRepo.findById(request.getCategoryId())
                    .orElseThrow(() -> new EntityNotFoundException("Category not found"));
            p.setCategory(cat);
        }

        if (request.getTagIds() != null) {
            Set<Tag> tags = tagRepo.findAllById(request.getTagIds())
                    .stream().collect(Collectors.toSet());
            p.setTags(tags);
        }

        Product saved = productRepo.save(p);
        return ProductMapper.toResponse(saved);
    }

    @Override
    public void DeleteProductById(Long id) {
        if (!productRepo.existsById(id))
            throw new EntityNotFoundException("Product not found: " + id);
        productRepo.deleteById(id);
    }

    @Override
    public ProductResponse UpdateQuantity(Long id, QuantityUpdateRequest req) {

        Product product = productRepo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Product not found"));

        int currentQty = product.getQuantity();
        int newQty = currentQty;

        if (req.getOp() == QuantityUpdateRequest.Operation.DECREASE) {
            if (currentQty == 0) {
                throw new ApiException("Product is already out of stock");
            }

            newQty = currentQty - req.getAmount();
            if (newQty < 0) newQty = 0;
        }

        if (req.getOp() == QuantityUpdateRequest.Operation.INCREASE) {
            newQty = currentQty + req.getAmount();
        }

        product.setQuantity(newQty);
        product.setOutOfStock(newQty <= 0);

        Product saved = productRepo.save(product);
        return ProductMapper.toResponse(saved);
    }

    // =====================================================================
    // GET ALL PRODUCTS WITH FILTERS
    // =====================================================================
    @Override
    @Transactional
    public Page<ProductResponse> GetAllProducts(
            String type,
            Boolean outOfStock,
            int page,
            int size,
            String[] sort) {

        Sort sortObj;
        try {
            String[] sortParts = sort[0].split(",");
            String sortField = sortParts[0];
            String direction = sortParts.length > 1 ? sortParts[1] : "asc";
            sortObj = Sort.by(Sort.Direction.fromString(direction), sortField);
        } catch (Exception e) {
            sortObj = Sort.by("id").ascending();
        }

        Pageable pageable = PageRequest.of(page, size, sortObj);

        Specification<Product> spec =
                ProductSpecification.filterBy(type, outOfStock);

        Page<Product> products = productRepo.findAll(spec, pageable);

        return products.map(ProductMapper::toResponse);
    }

}
