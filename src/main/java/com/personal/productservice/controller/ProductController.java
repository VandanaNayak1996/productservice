package com.personal.productservice.controller;

import com.personal.productservice.dto.product.CreateProductDto;
import com.personal.productservice.dto.product.CreateProductRequestDto;
import com.personal.productservice.dto.product.CreateProductResponseDto;
import com.personal.productservice.dto.product.GetAllProductsResponseDto;
import com.personal.productservice.dto.product.GetProductDto;
import com.personal.productservice.dto.product.PatchProductResponseDto;
import com.personal.productservice.exceptions.ProductNotFoundException;
import com.personal.productservice.models.Product;
import com.personal.productservice.service.ProductService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController
{

    private RestTemplate restTemplate;
    private ProductService productService;

    public ProductController (@Qualifier("dbProductService") ProductService productService,
                              RestTemplate restTemplate)
    {
        this.productService = productService;
        this.restTemplate = restTemplate;
    }

    @PostMapping("")
    public CreateProductResponseDto createProduct (@RequestHeader("Authorization") String token,
                                                   @RequestBody CreateProductRequestDto createProductRequestDto)
    {
        boolean isAuthenticated = restTemplate.getForObject("http://userService/auth/validate?token=" + token,
            Boolean.class);

        if (!isAuthenticated) {
            return null;
        }

        Product product = productService.createProduct(createProductRequestDto.toProduct());

        return CreateProductResponseDto.fromProduct(product);
    }

    @GetMapping("")
    public GetAllProductsResponseDto getAllProducts ()
    {
        List<Product> products = productService.getAllProducts();
        GetAllProductsResponseDto response = new GetAllProductsResponseDto();

        List<GetProductDto> getProductResponseDtos = new ArrayList<>();

        for (Product product : products) {
            getProductResponseDtos.add(GetProductDto.from(product));
        }

        response.setProducts(getProductResponseDtos);

        return response;
    }

    @GetMapping("/{id}")
    public String getSingleProduct (@PathVariable("id") Long id)
    {
        return "Here is your product: " + id;
    }

    @DeleteMapping("/{id}")
    public void deleteProduct (@PathVariable("id") Long id)
    {

    }

    @PatchMapping("/{id}")
    public PatchProductResponseDto updateProduct (@PathVariable("id") Long productId,
                                                  @RequestBody CreateProductDto productDto) throws
        ProductNotFoundException
    {
        Product product = productService.partialUpdateProduct(
            productId,
            productDto.toProduct());

        PatchProductResponseDto response = new PatchProductResponseDto();
        response.setProduct(GetProductDto.from(product));

        return response;
    }
}