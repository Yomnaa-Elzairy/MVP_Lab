package com.example.lab2.presentation.fav.presenter;

import androidx.lifecycle.LiveData;

import com.example.lab2.data.products.model.Product;

import java.util.List;

public interface FavPresenter {
    LiveData<List<Product>> getFavProducts();
    void deleteFromFav(Product product);
}
