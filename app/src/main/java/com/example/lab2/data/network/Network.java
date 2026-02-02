package com.example.lab2.data.network;

import com.example.lab2.data.products.data_source.products.remote.ProductService;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class Network {
    private static ProductService productService;
    private static Retrofit retrofit ;

   public Network(){
   }

    public static ProductService getProductService() {
       if(productService == null) {
           productService = getRetrofit().create(ProductService.class);
       }
       return productService;
    }
    private static Retrofit getRetrofit() {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl("https://dummyjson.com/")
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit;
    }
}
