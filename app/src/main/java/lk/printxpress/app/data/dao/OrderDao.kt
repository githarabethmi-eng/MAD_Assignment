package lk.printxpress.app.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import lk.printxpress.app.data.model.Order

@Dao
interface OrderDao {
    @Insert suspend fun insert(order: Order): Long
    @Update suspend fun update(order: Order)
    @Query("SELECT * FROM orders WHERE userId = :uid ORDER BY id DESC")
    suspend fun forUser(uid: Long): List<Order>
}
