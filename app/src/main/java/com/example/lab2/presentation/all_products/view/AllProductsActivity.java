package com.example.lab2.presentation.all_products.view;

import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab2.R;
import com.example.lab2.presentation.all_products.presenter.AllProductsPresenterImp;
import com.example.lab2.data.products.model.Product;
import com.example.lab2.data.products.data_source.products.remote.ProductService;

import java.util.List;

public class AllProductsActivity extends AppCompatActivity implements ProductOnClickListener, AllProductsView {
    RecyclerView allProductsRecycle;
    ProductAdapter adapter;
    ProductService productService;
    TextView tvError;
    ProgressBar progressBar;
    AllProductsPresenterImp presenterImp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_all_products);
        allProductsRecycle = findViewById(R.id.rv_products);
        progressBar = findViewById(R.id.progress_circular);
        tvError = findViewById(R.id.tv_error);
        presenterImp = new AllProductsPresenterImp(getApplication(),this);
        adapter = new ProductAdapter(this);
        allProductsRecycle.setAdapter(adapter);
        presenterImp.getAllProducts();



    }

    @Override
    public void showLoading() {
        progressBar.setVisibility(View.VISIBLE);
    }

    @Override
    public void hideLoading() {
        progressBar.setVisibility(View.GONE);
    }

    @Override
    public void showProducts(List<Product> products) {
            adapter.setProductList(products);
    }

    @Override
    public void showError(String errorMessage) {
        tvError.setVisibility(View.VISIBLE);
    }

    @Override
    public void onFavClick(Product product) {
        presenterImp.addToFav(product);
//        productLocalDataSource.addToFavs(product);
    }
}