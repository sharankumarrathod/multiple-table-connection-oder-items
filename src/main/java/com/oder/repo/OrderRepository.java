package com.oder.repo;


import org.springframework.data.jpa.repository.JpaRepository;

import com.oder.entity.OrderEntity;

public interface OrderRepository 
        extends JpaRepository<OrderEntity, Integer> {
}
