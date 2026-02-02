package com.example.lab2.presentation.all_products.presenter;

import com.example.lab2.data.products.model.Product;

public interface AllProductsPresenter {
    void getAllProducts();
    void addToFav(Product product);
}
