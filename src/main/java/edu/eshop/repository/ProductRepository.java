package edu.eshop.repository;

import edu.eshop.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity,Integer> {
    List<ProductEntity> findByName(String name);
    List<ProductEntity> findByBrand(String brand);
    List<ProductEntity> findByBrandAndName(String brand,String name);
    List<ProductEntity> findByColorOrBrand(String color,String brand);
}
