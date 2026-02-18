package com.example.listviewstesting

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView

class UserArrayAdapter(context: Context, users: List<User>) :
    ArrayAdapter<User>(context, 0, users) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val user = getItem(position)
        val view = convertView ?: LayoutInflater.from(context).inflate(R.layout.user_item, parent, false)

        val tvName = view.findViewById<TextView>(R.id.textViewName)
        val tvAge = view.findViewById<TextView>(R.id.textViewAge)

        tvName.text = user?.name
        tvAge.text = "Age: ${user?.age}"

        return view
    }
}
