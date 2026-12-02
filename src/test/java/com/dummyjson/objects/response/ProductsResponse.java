package com.dummyjson.objects.response;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class ProductsResponse
{

    private Integer id;
    private String title;
    private String description;
    private Double price;
    private Double discountPercentage;
    private Double rating;
    private Integer stock;
    private List<String> tags;
    private String brand;
    private String sku;
    private String weight;
    private String category;
    private String thumbnail;
    private Dimensions dimensions;
    private String warrantyInformation;
    private String shippingInformation;
    private String availabilityStatus;
    private List<Reviews> reviews;
    private String returnPolicy;
    private Integer minimumOrderQuantity;
    private Meta meta;
    private List<String> images;


    @Getter
    @Setter
    public static class Dimensions {
        private Double width;
        private Double height;
        private Double depth;
    }

    @Getter
    @Setter
    public static class Reviews {
        private Integer rating;
        private String comment;
        private String date;
        private String reviewerName;
        private String reviewerEmail;
    }

    @Getter
    @Setter
    public static class Meta {
        private String createdAt;
        private String updatedAt;
        private String barcode;
        private String qrCode;
    }

}
