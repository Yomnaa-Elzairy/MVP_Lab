package com.example.lab2.presentation.fav.view;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab2.R;
import com.example.lab2.presentation.fav.presenter.FavPresenterImp;
import com.example.lab2.data.products.model.Product;

import java.util.List;

public class FavoriteActivity extends AppCompatActivity implements OnFavoriteClickListener {
    RecyclerView favRecycer;
    FavoriteAdapter favoriteAdapter;
    FavPresenterImp favPresenter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_fav_product);
        favRecycer = findViewById(R.id.rvFavProducts);
        favoriteAdapter = new FavoriteAdapter(this);
        favRecycer.setAdapter(favoriteAdapter);
        favPresenter = new FavPresenterImp(getApplicationContext());
        favPresenter.getFavProducts().observe(this, new Observer<List<Product>>() {
            @Override
            public void onChanged(List<Product> products) {
                favoriteAdapter.setList(products);
            }
        });




    }

    @Override
    public void onClick(Product product) {
       favPresenter.deleteFromFav(product);
    }
}