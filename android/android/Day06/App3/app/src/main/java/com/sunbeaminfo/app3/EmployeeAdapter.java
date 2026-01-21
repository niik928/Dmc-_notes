package com.sunbeaminfo.app3;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupMenu;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class EmployeeAdapter extends RecyclerView.Adapter<EmployeeAdapter.MyViewHolder> {
   Context context;
   List<Employee> employeeList;

    public EmployeeAdapter(Context context, List<Employee> employeeList) {
        this.context = context;
        this.employeeList = employeeList;
    }

    @NonNull
    @Override
    public EmployeeAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
       View view = LayoutInflater.from(context).inflate(R.layout.list_employee,null);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EmployeeAdapter.MyViewHolder holder, int position) {
        holder.textId.setText("Id - "+employeeList.get(position).getId());
        holder.textName.setText(employeeList.get(position).getName());
    }

    @Override
    public int getItemCount() {
        return employeeList.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        TextView textId,textName;
        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            textId = itemView.findViewById(R.id.textId);
            textName = itemView.findViewById(R.id.textName);
            itemView.setOnClickListener(v -> {
                Intent intent = new Intent(context, EmployeeDetailsActivity.class);
                intent.putExtra("employee",employeeList.get(getAdapterPosition()));
                context.startActivity(intent);
            });
            itemView.setOnLongClickListener(v -> {
                PopupMenu popupMenu = new PopupMenu(context,v);
                popupMenu.getMenu().add("edit");
                popupMenu.getMenu().add("delete");
                popupMenu.show();

                popupMenu.setOnMenuItemClickListener(item -> {
                    if(item.getTitle().equals("edit")){
                        Intent intent = new Intent(context, EmployeeAddActivity.class);
                        intent.putExtra("editStatus" ,true);
                        intent.putExtra("employee",employeeList.get(getAdapterPosition()));
                        context.startActivity(intent);
                    }
                    if(item.getTitle().equals("delete")){
                        EmployeeDbHelper dbHelper = new EmployeeDbHelper(context);
                        dbHelper.deleteEmployee(employeeList.get(getAdapterPosition()).getId());
                        employeeList.remove(getAdapterPosition());
                        notifyDataSetChanged();
                    }
                    return false;
                });


                return  false;
            });
        }
    }
}
