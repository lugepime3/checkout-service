package com.digital.checkout_service.service;

import com.digital.checkout_service.model.Checkout;

import java.util.List;

public interface CheckoutService {
   Checkout buildCheckout(List<String> productIds);
}
