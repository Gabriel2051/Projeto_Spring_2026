package com.example.trabalho01.dto;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
public class CategoryDto {

    private long id;
    private String name;
    private String category;
    private ProductDto product;

}