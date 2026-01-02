package com.personal.productservice.service.SortingService;

import com.personal.productservice.models.Product;

import java.util.List;

public interface Sorter
{
    List<Product> sort (List<Product> products);
}
