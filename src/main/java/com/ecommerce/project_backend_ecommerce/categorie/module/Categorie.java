package com.ecommerce.project_backend_ecommerce.categorie.module;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

import com.ecommerce.project_backend_ecommerce.product.module.Product;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "categories")
@Entity
public class Categorie {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)

    private Integer id;
    private String nom;
    private String description;
   
    @OneToMany(mappedBy =  "categorie" , cascade = CascadeType.ALL)
    private List<Product> product  = new ArrayList<>();

    public Categorie(Integer id , String nom , String description){
        this.id = id;
        this.nom = nom;
        this.description = description;
    }
}
