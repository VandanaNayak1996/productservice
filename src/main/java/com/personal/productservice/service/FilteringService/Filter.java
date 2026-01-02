package com.personal.productservice.service.FilteringService;

import com.personal.productservice.models.Product;

import java.util.List;

public interface Filter
{

    List<Product> apply (List<Product> products, List<String> allowedValues);
}