package lk.printxpress.app.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import lk.printxpress.app.data.model.User

@Dao
interface UserDao {
    @Insert suspend fun insert(user: User): Long
    @Query("SELECT * FROM users WHERE email = :id OR phone = :id LIMIT 1")
    suspend fun findByIdentifier(id: String): User?
    @Query("SELECT * FROM users WHERE email = :email LIMIT 1")
    suspend fun findByEmail(email: String): User?
}
