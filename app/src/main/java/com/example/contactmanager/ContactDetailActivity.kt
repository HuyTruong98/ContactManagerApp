package com.example.contactmanager

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ContactDetailActivity : AppCompatActivity() {

    private var contactId: Int = -1
    private lateinit var repo: ContactRepository
    private lateinit var detailName: TextView
    private lateinit var detailPhone: TextView
    private lateinit var detailNote: TextView
    private lateinit var btnBack: ImageButton
    private lateinit var btnEdit: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_contact_detail)

        // Ánh xạ
        repo = ContactRepository(this)
        detailName  = findViewById(R.id.detailName)
        detailPhone = findViewById(R.id.detailPhone)
        detailNote  = findViewById(R.id.detailNote)
        btnBack     = findViewById(R.id.btnBack)
        btnEdit     = findViewById(R.id.btnEdit)

        // Lấy ID contact
        contactId = intent.getIntExtra(AddContactActivity.EXTRA_CONTACT_ID, -1)

        // Back
        btnBack.setOnClickListener { finish() }

        // Edit
        btnEdit.setOnClickListener {
            startActivity(
                Intent(this, AddContactActivity::class.java)
                    .putExtra(AddContactActivity.EXTRA_CONTACT_ID, contactId)
            )
        }
    }

    override fun onResume() {
        super.onResume()
        loadContact()
    }

    private fun loadContact() {
        val contact = repo.getContactById(contactId) ?: return
        // Đổ dữ liệu vào UI
        detailName.text  = contact.name
        detailPhone.text = contact.phone
        detailNote.text  = contact?.note.orEmpty()
    }
}