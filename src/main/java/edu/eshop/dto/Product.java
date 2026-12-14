package edu.eshop.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
@ToString
public class Product {
    private Integer id;
    private String name;
    private String description;
    private String brand;
    private String color;
    private Double price;
    private String pCondition;
}
