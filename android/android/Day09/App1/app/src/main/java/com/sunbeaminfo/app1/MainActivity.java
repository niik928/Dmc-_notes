package com.sunbeaminfo.app1;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MainActivity extends AppCompatActivity {
    public static final String BASE_URL = "http://172.18.4.169:8080";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        //Get all the users from the database..

        // 1. to create an API interface that will give me all the methods to perform CRUD operations
        // 2.Create the object of retrofit and use it to create the Object of the API
        // 3. Call the method getAllUsers() from the API
        // 4. Give a call to the callback method to get the response

        //getAllUsers(); // for getting all useres from the database
        //addUser(); // for inserting the user in database
        //editUser(); // to update the user in database
        deleteUser(); // to delete the user from the database
    }

    public void deleteUser(){
      RetrofitClient.getInstance().getApi().deleteUser(1).enqueue(new Callback<JsonObject>() {
          @Override
          public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {
              Toast.makeText(MainActivity.this, "User deleted", Toast.LENGTH_SHORT).show();
          }

          @Override
          public void onFailure(Call<JsonObject> call, Throwable throwable) {
              Toast.makeText(MainActivity.this, "Something went Wrong", Toast.LENGTH_SHORT).show();
          }
      });
    }

    public void editUser(){
        User user = new User(6,"Mukesh","anil@gmail.com","mukesh","123456");
        new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(API.class)
                .updateUser(user,user.getId())
                .enqueue(new Callback<JsonObject>() {
                    @Override
                    public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {
                        Toast.makeText(MainActivity.this, "User Updated", Toast.LENGTH_SHORT).show();
                    }

                    @Override
                    public void onFailure(Call<JsonObject> call, Throwable throwable) {
                        Toast.makeText(MainActivity.this, "Something went Wrong", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    public void addUser(){
        User user = new User(0,"Anil","anil@gmail.com","anil","123456");
        new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(API.class)
                .insertUser(user)
                .enqueue(new Callback<JsonObject>() {
                    @Override
                    public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {
                        Toast.makeText(MainActivity.this, "successfully added", Toast.LENGTH_SHORT).show();
                    }

                    @Override
                    public void onFailure(Call<JsonObject> call, Throwable throwable) {
                        Toast.makeText(MainActivity.this, "Something went Wrong", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    public void getAllUsers(){
        new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(API.class)
                .getAllUsers()
                .enqueue(new Callback<JsonObject>() {
                    @Override
                    public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {
                        Toast.makeText(MainActivity.this, "Success", Toast.LENGTH_SHORT).show();
                        JsonObject object = response.body();
                        if(object.get("status").getAsString().equals("success")){
                            JsonArray array = object.get("data").getAsJsonArray();
                            for(JsonElement element:array){
                                int id = element.getAsJsonObject().get("id").getAsInt();
                                String name = element.getAsJsonObject().get("name").getAsString();
                                String mobile = element.getAsJsonObject().get("mobile").getAsString();
                                Log.e("response",id+"-"+name+"-"+mobile);
                            }
                        }

                    }

                    @Override
                    public void onFailure(Call<JsonObject> call, Throwable throwable) {
                        Toast.makeText(MainActivity.this, "Something went Wrong", Toast.LENGTH_SHORT).show();
                    }
                });
    }
}