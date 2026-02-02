package com.example.lab2.data.products.data_source.products.remote;

import com.example.lab2.data.products.model.ProductsResponse;
import com.example.lab2.data.network.Network;

import java.io.IOException;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProductRemoteDataSource {
    private ProductService productService;

    public ProductRemoteDataSource() {
        this.productService = Network.getProductService();
    }

    public void getProducts(ProductsNetworkResponse productsNetworkResponse){
        productService.getProducts().enqueue(new Callback<ProductsResponse>() {
            @Override
            public void onResponse(Call<ProductsResponse> call, Response<ProductsResponse> response) {
                if(response.code() == 200) {
                    productsNetworkResponse.onSuccess(response.body().getProducts());
                }
                else{
                    productsNetworkResponse.onFailure("Cant fetch the data");
                }
            }

            @Override
            public void onFailure(Call<ProductsResponse> call, Throwable t) {
                if(t instanceof IOException){
                    productsNetworkResponse.noInternet("No Internet");
                }
                else{
                    productsNetworkResponse.onFailure("Cant Fetch data");
                }
            }
        });
    }
}
