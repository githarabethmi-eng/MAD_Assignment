package lk.printxpress.app.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class Product(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val category: String,
    val description: String,
    val basePrice: Double,
    val unit: String,
    val emoji: String,
    val materials: String,
    val sizes: String,
    val paperTypes: String
)
