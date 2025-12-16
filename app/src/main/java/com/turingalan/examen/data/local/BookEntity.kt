package com.turingalan.examen.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity("book")
data class BookEntity(
    @PrimaryKey
    val id:String,
    val title:String,
    val authorName:String,
    val firstPublishYear:Int,
)