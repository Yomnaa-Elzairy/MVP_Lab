package com.example.lab2.data.products.data_source.products.local;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.example.lab2.data.products.model.Product;

import java.util.List;

@Dao
public interface ProductDAO {
    @Query("SELECT * FROM product")
    LiveData<List<Product>> getAllProducts();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void addToFav(Product product);

    @Delete
    void deleteFromFav(Product product);
}
