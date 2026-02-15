package com.example.retrofitkotlinlab.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.retrofitkotlinlab.data.model.Product

@Database(entities = [Product::class], version = 1 )
abstract class DataBase : RoomDatabase() {
    abstract fun getProdDao(): ProductDAO
    companion object{
        @Volatile
        private var INSTANCE: DataBase? = null
        fun getInstance (ctx: Context): DataBase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    ctx.applicationContext, DataBase::class.java, "product_db")
                    .build()
                INSTANCE = instance
                instance }
       }
   }

}
