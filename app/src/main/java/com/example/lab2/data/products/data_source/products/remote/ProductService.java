package com.example.lab2.data.products.data_source.products.remote;


import com.example.lab2.data.products.model.ProductsResponse;

import retrofit2.Call;
import retrofit2.http.GET;

public interface ProductService {
    @GET("/products")
    Call<ProductsResponse> getProducts();

}
