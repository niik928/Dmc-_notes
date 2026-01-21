package com.sunbeaminfo.app1.dbhelper;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import androidx.annotation.Nullable;

import com.sunbeaminfo.app1.entity.Product;
import com.sunbeaminfo.app1.entity.User;

import java.util.ArrayList;
import java.util.List;

public class AppDbHelper extends SQLiteOpenHelper {
    public AppDbHelper(@Nullable Context context) {
        super(context, "dmc_db", null, 2);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        Log.e("AppDbHelper","onCreate()");
        String sql_user = "CREATE TABLE user(id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, email TEXT, password TEXT)";
        db.execSQL(sql_user);
        String sql_product = "CREATE TABLE product(id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, price DOUBLE)";
        db.execSQL(sql_product);
    }

    public void insertUser(User user){
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name",user.getName());
        values.put("email",user.getEmail());
        values.put("password",user.getPassword());
        db.insert("user",null,values);
    }

    public User getUser(String email, String password){
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query("user",null,"email = ? AND password = ?",new String[]{email,password},null,null,null);
        if(cursor.moveToNext()){
            User user = new User();
            user.setId(cursor.getInt(0));
            user.setName(cursor.getString(1));
            user.setEmail(email);
            user.setPassword(password);
            return user;
        }
        return null;
    }

    public void insertProduct(Product product){
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name",product.getName());
        values.put("price",product.getPrice());
        db.insert("product",null,values);
    }

    public List<Product> getProducts(){
        List<Product> products = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query("product",null,null,null,null,null,null);
        while(cursor.moveToNext()){
            Product product = new Product();
            product.setId(cursor.getInt(0));
            product.setName(cursor.getString(1));
            product.setPrice(cursor.getDouble(2));
            products.add(product);
        }
        return products;
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Log.e("AppDbHelper","onUpgrade()");
        String sql_product = "CREATE TABLE product(id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, price DOUBLE)";
        db.execSQL(sql_product);
    }
}
