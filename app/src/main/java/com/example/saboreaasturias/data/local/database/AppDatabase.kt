package com.example.saboreaasturias.data.local.database

import androidx.room3.Database
import androidx.room3.RoomDatabase
import com.example.saboreaasturias.data.local.dao.FavoriteRecipeDao
import com.example.saboreaasturias.data.local.entity.FavoriteRecipeEntity

@Database(
    entities = [FavoriteRecipeEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase: RoomDatabase() {
    abstract fun favoriteRecipeDao(): FavoriteRecipeDao

}