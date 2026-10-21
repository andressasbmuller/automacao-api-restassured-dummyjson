package org.dummyjson.requests;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductsRequest {

    private String title;
    private String description;
    private Integer price;
    private Double discountPercentage;
    private Double rating;
    private Integer stock;
    private String brand;
    private String category;
    private String thumbnail;
}


