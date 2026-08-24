package com.ecommerce.project_backend_ecommerce.categorie.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.project_backend_ecommerce.categorie.dto.CategorieRequest;
import com.ecommerce.project_backend_ecommerce.categorie.dto.CategoriesResponse;
import com.ecommerce.project_backend_ecommerce.categorie.service.Sservice;

@RestController
@RequestMapping("/api/v1/Categorie")
@CrossOrigin
public class CategorieControlle {

    @Autowired
    private Sservice sservice;

    @GetMapping

    public List<CategoriesResponse> findAll() {
        return sservice.findAAll();
    }

    @GetMapping("/{id}")
    public CategoriesResponse findbyId(@PathVariable Integer id) {
        return sservice.findbyId(id);
    }

    @PostMapping
    public ResponseEntity<List<CategoriesResponse>> Save(@RequestBody CategorieRequest categorieRequest) {

        CategoriesResponse response = sservice.Save(categorieRequest);

        return ResponseEntity.status((HttpStatus.CREATED)).build();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void Delte(@PathVariable Integer id) {

        sservice.deltebyid(id);

    }
}
