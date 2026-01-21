package com.sunbeaminfo.app3

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import org.w3c.dom.Text

class MainActivity : AppCompatActivity() {
    lateinit var editName:EditText
    lateinit var editAge:EditText
    lateinit var recyclerView: RecyclerView
    var personList = arrayListOf<Person>()
    lateinit var personListAdapter:PersonListAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        editName = findViewById(R.id.editName)
        editAge = findViewById(R.id.editAge)
        recyclerView = findViewById(R.id.recyclerView)
        personList.add(Person("Anil",30))
        personList.add(Person("Mukesh",40))
        personList.add(Person("Ramesh",50))
        personList.add(Person("Suresh",60))
        personListAdapter = PersonListAdapter(this,personList)
        recyclerView.adapter = personListAdapter
        recyclerView.layoutManager = GridLayoutManager(this,1)

    }

    fun save(view:View){
        //textName.setText(editName.getText().toString())
        editName.setText("");
        editAge.setText("");
         //TODO - complete the implementation of the add person in the recycler view
    }
}