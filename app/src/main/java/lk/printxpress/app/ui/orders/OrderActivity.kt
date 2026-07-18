package lk.printxpress.app.ui.orders

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import lk.printxpress.app.data.local.AppDatabase
import lk.printxpress.app.data.model.Order
import lk.printxpress.app.data.model.Product
import lk.printxpress.app.data.repository.Repository
import lk.printxpress.app.databinding.ActivityOrderBinding
import lk.printxpress.app.util.Pricing
import lk.printxpress.app.util.Session
import kotlinx.coroutines.launch
import java.util.Calendar

class OrderActivity : AppCompatActivity() {
    private lateinit var b: ActivityOrderBinding
    private lateinit var repo: Repository
    private var product: Product? = null
    private var chosenDate = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityOrderBinding.inflate(layoutInflater)
        setContentView(b.root)
        repo = Repository(AppDatabase.get(this))

        val productId = intent.getLongExtra("productId", -1)

        lifecycleScope.launch {
            val p = repo.product(productId) ?: return@launch
            product = p
            b.tvTitle.text = p.name
            b.spMaterial.adapter = spinner(p.materials.split(","))
            b.spSize.adapter = spinner(p.sizes.split(","))
            b.spPaper.adapter = spinner(p.paperTypes.split(","))
            updateTotal()
        }

        b.etQty.setOnFocusChangeListener { _, _ -> updateTotal() }
        b.rgFulfillment.setOnCheckedChangeListener { _, _ -> updateTotal() }

        b.btnDate.setOnClickListener { pickDate() }
        b.btnPlace.setOnClickListener { placeOrder() }
    }

    private fun spinner(items: List<String>) =
        ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, items)

    private fun qty() = b.etQty.text.toString().toIntOrNull() ?: 0

    private fun fulfillment() = if (b.rbDelivery.isChecked) "Delivery" else "Pickup"

    private fun updateTotal() {
        val p = product ?: return
        val total = Pricing.compute(p.basePrice, qty()) +
                if (fulfillment() == "Delivery") 500.0 else 0.0
        val bulk = if (qty() >= 100) "  (bulk discount!)" else ""
        b.tvTotal.text = "Total: Rs. ${total.toInt()}$bulk"
    }

    private fun pickDate() {
        val c = Calendar.getInstance()
        DatePickerDialog(this, { _, y, m, d ->
            chosenDate = "%04d-%02d-%02d".format(y, m + 1, d)
            b.tvDate.text = "Scheduled: $chosenDate"
        }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH))
            .apply { datePicker.minDate = System.currentTimeMillis() }
            .show()
    }

    private fun placeOrder() {
        val p = product ?: return
        b.tvError.text = ""
        // ---- VALIDATION ----
        if (qty() < 1) { b.tvError.text = "Quantity must be at least 1"; return }
        if (b.etInstructions.text.toString().isBlank()) {
            b.tvError.text = "Enter design text / instructions"; return
        }
        if (chosenDate.isBlank()) { b.tvError.text = "Pick a schedule date"; return }

        val total = Pricing.compute(p.basePrice, qty()) +
                if (fulfillment() == "Delivery") 500.0 else 0.0

        lifecycleScope.launch {
            repo.placeOrder(Order(
                userId = Session.userId, productName = p.name, quantity = qty(),
                material = b.spMaterial.selectedItem.toString(),
                size = b.spSize.selectedItem.toString(),
                paperType = b.spPaper.selectedItem.toString(),
                instructions = b.etInstructions.text.toString(),
                fulfillment = fulfillment(), scheduledDate = chosenDate,
                totalPrice = total))
            Toast.makeText(this@OrderActivity,
                "Order placed! Rs. ${total.toInt()}", Toast.LENGTH_LONG).show()
            finish()
        }
    }
}
