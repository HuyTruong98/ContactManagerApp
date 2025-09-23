package com.example.contactmanager

import android.content.Context
import com.example.contactmanager.db.ContactDao

class ContactRepository(context: Context) {
    private val dao = ContactDao(context)

    fun getAllContacts(): List<Contact> = dao.getAllContacts()

    fun insertContact(contact: Contact) = dao.insertContact(contact)

    fun searchContacts(query: String): List<Contact> =
        if (query.isBlank()) getAllContacts() else dao.searchContacts(query)

    fun getContactById(id: Int): Contact? = dao.getContactById(id)

    fun updateContact(contact: Contact): Int = dao.updateContact(contact)

    fun deleteContact(id: Int)  = dao.deleteContact(id);
}
