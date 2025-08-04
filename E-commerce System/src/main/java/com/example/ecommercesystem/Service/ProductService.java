package com.example.ecommercesystem.Service;

import com.example.ecommercesystem.Model.Product;
import com.example.ecommercesystem.Repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;

    public List<Product> getProducts() {
        return productRepository.findAll();
    }
    public void addProduct(Product product) {
        productRepository.save(product);
    }
    public Boolean updateProduct(Integer id,Product product) {
        Product oldProduct = productRepository.getById(id);
        if (oldProduct == null) {
            return false;
        }
        oldProduct.setName(product.getName());
        oldProduct.setPrice(product.getPrice());
        oldProduct.setCategoryID(product.getCategoryID());
        productRepository.save(oldProduct);
        return true;

    }
    public Boolean deleteProduct(Integer id) {
        Product oldProduct = productRepository.getById(id);
        if (oldProduct == null) {
            return false;
        }
        productRepository.delete(oldProduct);
        return true;
    }

    public Product getProductById(Integer productId) {
        return productRepository.getById(productId);
    }
}
