package lk.printxpress.app.ui.products

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import lk.printxpress.app.data.local.AppDatabase
import lk.printxpress.app.data.repository.Repository
import lk.printxpress.app.databinding.ActivityProductsBinding
import lk.printxpress.app.ui.account.AccountActivity
import lk.printxpress.app.ui.orders.OrderActivity
import lk.printxpress.app.ui.orders.OrdersActivity
import kotlinx.coroutines.launch

class ProductsActivity : AppCompatActivity() {
    private lateinit var b: ActivityProductsBinding
    private lateinit var repo: Repository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityProductsBinding.inflate(layoutInflater)
        setContentView(b.root)
        repo = Repository(AppDatabase.get(this))

        b.rvProducts.layoutManager = LinearLayoutManager(this)

        b.btnOrders.setOnClickListener {
            startActivity(Intent(this, OrdersActivity::class.java))
        }
        b.btnAccount.setOnClickListener {
            startActivity(Intent(this, AccountActivity::class.java))
        }

        lifecycleScope.launch {
            val products = repo.products()
            b.rvProducts.adapter = ProductAdapter(products) { p ->
                val i = Intent(this@ProductsActivity, OrderActivity::class.java)
                i.putExtra("productId", p.id)
                startActivity(i)
            }
        }
    }
}
