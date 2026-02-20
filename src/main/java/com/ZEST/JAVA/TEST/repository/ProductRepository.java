package com.ZEST.JAVA.TEST.repository;

import com.ZEST.JAVA.TEST.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Long> {

}
