package lk.printxpress.app.ui.orders

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import lk.printxpress.app.data.local.AppDatabase
import lk.printxpress.app.data.repository.Repository
import lk.printxpress.app.databinding.ActivityOrdersBinding
import lk.printxpress.app.util.Session
import kotlinx.coroutines.launch

class OrdersActivity : AppCompatActivity() {
    private lateinit var b: ActivityOrdersBinding
    private lateinit var repo: Repository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityOrdersBinding.inflate(layoutInflater)
        setContentView(b.root)
        repo = Repository(AppDatabase.get(this))
        b.rvOrders.layoutManager = LinearLayoutManager(this)
        load()
    }

    override fun onResume() { super.onResume(); load() }

    private fun load() {
        lifecycleScope.launch {
            val orders = repo.orders(Session.userId)
            b.tvEmpty.visibility = if (orders.isEmpty()) View.VISIBLE else View.GONE
            b.rvOrders.adapter = OrderAdapter(orders) { o ->
                lifecycleScope.launch {
                    repo.cancel(o)
                        .onSuccess {
                            Toast.makeText(this@OrdersActivity,
                                "Order cancelled", Toast.LENGTH_SHORT).show()
                            load()
                        }
                        .onFailure {
                            Toast.makeText(this@OrdersActivity,
                                it.message, Toast.LENGTH_LONG).show()
                        }
                }
            }
        }
    }
}
