package com.SkyHire.project.Service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.SkyHire.project.Entity.Product;
import com.SkyHire.project.Repository.ProductRepo;
import com.SkyHire.project.Service.Implementation.ProductServiceImpl;

@ExtendWith(MockitoExtension.class )
public class ProductServiceTest {

    @Mock
    private ProductRepo productRepo;

    @InjectMocks 
    private ProductServiceImpl productServiceImpl;

    @Test
     void shouldReturnUser(){

        Product product= new Product();
        product.setProductID(1L);
        product.setName("Drone");

        System.out.println(product.getName());
        when(productRepo.findById(1L))
        .thenReturn(Optional.of(product));

        Product result=productServiceImpl.getProductByID(1L);

        assertEquals("Drone", result.getName());
        verify(productRepo).findById(1L);
    }

}
