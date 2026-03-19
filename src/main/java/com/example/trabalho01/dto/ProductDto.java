package com.example.trabalho01.dto;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
public class ProductDto {

    private long id;
    private String name;
    private String category;
    //private Date createdAt;
    //private Date updatedAt;

    public String toString(){
        return name + " - " + category;
    }

}
