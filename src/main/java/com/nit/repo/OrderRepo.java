package com.nit.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nit.entities.Order;

public interface OrderRepo extends JpaRepository<Order, Long> {

}
