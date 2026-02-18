package com.example.listviewstesting

import android.os.Bundle
import android.util.Log
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private val tag: String = "user_demo"
//    private lateinit var listView: ListView
    private lateinit var userListView: ListView

//    var colors = arrayOf("red", "green", "blue", "red", "green", "blue", "red", "green", "blue", "red", "green", "blue")
    var users = mutableListOf<User>(User("goober", 12),
        User("doober", 21),
        User("coober", 22),
        User("boober", 43),
        User("aoober", 56)
    )
//    private var adapter: ArrayAdapter<String>? = null
    private var userAdapter: UserArrayAdapter? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//        listView = findViewById(R.id.listView)
        userListView = findViewById(R.id.listView)
//        adapter = ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, colors)
        userAdapter = UserArrayAdapter(this, users)
        userListView.adapter = userAdapter
//        listView.adapter = adapter

        userListView.setOnItemClickListener { parent, view, position, id ->
            val clickedItem = users[position]
            Log.d(tag, "Clicked: $clickedItem at position $position")
            Toast.makeText(this, "Clicked: $clickedItem", Toast.LENGTH_SHORT).show()
            users.remove(clickedItem)
            userAdapter?.notifyDataSetChanged()
        }
    }
}
