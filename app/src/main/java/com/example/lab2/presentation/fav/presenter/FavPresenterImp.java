package com.example.lab2.presentation.fav.presenter;

import android.app.Application;
import android.content.Context;

import androidx.lifecycle.LiveData;

import com.example.lab2.data.products.ProductsRepository;
import com.example.lab2.data.products.data_source.products.local.ProductLocalDataSource;
import com.example.lab2.data.products.model.Product;

import java.util.List;

public class FavPresenterImp implements FavPresenter {
    ProductsRepository repository;

    public FavPresenterImp(Context context) {
        this.repository = new ProductsRepository(context);
    }

    @Override
    public LiveData<List<Product>> getFavProducts() {
        return repository.getFavProducts();
    }

    @Override
    public void deleteFromFav(Product product) {
        repository.deleteProduct(product);
    }
}
