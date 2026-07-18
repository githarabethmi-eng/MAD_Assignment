package lk.printxpress.app.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "orders")
data class Order(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val userId: Long,
    val productName: String,
    val quantity: Int,
    val material: String,
    val size: String,
    val paperType: String,
    val instructions: String,
    val fulfillment: String,
    val scheduledDate: String,
    val status: String = "processing",
    val totalPrice: Double
)
