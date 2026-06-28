package com.mstore.service;

import com.mstore.dto.ProductDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    public List<ProductDto> getProducts() {

        return List.of(
            new ProductDto(
                1L,
                "iPhone 16 Pro",
                "Apple flagship smartphone",
                129999.00,
                "https://picsum.photos/300?random=1",
                "Electronics",
                true
            ),
            new ProductDto(
                2L,
                "MacBook Pro M4",
                "Apple professional laptop",
                219999.00,
                "https://picsum.photos/300?random=2",
                "Electronics",
                true
            ),
            new ProductDto(
                3L,
                "Sony WH-1000XM5",
                "Noise cancelling headphones",
                29999.00,
                "https://picsum.photos/300?random=3",
                "Audio",
                true
            ),
            new ProductDto(
                4L,
                "Samsung 4K Smart TV",
                "55 inch UHD Smart TV",
                59999.00,
                "https://picsum.photos/300?random=4",
                "Electronics",
                false
            ),
            new ProductDto(
                5L,
                "Nike Air Max",
                "Running shoes",
                8999.00,
                "https://picsum.photos/300?random=5",
                "Footwear",
                true
            )
        );
    }
}