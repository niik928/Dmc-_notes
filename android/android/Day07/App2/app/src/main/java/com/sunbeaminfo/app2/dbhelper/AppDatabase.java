package com.sunbeaminfo.app2.dbhelper;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.sunbeaminfo.app2.entity.Product;

@Database(entities = {Product.class},version = 1)
public abstract class AppDatabase extends RoomDatabase {
    private static AppDatabase appDatabase;

    public abstract ProductDao getProductDao();
    public static AppDatabase getAppDatabase(Context context) {
        appDatabase = Room
                .databaseBuilder(context,AppDatabase.class,"dmc_db")
                .allowMainThreadQueries()
                .build();
        return appDatabase;
    }
}
