package com.ecommerce.project_backend_ecommerce.categorie.dto;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CategorieRequest {

      
      @NotBlank(message = " nom is not fund")
       private String  nom;
      @NotBlank(message = "descrption is not fund")
      private String description;
      @NotNull(message = "id product is not fund")
      private List<Long> productId;
}
