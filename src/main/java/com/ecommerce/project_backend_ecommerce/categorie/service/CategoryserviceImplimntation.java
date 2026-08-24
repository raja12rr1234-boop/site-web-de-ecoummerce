package com.ecommerce.project_backend_ecommerce.categorie.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ecommerce.project_backend_ecommerce.categorie.Respository.CategorieREspository;
import com.ecommerce.project_backend_ecommerce.categorie.dto.CategorieRequest;
import com.ecommerce.project_backend_ecommerce.categorie.dto.CategoriesMapper;
import com.ecommerce.project_backend_ecommerce.categorie.dto.CategoriesResponse;
import com.ecommerce.project_backend_ecommerce.categorie.module.Categorie;
import com.ecommerce.project_backend_ecommerce.golbale_exception.Excption_project;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoryserviceImplimntation implements Sservice {

      private final CategorieREspository categorieREspository;
      private final CategoriesMapper categoriesMapper;
      @Override
      public List<CategoriesResponse> findAAll() {
            return categorieREspository.findAll()
                        .stream()
                        .map(categoriesMapper::toResponsee)
                        .toList();
      }

      @Override
      public CategoriesResponse findbyId(Integer id) {
            Categorie categorie = categorieREspository.findById(id)
                        .orElseThrow(() -> new Excption_project("id is not found" + id));
            return categoriesMapper.toResponsee(categorie);
      }

      @Override

      public CategoriesResponse Save(CategorieRequest request) {

            Categorie categorie = categoriesMapper.toEntite(request);
            Categorie save = categorieREspository.save(categorie);
            return categoriesMapper.toResponsee(save);
      }

      @Override

      public CategoriesResponse UpdateCategorie(Integer id, CategorieRequest categorieRequest) {

            Categorie categorie = categorieREspository.findById(id)
                        .orElseThrow(() -> new Excption_project(" id is not found" + id));

            categoriesMapper.updatefrome(categorieRequest, categorie);

            Categorie savCategorie = categorieREspository.save(categorie);
            return categoriesMapper.toResponsee(savCategorie);

      }

      public void deltebyid(Integer id) {
          Categorie categorie = categorieREspository.findById(id)
                        .orElseThrow(() -> new Excption_project(" id is not found" + id));
             
                        categorieREspository.deleteById(id);

            
      }
      @Override
      public List<Categorie> findbyCategories(String Categorienom){
            return categorieREspository.findbyCategories(Categorienom);
      }
}
