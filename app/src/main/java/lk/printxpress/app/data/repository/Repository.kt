package lk.printxpress.app.data.repository

import lk.printxpress.app.data.local.AppDatabase
import lk.printxpress.app.data.model.Order
import lk.printxpress.app.data.model.Product
import lk.printxpress.app.data.model.User
import lk.printxpress.app.util.Security

class Repository(private val db: AppDatabase) {

    suspend fun register(name: String, email: String, phone: String, pw: String): Result<User> {
        if (db.userDao().findByEmail(email.lowercase()) != null)
            return Result.failure(Exception("This email is already registered"))
        val u = User(fullName = name.trim(), email = email.lowercase().trim(),
            phone = phone.replace(" ", ""), passwordHash = Security.hash(pw))
        return Result.success(u.copy(id = db.userDao().insert(u)))
    }

    suspend fun login(identifier: String, pw: String): Result<User> {
        val u = db.userDao().findByIdentifier(identifier.lowercase().trim())
            ?: return Result.failure(Exception("Invalid credentials"))
        return if (Security.verify(pw, u.passwordHash)) Result.success(u)
               else Result.failure(Exception("Invalid credentials"))
    }

    suspend fun products() = db.productDao().all()
    suspend fun product(id: Long) = db.productDao().byId(id)
    suspend fun orders(uid: Long) = db.orderDao().forUser(uid)
    suspend fun placeOrder(order: Order) = db.orderDao().insert(order)

    suspend fun cancel(order: Order): Result<Unit> {
        if (order.status != "processing")
            return Result.failure(Exception("Printing started - cannot cancel"))
        db.orderDao().update(order.copy(status = "cancelled"))
        return Result.success(Unit)
    }

    suspend fun seedIfEmpty() {
        if (db.productDao().count() > 0) return
        db.productDao().insertAll(listOf(
            Product(name = "Standard Business Cards", category = "Business Cards",
                description = "350gsm cards, matte or gloss finish", basePrice = 2500.0,
                unit = "per 100", emoji = "🎴",
                materials = "350gsm,Recycled", sizes = "90x50mm,85x55mm",
                paperTypes = "Matte,Gloss,Silk"),
            Product(name = "A5 Promotional Flyers", category = "Flyers",
                description = "Full colour double-sided flyers", basePrice = 1800.0,
                unit = "per 100", emoji = "📄",
                materials = "130gsm,170gsm", sizes = "A5,A6",
                paperTypes = "Gloss,Matte"),
            Product(name = "A2 Event Posters", category = "Posters",
                description = "Bright posters for events & promos", basePrice = 650.0,
                unit = "per unit", emoji = "🖼️",
                materials = "170gsm,200gsm", sizes = "A2,A1",
                paperTypes = "Gloss,Satin"),
            Product(name = "PVC Vinyl Banner", category = "Banners",
                description = "Weatherproof outdoor banner", basePrice = 450.0,
                unit = "per sq.ft", emoji = "🚩",
                materials = "440gsm PVC,510gsm PVC", sizes = "Custom",
                paperTypes = "Matte PVC"),
            Product(name = "Custom Printed Mug", category = "Merchandise",
                description = "11oz ceramic mug, full colour", basePrice = 850.0,
                unit = "per unit", emoji = "☕",
                materials = "Ceramic,Colour-Change", sizes = "11oz,15oz",
                paperTypes = "Sublimation"),
            Product(name = "Custom T-Shirt", category = "Merchandise",
                description = "Cotton t-shirt, DTG print", basePrice = 1450.0,
                unit = "per unit", emoji = "👕",
                materials = "Cotton,Blend", sizes = "S,M,L,XL",
                paperTypes = "DTG,Vinyl")
        ))
    }
}
