package com.ecommerce.project_backend_ecommerce.categorie.Respository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecommerce.project_backend_ecommerce.categorie.module.Categorie;

@Repository
public interface CategorieREspository  extends JpaRepository<Categorie, Integer> {


    List<Categorie> findbyCategories(String Categorienom);
    


}
