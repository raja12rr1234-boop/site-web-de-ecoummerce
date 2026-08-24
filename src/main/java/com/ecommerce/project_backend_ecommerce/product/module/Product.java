package com.ecommerce.project_backend_ecommerce.product.module;


import com.ecommerce.project_backend_ecommerce.categorie.module.Categorie;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "products")
@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String description;
    private Double price;
    private String image;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id")
    private Categorie id_categorie ;

}
