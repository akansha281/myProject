package com.bitsnbites.product.mapper;

import com.bitsnbites.product.dto.ProductDTO;
import com.bitsnbites.product.entity.Category;
import com.bitsnbites.product.entity.Product;

public class ProductMapper {

    //entity to DTO
    public static ProductDTO toProductDTO(Product product){
        return new ProductDTO(product.getId(), product.getName(), product.getDescription(), product.getPrice(), product.getCategory().getId());
    }

    //DTO to entity
    public static Product toProductEntity(ProductDTO productDTO, Category category){
        Product product=new Product();
        product.setName(productDTO.getName());
        product.setDescription(productDTO.getDescription());
        product.setCategory(category);
        product.setPrice(productDTO.getPrice());

        return product;

    }
}
