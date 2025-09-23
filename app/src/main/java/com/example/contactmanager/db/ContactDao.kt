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
            put(DatabaseConstants.COLUMN_NOTE, contact.note)
        }
        db.insert(DatabaseConstants.TABLE_CONTACTS, null, values)
        db.close()
    }

    fun searchContacts(query: String): List<Contact> {
        val contacts = mutableListOf<Contact>()
        val db = dbHelper.readableDatabase
        // Chuẩn bị wildcard cho LIKE
        val likeArg = "%${query.trim()}%"
        // Query với điều kiện name hoặc phone chứa query
        val cursor = db.query(
            DatabaseConstants.TABLE_CONTACTS,
            null,
            "${DatabaseConstants.COLUMN_NAME} LIKE ? OR ${DatabaseConstants.COLUMN_PHONE} LIKE ?",
            arrayOf(likeArg, likeArg),
            null, null, null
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

    fun getContactById(id: Int): Contact? {
        val db = dbHelper.readableDatabase
        val cursor = db.query(
            DatabaseConstants.TABLE_CONTACTS,
            null,
            "${DatabaseConstants.COLUMN_ID} = ?",
            arrayOf(id.toString()),
            null, null, null
        )
        var contact: Contact? = null
        if (cursor.moveToFirst()) {
            val name  = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseConstants.COLUMN_NAME))
            val phone = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseConstants.COLUMN_PHONE))
            val note  = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseConstants.COLUMN_NOTE))
            contact = Contact(id, name, phone, note)
        }
        cursor.close()
        db.close()
        return contact
    }
    fun deleteContact(id: Int): Int {
        val db = dbHelper.writableDatabase
        val rows = db.delete(
            DatabaseConstants.TABLE_CONTACTS,
            "${DatabaseConstants.COLUMN_ID} = ?",
            arrayOf(id.toString())
        )
        db.close()
        return rows
    }

    fun updateContact(contact: Contact): Int {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(DatabaseConstants.COLUMN_NAME, contact.name)
            put(DatabaseConstants.COLUMN_PHONE, contact.phone)
            put(DatabaseConstants.COLUMN_NOTE, contact.note)
        }
        val rows = db.update(
            DatabaseConstants.TABLE_CONTACTS,
            values,
            "${DatabaseConstants.COLUMN_ID} = ?",
            arrayOf(contact.id.toString())
        )
        db.close()
        return rows
    }


}
