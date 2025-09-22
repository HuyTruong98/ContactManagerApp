package com.example.contactmanager.db

import android.content.ContentValues
import android.content.Context
import com.example.contactmanager.Contact
import com.example.contactmanager.util.DatabaseConstants

class ContactDao(context: Context) {
    private val dbHelper = DatabaseHelper(context)

    fun getAllContacts(): List<Contact> {
        val contacts = mutableListOf<Contact>()
        val db = dbHelper.readableDatabase
        val cursor = db.query(
            DatabaseConstants.TABLE_CONTACTS,
            null, null, null, null, null, null
        )

        while (cursor.moveToNext()) {
            val id = cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseConstants.COLUMN_ID))
            val name = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseConstants.COLUMN_NAME))
            val phone = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseConstants.COLUMN_PHONE))
            contacts.add(Contact(id, name, phone))
        }
        cursor.close()
        db.close()
        return contacts
    }

    fun insertContact(contact: Contact) {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(DatabaseConstants.COLUMN_NAME, contact.name)
            put(DatabaseConstants.COLUMN_PHONE, contact.phone)
        }
        db.insert(DatabaseConstants.TABLE_CONTACTS, null, values)
        db.close()
    }
}
