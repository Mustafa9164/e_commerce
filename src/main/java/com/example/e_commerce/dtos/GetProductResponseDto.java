package com.example.e_commerce.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GetProductResponseDto {

    private String title;
    private String description;
    private double price;
    private int quantity;
    private String imageUrl;
    private double rating;


}
