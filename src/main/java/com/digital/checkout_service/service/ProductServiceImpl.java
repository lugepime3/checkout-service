package com.digital.checkout_service.service;

import com.digital.checkout_service.client.ProductClient;
import com.digital.checkout_service.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductServiceImpl implements ProductService{

    private final ProductClient productClient;

    @Autowired
    public ProductServiceImpl(ProductClient productClient) {
        this.productClient = productClient;
    }

    @Override
    public Product getProduct(String id) {
        return productClient.getProduct(id);
    }
}
