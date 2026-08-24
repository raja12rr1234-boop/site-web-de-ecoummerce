package com.ecommerce.project_backend_ecommerce.categorie.dto;

import java.util.List;

public record CategoriesResponse (
          Integer id ,
        String nom ,
        String descrption,
        List<Long> productId 
){
}
