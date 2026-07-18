package lk.printxpress.app.ui.orders

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import lk.printxpress.app.data.model.Order
import lk.printxpress.app.databinding.ItemOrderBinding

class OrderAdapter(
    private val items: List<Order>,
    private val onCancel: (Order) -> Unit
) : RecyclerView.Adapter<OrderAdapter.VH>() {

    inner class VH(val b: ItemOrderBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemOrderBinding.inflate(
            LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }

    override fun getItemCount() = items.size

    override fun onBindViewHolder(h: VH, position: Int) {
        val o = items[position]
        h.b.tvName.text = o.productName
        h.b.tvInfo.text = "Order #${o.id} · Qty ${o.quantity} · ${o.fulfillment}"
        h.b.tvStatus.text = "Status: ${o.status}"
        h.b.tvPrice.text = "Rs. ${o.totalPrice.toInt()} · ${o.scheduledDate}"
        if (o.status == "processing") {
            h.b.btnCancel.visibility = View.VISIBLE
            h.b.btnCancel.setOnClickListener { onCancel(o) }
        } else {
            h.b.btnCancel.visibility = View.GONE
        }
    }
}
