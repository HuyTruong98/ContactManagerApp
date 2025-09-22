package com.example.contactmanager

import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AddContactActivity : AppCompatActivity() {

    private lateinit var repo: ContactRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_contact)

        repo = ContactRepository(this)

        val editLastName = findViewById<EditText>(R.id.editLastName)
        val editFirstName = findViewById<EditText>(R.id.editFirstName)
        val editPhone = findViewById<EditText>(R.id.editPhone)

        val txtCancel = findViewById<TextView>(R.id.txtCancel)
        val txtDone = findViewById<TextView>(R.id.txtDone)

        // Cancel → quay lại
        txtCancel.setOnClickListener {
            finish()
        }

        // Done → lưu vào DB
        txtDone.setOnClickListener {
            val fullName = (editLastName.text.toString().trim() + " " +
                    editFirstName.text.toString().trim()).trim()
            val phone = editPhone.text.toString().trim()

            if (fullName.isEmpty() || phone.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val contact = Contact(name = fullName, phone = phone)
            repo.insertContact(contact)

            Toast.makeText(this, "Đã lưu liên hệ", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
