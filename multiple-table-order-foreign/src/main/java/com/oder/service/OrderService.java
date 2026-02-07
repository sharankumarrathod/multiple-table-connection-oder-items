package com.oder.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.oder.entity.OrderEntity;
import com.oder.repo.OrderRepository;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public List<OrderEntity> getAllOrders() {

        List<OrderEntity> orders = orderRepository.findAll();

        //  This loop will trigger N+1
        for (OrderEntity order : orders) {
            System.out.println(
                    "Order ID: " + order.getOderId() +
                    " Item count: " + order.getItems().size()
            );
        }

        return orders;
    }

    public OrderEntity createOrder(OrderEntity order) {

        for (var item : order.getItems()) {
            item.setOrder(order);
        }

        return orderRepository.save(order);
    }
}
