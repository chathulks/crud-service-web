package edu.eshop.controller;

import edu.eshop.dto.Product;
import edu.eshop.service.Impl.ProductServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("product")
@RequiredArgsConstructor
public class ProductController {

    final ProductServiceImpl productService;

    @PostMapping
    public boolean newProduct(@RequestBody Product product){
        return productService.newProduct(product);
    }

    @GetMapping("/search")
    public List<Product> allProduct(
            @RequestParam(required = false, name = "name")String name,
            @RequestParam(required = false, name = "brand")String brand,
            @RequestParam(required = false, name = "color")String color){
        return productService.allProduct(name, brand, color);
    }

    @DeleteMapping("/delete-by-id/{id}")
    public boolean deleteProduct(@PathVariable Integer id){
        return productService.deleteProduct(id);
    }

    @PatchMapping("/update-by-id/{id}")
    public boolean updateProduct(@RequestBody Integer id){
        return productService.updateProduct(id);
    }

}
