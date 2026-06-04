package com.rikkeiedu.b18_s3.repository;

import com.rikkeiedu.b18_s3.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}