package com.example.creatorstorev2.repositories;

import com.example.creatorstorev2.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
