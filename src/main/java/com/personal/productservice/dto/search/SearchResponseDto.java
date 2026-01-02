package com.personal.productservice.dto.search;

import com.personal.productservice.dto.product.GetProductDto;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.domain.Page;

@Getter
@Setter
public class SearchResponseDto
{
    private Page<GetProductDto> productsPage;
}