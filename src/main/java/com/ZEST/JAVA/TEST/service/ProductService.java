package com.ZEST.JAVA.TEST.service;

import com.ZEST.JAVA.TEST.dto.ProductRequestDTO;
import com.ZEST.JAVA.TEST.dto.ProductResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ProductService {


    ProductResponseDTO createProduct(ProductRequestDTO request);

    ProductResponseDTO getProductById(Long id);

    Page<ProductResponseDTO> getAllProducts(Pageable pageable);

    ProductResponseDTO updateProduct(Long id, ProductRequestDTO request);

    void deleteProduct(Long id);

    List<?> getItemsByProductId(Long productId);

    List<ProductResponseDTO> getAllProducts();

}

