package com.example.contactmanager

import android.content.Intent
import android.widget.ImageButton
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ContactAdapter
    private lateinit var contactRepo: ContactRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        contactRepo = ContactRepository(this)

        val contacts = contactRepo.getAllContacts().toMutableList()
        adapter = ContactAdapter(contacts)
        recyclerView.adapter = adapter

        val btnAddContact = findViewById<ImageButton>(R.id.btnAddContact)
        btnAddContact.setOnClickListener {
            val intent = Intent(this, AddContactActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        // reload dữ liệu sau khi thêm mới
        val contacts = contactRepo.getAllContacts()
        adapter = ContactAdapter(contacts)
        recyclerView.adapter = adapter
    }
}
