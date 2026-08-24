package com.ecommerce.project_backend_ecommerce.categorie.service;

import java.util.List;

import com.ecommerce.project_backend_ecommerce.categorie.dto.CategorieRequest;
import com.ecommerce.project_backend_ecommerce.categorie.dto.CategoriesResponse;
import com.ecommerce.project_backend_ecommerce.categorie.module.Categorie;

public interface Sservice {
    public List<CategoriesResponse> findAAll();
    public CategoriesResponse findbyId(Integer id);
    public CategoriesResponse Save(CategorieRequest request);
    public CategoriesResponse UpdateCategorie(Integer id, CategorieRequest categorieRequest);
     public void deltebyid(Integer id);
    public List<Categorie> findbyCategories(String Categorienom);
}
