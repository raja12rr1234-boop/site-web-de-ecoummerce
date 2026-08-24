package com.ecommerce.project_backend_ecommerce.product.controller;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ecommerce.project_backend_ecommerce.product.Srevice.SreviceIntreface;
import com.ecommerce.project_backend_ecommerce.product.dto.ProdcutResponse;
import com.ecommerce.project_backend_ecommerce.product.dto.ProductRequest;
import com.ecommerce.project_backend_ecommerce.product.module.Product;

import java.util.List;

@RestController
@RequestMapping("/api/v1/Product")
@CrossOrigin
public class ProductController {

    @Autowired
    private SreviceIntreface sreviceIntreface;

    @GetMapping
    public List<ProdcutResponse> getProducts() {
        return sreviceIntreface.findall();
    }

    @GetMapping("/{id}")
    
    public ProdcutResponse getProduct(@PathVariable @Valid Long id) {
        return sreviceIntreface.findById(id);
    }

    @GetMapping(params = "price")
    public ResponseEntity<List<Product>> findByPrice(@RequestParam Double price) {
        return ResponseEntity.ok(sreviceIntreface.findByPrice(price));
    }

    @PostMapping
    public ResponseEntity<ProdcutResponse> addProduct(@RequestBody ProductRequest req) {
        ProdcutResponse save = sreviceIntreface.addProduct(req);
        return ResponseEntity.status(HttpStatus.CREATED).body(save);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void Deletbyid(@PathVariable Long id) {
        sreviceIntreface.DelteByid(id);
    }
   
    @PutMapping("/{id}")
 public ResponseEntity<ProdcutResponse> Update( @PathVariable("id") Long id , @RequestBody  @Valid ProductRequest req){
      
    return ResponseEntity.ok(sreviceIntreface.updateProduct(req, id));


 }
}
