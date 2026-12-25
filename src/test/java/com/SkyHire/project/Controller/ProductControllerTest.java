package com.SkyHire.project.Controller;

import static org.mockito.Mockito.when;

import java.util.Optional;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request
        .MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result
        .MockMvcResultMatchers.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.SkyHire.project.Entity.Product;
import com.SkyHire.project.Repository.ProductRepo;
import com.SkyHire.project.Service.ProductService;
import com.SkyHire.project.Service.Implementation.ProductServiceImpl;

@WebMvcTest (ProductController.class)
public class ProductControllerTest {
@Autowired 
    private MockMvc mockMvc;
 

    @MockitoBean 
    private ProductServiceImpl productServiceImpl;

    @Test 
    @WithMockUser
    void shouldReturnUser() throws Exception{

        Product product=new Product();

        product.setProductID(1L);
        product.setName("Drone");

        when(productServiceImpl.getProductByID(1L))
        .thenReturn(product);


        mockMvc.perform(get("/getProduct/1"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.productID").value(1))
        .andExpect(jsonPath("$.name").value("Drone"));
        

    }

    
}
