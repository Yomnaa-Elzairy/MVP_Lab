package com.example.lab2.presentation.all_products.view;

import com.example.lab2.data.products.model.Product;

import java.util.List;

public interface AllProductsView {
    void showLoading();
    void hideLoading();
    void showProducts(List<Product> products);
    void showError(String errorMessage);
}
