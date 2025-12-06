package com.digital.checkout_service.client;

import com.digital.checkout_service.model.Product;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "product-service")
public interface ProductClient {

    @RequestMapping(method = RequestMethod.GET, value = "/products")
    Product getProduct(@RequestParam String id);
}
