package service;

import com.ZEST.JAVA.TEST.dto.ProductRequestDTO;
import com.ZEST.JAVA.TEST.dto.ProductResponseDTO;
import com.ZEST.JAVA.TEST.entities.Product;
import com.ZEST.JAVA.TEST.repository.ProductRepository;
import com.ZEST.JAVA.TEST.service.ProductServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProductServiceImplTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductServiceImpl productService;

    @Test
    void shouldCreateProduct() {

        // 1️⃣ Arrange (Prepare data)

        ProductRequestDTO request = new ProductRequestDTO();
        request.setProductName("Laptop");
        request.setCreatedBy("admin");

        Product savedEntity = new Product();
        savedEntity.setId(1L);
        savedEntity.setProductName("Laptop");
        savedEntity.setCreatedBy("admin");

        when(productRepository.save(any(Product.class)))
                .thenReturn(savedEntity);

        // 2️⃣ Act (Call method)

        ProductResponseDTO response = productService.createProduct(request);

        // 3️⃣ Assert (Verify result)

        assertNotNull(response);
        assertEquals("Laptop", response.getProductName());
        assertEquals("admin", response.getCreatedBy());

        verify(productRepository, times(1)).save(any(Product.class));
    }

    @Test
    void shouldReturnProductById() {

        Product product = new Product();
        product.setId(1L);
        product.setProductName("Phone");
        product.setCreatedBy("admin");

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));

        ProductResponseDTO response = productService.getProductById(1L);

        assertNotNull(response);
        assertEquals("Phone", response.getProductName());
    }
}


