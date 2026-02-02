package com.example.lab2.data.db;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.lab2.data.products.data_source.products.local.ProductDAO;
import com.example.lab2.data.products.model.Product;

@Database(entities = {Product.class}, version = 1)
public abstract class AppDataBase extends RoomDatabase {
    public abstract ProductDAO productDao();
    private static AppDataBase instance;

    public static AppDataBase getInstance(Context context){
        if(instance == null){
            synchronized (AppDataBase.class) {
                instance = Room.databaseBuilder(context.getApplicationContext(), AppDataBase.class, "productDB").build();
            }
        }
        return instance;
    }


}
