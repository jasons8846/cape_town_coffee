package com.jasons.coffeewiki.controllers;

import com.jasons.coffeewiki.api.SearchApi;
import com.jasons.coffeewiki.entities.dynamodb.ProductDynamo;
import com.jasons.coffeewiki.model.*;
import com.jasons.coffeewiki.services.ProductService;
import jakarta.validation.ConstraintViolationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
public class SearchController implements SearchApi {

    @Autowired
    ProductService productService;

    private static final Logger log =
            LoggerFactory.getLogger(CompanyController.class);

    @Override
    public ResponseEntity<SearchProductsResponseWrapper> searchProducts(String searchTerm, String xCorrelationId) {
        log.info("CorrletationId: " + xCorrelationId +   " || GET /v1/product/search initiated");
        SearchProductsResponseWrapper wrapper = new SearchProductsResponseWrapper();
        SearchProductsResponse response = new SearchProductsResponse();

        List<ProductDynamo> productDynamoList = new ArrayList<>();
        List<Product> productList = new ArrayList<>();

        productDynamoList = productService.searchProductByName(searchTerm);

        productDynamoList.stream().forEach(element -> {
            Product product = new Product();
            ProductVariant productVariant = new ProductVariant();
            ProductSize productSize = new ProductSize();

            product.setCompanyCode(element.getCompanyCode());
            product.setCode(element.getCode());
            product.setName(element.getName());
            product.setPrice(element.getPrice());
            product.setCurrency(element.getCurrency());
            product.setSequence(element.getSequence());
            product.setUpdateDate(element.getUpdateDate());

            if(element.getProductVariant() != null) {
                productVariant.setDescription(element.getProductVariant().get("description"));
                productVariant.setSequence(Integer.valueOf(element.getProductVariant().get("sequence")));
                product.setVariant(productVariant);
            }

            if(element.getProductSize() != null) {
                productSize.setDescription(element.getProductSize().get("description"));
                productSize.setSequence(Integer.valueOf(element.getProductSize().get("sequence")));
                product.setSize(productSize);
            }


            productList.add(product);
        });

        response.setProducts(productList);
        wrapper.setData(response);

        log.info("CorrletationId: " + xCorrelationId +   " ||  GET /v1/product/search successful");

        return ResponseEntity.status(HttpStatus.OK)
                .body(wrapper);
    }
}
