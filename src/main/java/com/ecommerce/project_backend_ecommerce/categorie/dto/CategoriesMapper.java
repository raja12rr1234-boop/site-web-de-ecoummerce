package com.ecommerce.project_backend_ecommerce.categorie.dto;

import org.springframework.stereotype.Component;

import com.ecommerce.project_backend_ecommerce.categorie.module.Categorie;
import com.ecommerce.project_backend_ecommerce.product.dto.ProductMapper;
import com.ecommerce.project_backend_ecommerce.product.module.Product;

@Component
public class CategoriesMapper {

    private final ProductMapper productMapper;

    public CategoriesMapper(ProductMapper productMapper) {
        this.productMapper = productMapper;
    }

    public CategoriesResponse toResponsee(Categorie categorie) {
        if (categorie == null) {
            return null;
        }
        return new CategoriesResponse(
                categorie.getId(),
                categorie.getNom(),
                categorie.getDescription(),

                categorie.getProduct() != null ? categorie.getProduct().stream().map(Product::getId).toList() : null
            );
    }

    public Categorie toEntite(CategorieRequest categorieRequest) {

        if (categorieRequest == null) {
            return null;
        }

        Categorie categorie = new Categorie();

        categorie.setNom(categorieRequest.getNom());
        categorie.setDescription(categorieRequest.getDescription());
        return categorie;
    }

    public void updatefrome(CategorieRequest categorieRequest, Categorie categorie) {

        if (categorieRequest == null || categorie == null) {
            return;
        }

        if (categorieRequest.getNom() != null && !categorieRequest.getNom().isBlank()) {

            categorie.setNom(categorieRequest.getNom());
        }
        if (categorieRequest.getDescription() != null && !categorieRequest.getDescription().isBlank()) {
            categorie.setDescription(categorieRequest.getDescription());
        }

    }
}
