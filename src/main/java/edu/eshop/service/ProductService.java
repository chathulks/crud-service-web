package edu.eshop.service;

import edu.eshop.dto.Product;

import java.util.List;

public interface ProductService {
    boolean newProduct(Product product);
    List<Product> allProduct(String name, String brand, String color);
    boolean deleteProduct(Integer id);
    boolean updateProduct(Product product);
}
