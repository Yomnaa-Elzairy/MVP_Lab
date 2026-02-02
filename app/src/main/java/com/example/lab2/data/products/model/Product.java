package com.example.lab2.data.products.model;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import com.google.gson.annotations.SerializedName;
@Entity
public class Product {
    @SerializedName("id")
    @PrimaryKey
    private int id;
    @ColumnInfo(name = "title")
    @SerializedName("title")
    private String title;
    @SerializedName("category")
    @ColumnInfo(name = "category")
    private String category;
    @SerializedName("price")
    @ColumnInfo(name = "price")
    private double price;
    @SerializedName("thumbnail")
    @ColumnInfo(name = "image")
    private String image;

    public Product(double price, String category, String title, int id, String image) {
        this.price = price;
        this.category = category;
        this.title = title;
        this.id = id;
        this.image = image;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }
}
