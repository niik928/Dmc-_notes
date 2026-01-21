package com.sunbeaminfo.app1.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.sunbeaminfo.app1.R;
import com.sunbeaminfo.app1.activity.EmployeeDetailsActivity;
import com.sunbeaminfo.app1.entity.Employee;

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
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
       View view = LayoutInflater.from(context).inflate(R.layout.list_employee,null);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        holder.textId.setText("Id - "+ employeeList.get(position).getEmpid());
        holder.textName.setText(employeeList.get(position).getName());
    }

    @Override
    public int getItemCount() {
        return employeeList.size();
    }

    class MyViewHolder extends RecyclerView.ViewHolder{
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
                employeeList.remove(getAdapterPosition());
                notifyDataSetChanged();
                Toast.makeText(context, "Employee deleted successfully", Toast.LENGTH_SHORT).show();
                return false;
            });
        }
    }
}
