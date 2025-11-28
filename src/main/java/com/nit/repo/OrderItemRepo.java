package com.nit.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nit.entities.OrderItem;

public interface OrderItemRepo extends JpaRepository<OrderItem, Long>
{

}
