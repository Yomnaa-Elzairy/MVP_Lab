package com.example.lab2.data.products.model;

import java.util.List;

public class ProductsResponse {
    private List<Product> products;

    public ProductsResponse(List<Product> products) {
        this.products = products;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }
}
