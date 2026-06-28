package com.mstore.service;
import com.mstore.dto.CategoryDto;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class CategoryService {
    
    public List<CategoryDto> getCategories() {
        System.out.println("Fetching categories from Salesforce...");
        // Implementation for fetching categories
        List<CategoryDto> categories = new ArrayList<>();
        categories.add(new CategoryDto(
            "1",
            "Electronics",
            "https://picsum.photos/300?random=6"
        ));
        return categories;
    }
}