package com.ecommerce.project_backend_ecommerce.product.Srevice;

import org.springframework.stereotype.Component;

import com.ecommerce.project_backend_ecommerce.product.dto.ProdcutResponse;
import com.ecommerce.project_backend_ecommerce.product.dto.ProductRequest;
import com.ecommerce.project_backend_ecommerce.product.module.Product;

import java.util.List;
import java.util.Optional;

@Component
public interface SreviceIntreface {
  public List<ProdcutResponse> findall();

  public ProdcutResponse findById(Long id);

  public ProdcutResponse addProduct(ProductRequest productRequest);

  public ProdcutResponse updateProduct(ProductRequest productRequest, Long id);

  public void DelteByid(Long id);

  public List<Product> findByPrice(Double price);

  public List<Product> findByPriceLessThanEqual(Double maxPrice);

  public Optional<Product> findByName(String name);
}
