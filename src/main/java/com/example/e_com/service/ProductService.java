/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.e_com.service;

import com.example.e_com.entity.Product;
import java.util.List;

/**
 *
 * @author user
 */
public interface ProductService {
    Product addProduct(Product product);
    List<Product> getAllProducts();
    Product getProductById(Long id);
    Product updateProduct(Long id,Product product);
    void deleteProduct(Long id);
    List<Product> getProductByCategory(Long id);
}
