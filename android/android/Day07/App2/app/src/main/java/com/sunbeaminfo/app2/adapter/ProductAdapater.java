package com.sunbeaminfo.app2.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.sunbeaminfo.app2.dbhelper.AppDatabase;
import com.sunbeaminfo.app2.dbhelper.ProductDao;
import com.sunbeaminfo.app2.entity.Product;

import java.util.List;

public class ProductAdapater extends RecyclerView.Adapter<ProductAdapater.MyViewHolder>{
    Context context;
    List<Product> productList;
    public interface ProductListner{
        public void deleteProduct(Product product);
    }

    ProductListner listner;
    public ProductAdapater(Context context, List<Product> productList) {
        this.context = context;
        this.productList = productList;
    }

    public ProductAdapater(Context context, List<Product> productList,ProductListner listner) {
        this.context = context;
        this.productList = productList;
        this.listner = listner;
    }

    public void setProductList(List<Product> productList) {
        this.productList = productList;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
       View view = LayoutInflater.from(context).inflate(android.R.layout.simple_list_item_1,null);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        holder.textView.setText(productList.get(position).toString());
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }

    class MyViewHolder extends RecyclerView.ViewHolder{
        TextView textView;
        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            textView = itemView.findViewById(android.R.id.text1);
            itemView.setOnClickListener(v -> {
                Toast.makeText(context, productList.get(getAdapterPosition()).toString(), Toast.LENGTH_SHORT).show();
            });

            itemView.setOnLongClickListener(v -> {
                PopupMenu popupMenu = new PopupMenu(context,v);
                popupMenu.getMenu().add("edit");
                popupMenu.getMenu().add("delete");
                popupMenu.show();

                popupMenu.setOnMenuItemClickListener(item -> {
                    if(item.getTitle().equals("edit")){
                        // TO-DO
                    }
                    if(item.getTitle().equals("delete")){
                        //ProductDao productDao = AppDatabase.getAppDatabase(context).getProductDao();
                        //productDao.deleteProduct(productList.get(getAdapterPosition()));
                        //productList.remove(productList.get(getAdapterPosition()));
                        //notifyDataSetChanged();
                        listner.deleteProduct(productList.get(getAdapterPosition()));
                    }
                    return false;
                });
                return false;
            });
        }
    }
}
