package com.sunbeaminfo.app2.dbhelper;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.sunbeaminfo.app2.entity.Product;

import java.util.List;

@Dao
public interface ProductDao {
    @Insert
    public void insertProduct(Product product);

    @Query("SELECT * FROM product")
    public List<Product> getProducts();

    @Delete
    public void deleteProduct(Product product);

    @Update
    public void editProduct(Product product);
}
