package com.dummyjson.utils;

import com.dummyjson.objects.request.ProductsRequest;
import net.datafaker.Faker;

public class ProductFactory {

    private static final Faker faker = new Faker();

    public static ProductsRequest validProduct() {
        return new ProductsRequest(
                faker.commerce().productName(),
                faker.lorem().sentence(6),
                faker.number().randomDouble(2, 10, 500),
                faker.number().randomDouble(2, 1, 50),
                faker.number().randomDouble(2, 1, 5),
                faker.number().numberBetween(1, 100),
                faker.brand().sport(),
                faker.commerce().department(),
                faker.internet().image()
        );
    }
}
