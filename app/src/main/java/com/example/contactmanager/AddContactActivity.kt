package com.example.contactmanager

import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AddContactActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_CONTACT_ID = "EXTRA_CONTACT_ID"
    }

    private lateinit var repo: ContactRepository
    private lateinit var editLastName: EditText
    private lateinit var editFirstName: EditText
    private lateinit var editPhone: EditText
    private lateinit var txtDone: TextView
    private lateinit var editNote: EditText
    private var contactId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_contact)

        // 1. Ánh xạ view
        editLastName  = findViewById(R.id.editLastName)
        editFirstName = findViewById(R.id.editFirstName)
        editPhone     = findViewById(R.id.editPhone)
        editNote      = findViewById(R.id.editNote)
        txtDone       = findViewById(R.id.txtDone)
        findViewById<TextView>(R.id.txtCancel)
            .setOnClickListener { finish() }

        // 2. Khởi tạo repo
        repo = ContactRepository(this)

        // 3. Kiểm tra Intent extra để phân biệt Insert / Update
        contactId = intent.getIntExtra(EXTRA_CONTACT_ID, -1)
        if (contactId >= 0) {
            // Edit mode: load contact và đổ vào form
            val contact = repo.getContactById(contactId)
            contact?.let {
                // Giả sử name = "Họ Tên"
                val parts = it.name.split(" ", limit = 2)
                if (parts.size == 2) {
                    editLastName.setText(parts[0])
                    editFirstName.setText(parts[1])
                } else {
                    editLastName.setText(it.name)
                }
                editPhone.setText(it.phone)
                editNote.setText(it.note)
            }
            txtDone.text = "Cập nhật"
        }

        // 4. Bắt sự kiện “Xong” / “Cập nhật”
        txtDone.setOnClickListener {
            val last  = editLastName.text.toString().trim()
            val first = editFirstName.text.toString().trim()
            val phone = editPhone.text.toString().trim()
            val note  = editNote.text.toString().trim()

            if (last.isEmpty() || first.isEmpty() || phone.isEmpty()) {
                Toast.makeText(this,
                    "Vui lòng nhập đầy đủ Họ/Tên/SĐT",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val fullName = "$last $first"
            if (contactId >= 0) {
                // Update
                val updated = repo.updateContact(Contact(contactId, fullName, phone, note))
                if (updated > 0) Toast.makeText(this, "Cập nhật thành công", Toast.LENGTH_SHORT).show()
            } else {
                // Insert
                repo.insertContact(Contact(name = fullName, phone = phone, note = note))
                Toast.makeText(this, "Thêm mới thành công", Toast.LENGTH_SHORT).show()
            }
            finish()
        }
    }
}