/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.example.e_com.service;

import com.example.e_com.entity.Category;
import com.example.e_com.entity.Product;
import com.example.e_com.repository.CategoryRepository;
import com.example.e_com.repository.ProductRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author user
 */
@Service
public class ProductServiceImpl implements ProductService{
    
    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;
    
    @Override
    public Product addProduct(Product product){
        if(productRepository.existsByName(product.getName())){
            throw new RuntimeException ("product already exists");
        }
        return productRepository.save(product);
    }
    
    @Override
    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }
    
    @Override
    public Product getProductById(Long id){
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException ("product is not found of id"+id)); 
    }
    
    @Override
    public Product updateProduct(Long id,Product product){
        Product existing = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException ("Product not available"));
        
        existing.setName(product.getName());
        return productRepository.save(existing);
    }
    
    @Override
    public void deleteProduct(Long id){
        Product existing = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException ("Product not available"));
        productRepository.delete(existing);        
    }
    
    @Override
    public List<Product> getProductByCategory(Long id){
        Category existing = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found of id"+id));
        return productRepository.findByCategory(existing);
    }
}
