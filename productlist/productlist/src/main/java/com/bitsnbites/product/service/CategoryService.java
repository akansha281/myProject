package com.bitsnbites.product.service;

import com.bitsnbites.product.dto.CategoryDTO;
import com.bitsnbites.product.entity.Category;
import com.bitsnbites.product.mapper.CategoryMapper;
import com.bitsnbites.product.repository.CategoryRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;
    //create categories
    public CategoryDTO createCategory(CategoryDTO categoryDTO){

        Category category= CategoryMapper.toCategoryEntity(categoryDTO);
        category= categoryRepository.save(category);
        return CategoryMapper.toCategoryDTO(category);




    }

    //get all categories

    //get category by id

    //delete category
}
