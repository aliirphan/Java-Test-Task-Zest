package com.ZEST.JAVA.TEST.mapper;

import com.ZEST.JAVA.TEST.dto.ProductResponseDTO;
import com.ZEST.JAVA.TEST.entities.Product;
import lombok.*;

@AllArgsConstructor
@Builder
@Getter
@Setter
public class ProductMapper {

        public static ProductResponseDTO toDTO(Product product) {
            return new ProductResponseDTO(
                    product.getId(),
                    product.getProductName(),
                    product.getCreatedBy(),
                    product.getCreatedOn()
            );


        }
    }


