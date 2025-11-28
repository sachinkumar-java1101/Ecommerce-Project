package com.nit.service;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.dto.Purchase;
import com.nit.dto.PurchaseResponse;
import com.nit.entities.Order;
import com.nit.entities.OrderItem;
import com.nit.entities.Customer;
import com.nit.entities.Address;
import com.nit.repo.CustomerRepo;

@Service
public class CheckOutServiceImpl implements CheckOutService {

    @Autowired
    private CustomerRepo customerRepo;

    @Override
    public PurchaseResponse placeOrder(Purchase purchase) {

        // 1. Get order info
        Order order = purchase.getOrder();
        order.setOrderTrackingNumber(UUID.randomUUID().toString());

        // 2. Get order items & add them to order
        for (OrderItem item : purchase.getOrderItems()) {
            order.add(item);
        }

        // 3. Set the address
        Address shippingAddress = purchase.getShippingAddress();
        order.setShippingAddress(shippingAddress);

        // 4. Get customer
        Customer customer = purchase.getCustomer();

        // 5. Add order to customer
        customer.add(order);

        // 6. Save customer (Cascade saves order, items, address)
        customerRepo.save(customer);

        // Return response
        return new PurchaseResponse(order.getOrderTrackingNumber());
    }
}
