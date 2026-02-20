package com.ZEST.JAVA.TEST.service;

import com.ZEST.JAVA.TEST.dto.ItemResponseDTO;
import com.ZEST.JAVA.TEST.dto.ProductRequestDTO;
import com.ZEST.JAVA.TEST.dto.ProductResponseDTO;
import com.ZEST.JAVA.TEST.entities.Product;
import com.ZEST.JAVA.TEST.exception.ResourceNotFoundException;
import com.ZEST.JAVA.TEST.mapper.ProductMapper;
import com.ZEST.JAVA.TEST.repository.ItemRepository;
import com.ZEST.JAVA.TEST.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ItemRepository itemRepository;

    public ProductServiceImpl(ItemRepository itemRepository, ProductRepository productRepository) {
        this.itemRepository = itemRepository;
        this.productRepository = productRepository;
    }

    @Override
    public ProductResponseDTO createProduct(ProductRequestDTO request) {

        Product product = Product.builder()
                .productName(request.productName())
                .createdBy("SYSTEM")
                .createdOn(LocalDateTime.now())
                .build();

        return ProductMapper.toDTO(productRepository.save(product));
    }

    @Override
    public ProductResponseDTO getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        return ProductMapper.toDTO(product);
    }

    @Override
    public Page<ProductResponseDTO> getAllProducts(Pageable pageable) {
        return productRepository.findAll(pageable)
                .map(ProductMapper::toDTO);
    }

    @Override
    public ProductResponseDTO updateProduct(Long id, ProductRequestDTO request) {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        product.setProductName(request.productName());
        product.setModifiedBy("SYSTEM");
        product.setModifiedOn(LocalDateTime.now());

        return ProductMapper.toDTO(productRepository.save(product));
    }

    @Override
    public void deleteProduct(Long id) {

        if (!productRepository.existsById(id)) {
            throw new ResourceNotFoundException("Product not found");
        }

        productRepository.deleteById(id);
    }

    @Override
    public List<ItemResponseDTO> getItemsByProductId(Long productId) {

        return itemRepository.findByProductId(productId)
                .stream()
                .map(item -> new ItemResponseDTO(
                        item.getId(),
                        item.getQuantity()))
                .toList();
    }

    @Override
    public List<ProductResponseDTO> getAllProducts() {
        return List.of();
    }
}

