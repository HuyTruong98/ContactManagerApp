package com.example.contactmanager

import android.Manifest
import android.app.Dialog
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.net.Uri
import android.os.Bundle
import android.os.Message
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat


class ContactDetailActivity : AppCompatActivity() {

    private var contactId: Int = -1
    private lateinit var repo: ContactRepository
    private lateinit var detailName: TextView
    private lateinit var detailPhone: TextView
    private lateinit var detailNote: TextView
    private lateinit var btnBack: ImageButton
    private lateinit var btnEdit: TextView
    private  lateinit var btnDelete: TextView
    private  lateinit var btnCall: ImageButton
    private  lateinit var btnMessage: ImageButton


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_contact_detail)
        checkAndRequestPermissions()


        // Ánh xạ
        repo = ContactRepository(this)
        detailName  = findViewById(R.id.detailName)
        detailPhone = findViewById(R.id.detailPhone)
        detailNote  = findViewById(R.id.detailNote)
        btnBack     = findViewById(R.id.btnBack)
        btnEdit     = findViewById(R.id.btnEdit)
        btnDelete   = findViewById(R.id.btnDelete)
        btnCall = findViewById(R.id.btnCall)
        btnMessage= findViewById(R.id.btnMessage)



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
        // Delete
        btnDelete.setOnClickListener {
            if (contactId != -1) {
                val dialog = Dialog(this)
                dialog.setContentView(R.layout.dialog_delete_contact)

                // ánh xạ view trong android_delete_contact.xml
                val tvMessage = dialog.findViewById<TextView>(R.id.tvMessage)
                val btnDeleteDialog = dialog.findViewById<Button>(R.id.btnDelete)
                val btnCancelDialog = dialog.findViewById<Button>(R.id.btnCancel)

                tvMessage.text = "Bạn muốn xóa liên hệ này?"

                btnDeleteDialog.setOnClickListener {
                    val deleted = repo.deleteContact(contactId)
                    if (deleted > 0) {
                        Toast.makeText(this, "Đã xóa liên hệ!", Toast.LENGTH_SHORT).show()
                        dialog.dismiss()
                        finish()
                    } else {
                        Toast.makeText(this, "Xóa thất bại!", Toast.LENGTH_SHORT).show()
                    }
                }

                btnCancelDialog.setOnClickListener {
                    dialog.dismiss()
                }

                // Cho dialog bo góc, nền trong suốt, hiển thị giữa màn hình
                dialog.window?.setLayout(
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                )
                dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
                dialog.window?.setGravity(Gravity.CENTER)

                dialog.show()
            }
        }

        btnCall.setOnClickListener {
            val phone = detailPhone.text.toString();
            intentCall(phone);
        }
        btnMessage.setOnClickListener{
            val phone = detailPhone.text.toString();
            intentSendMessage(phone);
        }


    }

    override fun onResume() {
        super.onResume()
        loadContact()
    }
    private fun intentCall(phoneNumber: String?) {
        val intent = Intent(Intent.ACTION_CALL)
        intent.data = Uri.parse("tel:" + phoneNumber)

        if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.CALL_PHONE
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            startActivity(intent)
        } else {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.CALL_PHONE),
                1
            )
        }
    }

    private fun intentSendMessage(phoneNumber: String?) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse("sms:" + phoneNumber))
        startActivity(intent)
    }

    private fun checkAndRequestPermissions() {
        val permissions: Array<String> = arrayOf<String>(
            Manifest.permission.CALL_PHONE,
            Manifest.permission.SEND_SMS
        )
        val listPermissionsNeeded = ArrayList<String?>()
        for (permission in permissions) {
            if (ContextCompat.checkSelfPermission(
                    this,
                    permission!!
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                listPermissionsNeeded.add(permission)
            }
        }
        if (!listPermissionsNeeded.isEmpty()) {
            ActivityCompat.requestPermissions(
                this,
                listPermissionsNeeded.toTypedArray<String?>(),
                1
            )
        }
    }

    private fun loadContact() {
        val contact = repo.getContactById(contactId) ?: return
        // Đổ dữ liệu vào UI
        detailName.text  = contact.name
        detailPhone.text = contact.phone
        detailNote.text  = contact?.note.orEmpty()
    }
}