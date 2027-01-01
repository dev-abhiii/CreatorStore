package com.example.creatorstorev2.services;

import com.example.creatorstorev2.entities.Product;
import com.example.creatorstorev2.repositories.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;

    public Product createProduct(Product product){
        return productRepository.save(product);
    }

    public Product updateProduct(Long id,Product product){
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("No product found with id"+ id));

        existingProduct.setName(product.getName());
        existingProduct.setDescription(product.getDescription());
        existingProduct.setCategory(product.getCategory());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setStockQuantity(product.getStockQuantity());

        return productRepository.save(product);
    }

    public List<Product> getProducts(){
        return productRepository.findAll();
    }

    public Product getProductById(Long id){
        return productRepository.findById(id).orElseThrow(()-> new RuntimeException("No product with id"+id));
    }

    public void deleteProduct(Long id){
        if(!productRepository.existsById(id))
            throw new RuntimeException("No product found with id" + id);

        productRepository.deleteById(id);

        // or you can just do:
        // productRepository.deleteById(id); because this does not give an exception even if product with id is not found, it just silently skips over it.
    }
}
