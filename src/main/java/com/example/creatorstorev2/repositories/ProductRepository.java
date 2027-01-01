package com.example.creatorstorev2.repositories;

import com.example.creatorstorev2.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
