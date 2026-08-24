package com.ecommerce.project_backend_ecommerce.product.Srevice;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.ecommerce.project_backend_ecommerce.golbale_exception.Excption_project;
import com.ecommerce.project_backend_ecommerce.product.Respository.ProductRepository;
import com.ecommerce.project_backend_ecommerce.product.dto.ProdcutResponse;
import com.ecommerce.project_backend_ecommerce.product.dto.ProductMapper;
import com.ecommerce.project_backend_ecommerce.product.dto.ProductRequest;
import com.ecommerce.project_backend_ecommerce.product.module.Product;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class serviceimplimenation implements SreviceIntreface {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Override
    public List<ProdcutResponse> findall() {
        return productRepository.findAll()
                .stream()
                .map(productMapper::toResponse)
                .toList();
    }

    @Override
    public ProdcutResponse findById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new Excption_project("is not found" + id));
        return productMapper.toResponse(product);
    }

    @Override
    public ProdcutResponse addProduct(ProductRequest PRequest) {
        Product product = productMapper.toEntity(PRequest);
        Product Save = productRepository.save(product);
        return productMapper.toResponse(Save);
    }

    @Override
    public ProdcutResponse updateProduct(ProductRequest productRequest, Long id) {
        Product Update = productRepository.findById(id)
                .orElseThrow(() -> new Excption_project("id not found" + id));
        Product pro = productMapper.toEntity(productRequest);

        pro.setNom(pro.getNom());
        pro.setId_categorie(pro.getId_categorie());
        pro.setPrice(pro.getPrice());
        pro.setImage(pro.getImage());
        Product save = productRepository.save(pro);
        return productMapper.toResponse(save);
    }

    @Override
    public void DelteByid(Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new Excption_project("id not fund" + id));
        productRepository.deleteById(id);
    }

    @Override
    public List<Product> findByPrice(Double price) {

        return productRepository.findByPrice(price);
    }

    @Override
    public List<Product> findByPriceLessThanEqual(Double maxPrice) {
        return productRepository.findByPriceLessThanEqual(maxPrice);
    }

    @Override
    public Optional<Product> findByName(String name) {
        return productRepository.findByName(name);
    }
}
