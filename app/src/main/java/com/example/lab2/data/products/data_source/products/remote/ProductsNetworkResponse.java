package com.example.lab2.data.products.data_source.products.remote;

import com.example.lab2.data.products.model.Product;

import java.util.List;

public interface ProductsNetworkResponse {
    public void onSuccess(List<Product> products);
    public void noInternet(String errorMessege);
    public void onFailure(String ErrorMessege);
}
