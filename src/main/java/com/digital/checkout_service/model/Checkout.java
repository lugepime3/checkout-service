package com.digital.checkout_service.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;


@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Checkout {
    private String id;
    private String url;
    private String totalAmount;
    private List<String> availableMethods;
}
