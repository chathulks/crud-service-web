package edu.eshop.service.Impl;

import edu.eshop.dto.Product;
import edu.eshop.entity.ProductEntity;
import edu.eshop.repository.ProductRepository;
import edu.eshop.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    final ProductRepository productRepository;
    final ModelMapper modelMapper;

    @Override
    public boolean newProduct(Product product) {
        productRepository.save(modelMapper.map(product, ProductEntity.class));
        return true;
    }

    @Override
    public List<Product> allProduct(String name, String brand, String color) {

        List<ProductEntity> productEntityList;

        if (name != null) {
            productEntityList = productRepository.findByName(name);
        } else if (brand != null) {
            productEntityList = productRepository.findByBrand(brand);
        } else if (brand != null && name != null) {
            productEntityList = productRepository.findByBrandAndName(brand, name);
        } else if (color != null || brand != null) {
            productEntityList = productRepository.findByColorOrBrand(color, brand);
        } else {
            productEntityList = productRepository.findAll();
        }

        ArrayList<Product> productArrayList = new ArrayList<>();

        productEntityList.forEach(productEntity ->
                productArrayList.add(modelMapper.map(productEntity, Product.class))
        );

        return productArrayList;
    }

    @Override
    public boolean deleteProduct(Integer id) {
        productRepository.deleteById(id);
        return true;
    }

    @Override
    public boolean updateProduct(Product product) {
        productRepository.save(modelMapper.map(product,ProductEntity.class));
        return true;
    }
}
