package com.example.meu_primeiro_springboot.service;

import com.example.meu_primeiro_springboot.exceptions.NotFoundException;
import com.example.meu_primeiro_springboot.model.Product;
import com.example.meu_primeiro_springboot.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    public List<Product> findAll(){
        return productRepository.findAll();
    }

    public Product findById(Long id){
        return productRepository.findById(id)
        .orElseThrow(() -> new NotFoundException("Produto não encontrado com id: " + id));
    }

    public Product saveProduct(Product product){
        return productRepository.save(product);
    }

    public void deleteProduct(Long id){
        if (!productRepository.existsById(id)){
            throw new NotFoundException("Produto não encontrado com id: " + id);
        }
        productRepository.deleteById(id);
    }

}
