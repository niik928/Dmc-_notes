package com.sunbeaminfo.app3

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PersonListAdapter(var context: Context, var personList:ArrayList<Person>) :RecyclerView.Adapter<PersonListAdapter.MyViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val view:View = LayoutInflater.from(context).inflate(android.R.layout.simple_list_item_1,null)
        return MyViewHolder(view)
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        val(name,age)=personList.get(position)
        holder.textView.text = "$name - $age"
    }

    override fun getItemCount(): Int = personList.size

    class MyViewHolder(itemView:View): RecyclerView.ViewHolder(itemView) {
        var textView:TextView = itemView.findViewById(android.R.id.text1)
    }

}