package com.example.lab2.data.products.data_source.products.local;

import android.content.Context;

import androidx.lifecycle.LiveData;

import com.example.lab2.data.db.AppDataBase;
import com.example.lab2.data.products.model.Product;

import java.util.List;

public class ProductLocalDataSource {

    private ProductDAO productDAO;
    public ProductLocalDataSource(Context context){
        this.productDAO = AppDataBase.getInstance(context).productDao();
    }

    public LiveData<List<Product>> getAllFavs(){
        return productDAO.getAllProducts();
    }

    public void addToFavs(Product product){
        new Thread(new Runnable() {
            @Override
            public void run() {
                productDAO.addToFav(product);
            }
        }).start();

    }

    public void deleteFromFavs(Product product){
        new Thread(new Runnable() {
            @Override
            public void run() {
                productDAO.deleteFromFav(product);
            }
        }).start();

    }
}
