package com.example.creatorstorev2.repositories;

import com.example.creatorstorev2.entities.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}
