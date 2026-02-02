package com.example.lab2.presentation.all_products.presenter;

import android.app.Application;

import com.example.lab2.data.products.ProductsRepository;
import com.example.lab2.presentation.all_products.view.AllProductsView;
import com.example.lab2.data.products.data_source.products.local.ProductLocalDataSource;
import com.example.lab2.data.products.data_source.products.remote.ProductRemoteDataSource;
import com.example.lab2.data.products.data_source.products.remote.ProductsNetworkResponse;
import com.example.lab2.data.products.model.Product;

import java.util.List;

public class AllProductsPresenterImp implements AllProductsPresenter {
    ProductsRepository repository;
    AllProductsView allProductsView;

    public AllProductsPresenterImp(Application application, AllProductsView allProductsView) {
        this.repository = new ProductsRepository(application);
        this.allProductsView = allProductsView;
    }
    @Override
    public void getAllProducts() {
        repository.getAllProducts(new ProductsNetworkResponse() {
            @Override
            public void onSuccess(List<Product> products) {
                allProductsView.hideLoading();
                allProductsView.showProducts(products);
            }

            @Override
            public void noInternet(String errorMessege) {
                allProductsView.hideLoading();
                allProductsView.showError("No Internet connection");
            }

            @Override
            public void onFailure(String errorMessege) {
                allProductsView.hideLoading();
                allProductsView.showError(errorMessege);
            }
        });

    }
    @Override
    public void addToFav(Product product){
        repository.addToFav(product);
    }
}
