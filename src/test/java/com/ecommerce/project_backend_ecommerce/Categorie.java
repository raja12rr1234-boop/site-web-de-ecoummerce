package com.ecommerce.project_backend_ecommerce;

import static org.mockito.Mockito.when;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import com.ecommerce.project_backend_ecommerce.categorie.controller.CategorieControlle;
import com.ecommerce.project_backend_ecommerce.categorie.dto.CategoriesResponse;
import com.ecommerce.project_backend_ecommerce.categorie.service.Sservice;

@WebMvcTest(controllers =  CategorieControlle.class ,excludeAutoConfiguration =  {SecurityAutoConfiguration.class})
class Categorietest {

    @Autowired
     private MockMvc mockMvc ;

     @MockBean

     private Sservice sservice ;


     @Test
     @DisplayName("sholud return user deatal and HTTP 200 ok")
     void shold() throws Exception{
       CategoriesResponse response =  new CategoriesResponse(1,"3saar,","tahamiya",List.of(1L));
      when(sservice.findbyId(1)).thenReturn(response);

      mockMvc.perform(get("/api/v1/Categorie/1"))
      .andExpect(status().isOk())
      .andExpect(jsonPath("$.name").value("3sara"));
      
     }
     
    
}
