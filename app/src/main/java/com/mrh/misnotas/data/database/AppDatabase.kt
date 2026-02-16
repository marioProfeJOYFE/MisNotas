package com.mrh.misnotas.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.mrh.misnotas.data.dao.NotasDao
import com.mrh.misnotas.data.entity.NotasEntity

@Database(entities = [NotasEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase(){

    //Room implementa la interfaz automaticamente
    abstract fun notasDao(): NotasDao

    //Patrón Singleton para tener una única instancia de BD en toda la aplicación
    companion object{
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this){
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "notas_app_bd"
                ).build()
                INSTANCE = instance
                instance
            }
        }

    }
}