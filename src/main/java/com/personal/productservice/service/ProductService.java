package com.personal.productservice.service;

import com.personal.productservice.exceptions.ProductNotFoundException;
import com.personal.productservice.models.Product;

import java.util.List;

public interface ProductService
{

    Product createProduct (Product product);

    List<Product> getAllProducts ();

    Product partialUpdateProduct (Long productId, Product product) throws
        ProductNotFoundException;
}