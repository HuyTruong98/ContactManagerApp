package com.example.contactmanager

import android.content.Context
import com.example.contactmanager.db.ContactDao

class ContactRepository(context: Context) {
    private val dao = ContactDao(context)

    fun getAllContacts(): List<Contact> = dao.getAllContacts()

    fun insertContact(contact: Contact) = dao.insertContact(contact)
}
