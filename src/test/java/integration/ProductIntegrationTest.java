package integration;

import com.ZEST.JAVA.TEST.dto.ProductRequestDTO;
import com.ZEST.JAVA.TEST.dto.ProductResponseDTO;
import com.ZEST.JAVA.TEST.entities.Product;
import com.ZEST.JAVA.TEST.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase.Replace;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@AutoConfigureTestDatabase(replace = Replace.ANY) // Use H2 for test

public class ProductIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private ProductRepository productRepository;

    @LocalServerPort
    private int port;

    @Test
    void shouldCreateProductAndStoreInDatabase() {

        // 1️⃣ Arrange
        ProductRequestDTO request = new ProductRequestDTO();
        request.setProductName("Integration Laptop");
        request.setCreatedBy("tester");

        // 2️⃣ Act (Call real controller endpoint)
        ResponseEntity<ProductResponseDTO> response =
                restTemplate.postForEntity(
                        "http://localhost:" + port + "/api/products",
                        request,
                        ProductResponseDTO.class
                );

        // 3️⃣ Assert API response
        assertEquals(200, response.getStatusCode().value());
        assertNotNull(response.getBody());
        assertEquals("Integration Laptop", response.getBody().getProductName());

        // 4️⃣ Assert Data stored in H2 database
        Product saved = productRepository.findById(response.getBody().getId()).orElse(null);

        assertNotNull(saved);
        assertEquals("Integration Laptop", saved.getProductName());
    }
}
