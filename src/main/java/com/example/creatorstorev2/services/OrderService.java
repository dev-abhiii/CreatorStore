package com.example.creatorstorev2.services;

import com.example.creatorstorev2.dto.OrderItemRequest;
import com.example.creatorstorev2.dto.OrderRequest;
import com.example.creatorstorev2.entities.Order;
import com.example.creatorstorev2.entities.OrderItem;
import com.example.creatorstorev2.entities.Product;
import com.example.creatorstorev2.repositories.OrderRepository;
import com.example.creatorstorev2.repositories.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    @Transactional
    public Order createOrder(OrderRequest orderRequest) {

        List<OrderItem> orderItems = new ArrayList<>();
        BigDecimal totalPrice = BigDecimal.ZERO;

        Order order = new Order();
        order.setCustomerName(orderRequest.getCustomerName());
        order.setCustomerEmail(orderRequest.getCustomerEmail());
        order.setStatus("CONFIRMED");

        Product product = null;
        for (OrderItemRequest itemRequest : orderRequest.getItems()) {
            product = productRepository.findById(itemRequest.getProductId()).
                    orElseThrow(() -> new RuntimeException("Product not found with id" + itemRequest.getProductId()));

            //Checking product stock
            if (product.getStockQuantity()< itemRequest.getQuantity()){
                throw new RuntimeException("Not Enough Stock"+ itemRequest.getProductId());
            }

            //Calculate total price
            BigDecimal priceOfItem = product.getPrice().multiply(BigDecimal.valueOf(itemRequest.getQuantity()));

            totalPrice = totalPrice.add(priceOfItem);

            //Update the product table with latest stock
            product.setStockQuantity(
                    product.getStockQuantity() - itemRequest.getQuantity()
            );
            productRepository.save(product);

            //Builder pattern to make object
            OrderItem orderItem = OrderItem.builder()
                    .order(order)
                    .product(product)
                    .quantity(itemRequest.getQuantity())
                    .priceAtPurchase(product.getPrice())
                    .build();

            orderItems.add(orderItem);
        }

        order.setTotalPrice(totalPrice);
        order.setOrderItems(orderItems);

        return orderRepository.save(order);
    }

    public List<Order> getAllOrders(){
        return orderRepository.findAll();
    }

    public Order getOrderById(Long id){
        Order existingOrder = orderRepository.findById(id)
                .orElseThrow(()->new RuntimeException("No product found with id"+id));

        return existingOrder;
    }
}
