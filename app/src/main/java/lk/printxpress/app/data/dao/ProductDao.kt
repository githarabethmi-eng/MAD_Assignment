package lk.printxpress.app.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import lk.printxpress.app.data.model.Product

@Dao
interface ProductDao {
    @Insert suspend fun insertAll(items: List<Product>)
    @Query("SELECT * FROM products") suspend fun all(): List<Product>
    @Query("SELECT * FROM products WHERE id = :id") suspend fun byId(id: Long): Product?
    @Query("SELECT COUNT(*) FROM products") suspend fun count(): Int
}
