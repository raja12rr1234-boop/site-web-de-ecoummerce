package com.ecommerce.project_backend_ecommerce.product.dto;




public record ProdcutResponse(
       Long id ,
        String nom,
        String  description,
        String  image,
        Long Id_category,
        Double price
        
) {
}