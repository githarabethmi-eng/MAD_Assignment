package lk.printxpress.app.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import lk.printxpress.app.data.dao.OrderDao
import lk.printxpress.app.data.dao.ProductDao
import lk.printxpress.app.data.dao.UserDao
import lk.printxpress.app.data.model.Order
import lk.printxpress.app.data.model.Product
import lk.printxpress.app.data.model.User

@Database(entities = [User::class, Product::class, Order::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun productDao(): ProductDao
    abstract fun orderDao(): OrderDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null
        fun get(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java, "printxpress.db"
                ).build().also { INSTANCE = it }
            }
    }
}
