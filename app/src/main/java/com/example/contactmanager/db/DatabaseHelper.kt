package com.example.contactmanager.db

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.contactmanager.util.DatabaseConstants

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, DatabaseConstants.DATABASE_NAME, null, DatabaseConstants.DATABASE_VERSION) {

    override fun onCreate(db: SQLiteDatabase) {
        val createTable = """
            CREATE TABLE ${DatabaseConstants.TABLE_CONTACTS} (
                ${DatabaseConstants.COLUMN_ID} INTEGER PRIMARY KEY AUTOINCREMENT,
                ${DatabaseConstants.COLUMN_NAME} TEXT NOT NULL,
                ${DatabaseConstants.COLUMN_PHONE} TEXT NOT NULL,
                ${DatabaseConstants.COLUMN_NOTE} TEXT NOT NULL
            );
        """.trimIndent()
        db.execSQL(createTable)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS ${DatabaseConstants.TABLE_CONTACTS}")
        onCreate(db)
    }
}
