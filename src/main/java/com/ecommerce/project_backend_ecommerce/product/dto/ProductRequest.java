package com.ecommerce.project_backend_ecommerce.product.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductRequest {

    @NotBlank(message = " name is fund")
    private String name;
    @NotBlank(message = " descrption is fund")
    private String description;
    @NotNull(message = " price is note fund")
    @Positive(message = "Price must be greater than zero")
    private Double price;
    @NotBlank(message = " image is fund")
    private String image;
    @NotNull(message = " category is fund")
    private Long id_categorie ;
}
