package com.nit.dto;

import java.util.Set;

import com.nit.entities.Address;
import com.nit.entities.Customer;
import com.nit.entities.Order;
import com.nit.entities.OrderItem;


import lombok.Data;

@Data
public class Purchase {
    private Customer customer;
    private Address shippingAddress;
    private Order order;
    private Set<OrderItem> orderItems;
}
