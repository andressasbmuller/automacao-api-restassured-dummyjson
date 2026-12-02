package com.dummyjson.objects.response;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class ProductsListResponse {

    private List<Products> Products;
    private Integer total;
    private Integer skip;
    private Integer limit;

    @Getter
    @Setter
    public static class Products {
        private Integer id;
        private String title;
        private String description;
        private String category;
        private Double price;
        private Double discountPercentage;
        private Double rating;
        private Integer stock;
        private List<String> tags;
        private String brand;
        private String sku;
        private Integer weight;
        private String warrantyInformation;
        private String shippingInformation;
        private String availabilityStatus;
        private Dimensions dimensions;
        private List<Review> reviews;
        private String returnPolicy;
        private Integer minimumOrderQuantity;
        private Integer maximumOrderQuantity;
        private Meta meta;
        private List<String> images;
        private String thumbnail;

        @Getter
        @Setter
        public static class Dimensions {

            private Double width;
            private Double height;
            private Double depth;

        }

        @Getter
        @Setter
        public static class Review {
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
}
