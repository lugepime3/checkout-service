package com.digital.checkout_service.service;

import com.digital.checkout_service.model.Checkout;
import com.digital.checkout_service.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import com.digital.checkout_service.model.Product;

@Service
public class CheckoutServiceImpl implements CheckoutService {
    private final ProductService productService;

    @Autowired
    public CheckoutServiceImpl(ProductService productService) {
        this.productService = productService;
    }

    @Override
    public Checkout buildCheckout(List<String> productIds) {
        Double total = 0.00;
        for(String id:productIds){
            Product product = productService.getProduct(id);
            total += product.getPrice();

        }
        return Checkout.builder()
                .id("234")
                .url("www")
                .totalAmount(String.format("%.2f", total))
                .availableMethods(List.of("CREDIT_CARD", "PAYPAL"))
                .build();
    }
}
