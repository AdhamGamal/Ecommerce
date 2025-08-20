package com.amg.ecommerce.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.amg.ecommerce.domain.entity.cart.UserCartEntity
import com.amg.ecommerce.domain.entity.product.FavoriteProductEntity

@Database(entities = [UserCartEntity::class, FavoriteProductEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun appDao(): AppDao
}
