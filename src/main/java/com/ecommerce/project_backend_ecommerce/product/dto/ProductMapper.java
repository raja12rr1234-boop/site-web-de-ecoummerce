package com.ecommerce.project_backend_ecommerce.product.dto;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.ecommerce.project_backend_ecommerce.product.module.Product;


@Mapper(componentModel = "spring")
public interface ProductMapper {

   ProdcutResponse toResponse( Product product);
List<ProdcutResponse> toResponseList(List<Product> product);
    @Mapping(target = "id", ignore = true)
    @Mapping(target  =   "id_categorie", ignore = true)
    Product toEntity(ProductRequest productRequest);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "id_categorie", ignore = true)
    void updateProductFromRequest(ProductRequest productRequest, @MappingTarget Product product);
}