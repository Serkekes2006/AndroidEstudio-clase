package com.example.semana6_lafija.model.db

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.semana6_lafija.model.beans.Post

class OpenHelper(context: Context): SQLiteOpenHelper(
    context,"postDB2.db",null,1
) {
    override fun onCreate(p0: SQLiteDatabase?) {
        val query="CREATE TABLE post(id INTEGER PRIMARY KEY," +
                "userId INTEGER,title TEXT,body TEXT)"
        p0!!.execSQL(query)
    }

    override fun onUpgrade(p0: SQLiteDatabase?,p1: Int,p2: Int) {
        val query="DROP TABLE IF EXISTS post"
        p0!!.execSQL(query)
        onCreate(p0)
    }

    fun newPost(pos: Post): Boolean {
        val datos= ContentValues()
        datos.put("id",pos.id)
        datos.put("userId",pos.userId)
        datos.put("title",pos.title)
        datos.put("body",pos.body)
        val db=writableDatabase
        val result = db.insert("post",null,datos)
        db.close()
        return result != -1L
    }
    @Suppress("UNREACHABLE_CODE")
    fun getAllPost(): MutableList<Post>{
        val db=this.readableDatabase
        val query="SELECT * FROM post"
        val listaP=mutableListOf<Post>()
        val result = db.rawQuery(query,null)
        try {
            val total = result.count
            if (total > 0 && result.moveToFirst()) {
                repeat(total) {
                    val post=Post(
                        result.getInt(0),
                        result.getInt(1),
                        result.getString(2),
                        result.getString(3)
                    )
                    listaP.add(post)
                    result.moveToNext()
                }
            }
        } finally {
            result.close()
        }
        db.close()
        return listaP

    }

}