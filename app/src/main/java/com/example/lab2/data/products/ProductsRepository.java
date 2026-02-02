package com.example.lab2.data.products;

import android.app.Application;
import android.content.Context;

import androidx.lifecycle.LiveData;

import com.example.lab2.data.products.data_source.products.local.ProductLocalDataSource;
import com.example.lab2.data.products.data_source.products.remote.ProductRemoteDataSource;
import com.example.lab2.data.products.data_source.products.remote.ProductsNetworkResponse;
import com.example.lab2.data.products.model.Product;

import java.util.List;


public class ProductsRepository {
    ProductLocalDataSource productLocalDataSource;
    ProductRemoteDataSource productRemoteDataSource;

    public ProductsRepository(Context context) {
        this.productLocalDataSource = new ProductLocalDataSource(context);
        this.productRemoteDataSource = new ProductRemoteDataSource();
    }

   public void getAllProducts(ProductsNetworkResponse productsNetworkResponse){
        productRemoteDataSource.getProducts(productsNetworkResponse);
    }
    public void addToFav(Product product){
            productLocalDataSource.addToFavs(product);
    }

    public void deleteProduct(Product product){
            productLocalDataSource.deleteFromFavs(product);
    }

    public LiveData<List<Product>> getFavProducts() {
         return productLocalDataSource.getAllFavs();
    }
}
