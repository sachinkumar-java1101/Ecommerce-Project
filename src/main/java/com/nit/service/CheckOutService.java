package com.nit.service;

import com.nit.dto.Purchase;
import com.nit.dto.PurchaseResponse;

public interface CheckOutService 
{
	PurchaseResponse placeOrder(Purchase purchase);

}
