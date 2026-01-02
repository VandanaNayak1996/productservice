package com.personal.productservice.service.FilteringService;

import com.personal.productservice.models.Product;

import java.util.List;

public class BrandFilter implements Filter
{

    @Override
    public List<Product> apply (List<Product> products, List<String> allowedValues)
    {
        return List.of();
    }
}