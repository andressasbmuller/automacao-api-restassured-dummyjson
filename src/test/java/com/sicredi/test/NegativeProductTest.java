package com.sicredi.test;

import com.sicredi.objects.response.ErrorsResponse;
import com.sicredi.services.ProductsService;
import io.restassured.response.Response;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.apache.http.HttpStatus.*;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;

public class NegativeProductTest {

    private ProductsService productsService;

    @BeforeMethod(alwaysRun = true)
    public void setup() {
        productsService = new ProductsService();
    }

    @Test(groups = {"regression"})
    public void deveRetornar404QuandoProdutoNaoEncontrado(){

        Response response = productsService.buscarProductPorId(99999);

        response.then().log().body().statusCode(SC_NOT_FOUND);

        ErrorsResponse error = response.as(ErrorsResponse.class);
        assertNotNull(error, "A mensagem de erro não pode ser nula");
        assertEquals("Product with id '99999' not found", error.getMessage());

    }

    @Test(groups = {"regression"})
    public void deveRetornar401AoListarProdutosComTokenExpirado(){

        Response response = productsService.listarProdutosComTokenExpirado();

        response.then().log().body().statusCode(SC_UNAUTHORIZED);
        ErrorsResponse error = response.as(ErrorsResponse.class);
        assertNotNull(error, "A mensagem de erro não pode ser nula");
        assertEquals("Invalid/Expired Token!", error.getMessage());

    }


}
