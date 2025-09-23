package com.example.contactmanager

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var searchBar: EditText
    private lateinit var btnAddContact: ImageButton
    private lateinit var contactRepo: ContactRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Ánh xạ view
        recyclerView   = findViewById(R.id.recyclerView)
        searchBar      = findViewById(R.id.searchBar)
        btnAddContact  = findViewById(R.id.btnAddContact)

        // 2. Setup RecyclerView
        recyclerView.layoutManager = LinearLayoutManager(this)

        // 3. Khởi tạo repository
        contactRepo = ContactRepository(this)

        // 4. Load dữ liệu lần đầu
        loadContacts()

        // 5. Bắt sự kiện thêm mới
        btnAddContact.setOnClickListener {
            startActivity(Intent(this, AddContactActivity::class.java))
        }

        // 6. Bắt sự kiện gõ tìm kiếm
        searchBar.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                loadContacts(s?.toString().orEmpty())
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
    }

    override fun onResume() {
        super.onResume()
        // Khi quay lại, giữ query hiện tại
        loadContacts(searchBar.text.toString())
    }

    // Hàm tải danh sách, nếu có query thì search, không thì get all
    private fun loadContacts(query: String = "") {
        val list = if (query.isBlank()) {
            contactRepo.getAllContacts()
        } else {
            contactRepo.searchContacts(query)
        }
        recyclerView.adapter = ContactAdapter(list) { contact ->
            val intent = Intent(this, ContactDetailActivity::class.java)
                .putExtra("EXTRA_CONTACT_ID", contact.id)
            startActivity(intent)
        }
    }
}