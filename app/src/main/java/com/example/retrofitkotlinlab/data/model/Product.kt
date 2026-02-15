package com.example.retrofitkotlinlab.data.model

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize

@Entity(tableName = "product")
@Parcelize
data class Product (
    @PrimaryKey(autoGenerate = true)
    val ids:Int,
    val title: String,
    val description: String,
    val thumbnail: String
) : Parcelable