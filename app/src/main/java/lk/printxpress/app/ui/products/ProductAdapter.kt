package lk.printxpress.app.ui.products

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import lk.printxpress.app.data.model.Product
import lk.printxpress.app.databinding.ItemProductBinding

class ProductAdapter(
    private val items: List<Product>,
    private val onClick: (Product) -> Unit
) : RecyclerView.Adapter<ProductAdapter.VH>() {

    inner class VH(val b: ItemProductBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemProductBinding.inflate(
            LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }

    override fun getItemCount() = items.size

    override fun onBindViewHolder(h: VH, position: Int) {
        val p = items[position]
        h.b.tvEmoji.text = p.emoji
        h.b.tvName.text = p.name
        h.b.tvDesc.text = p.description
        h.b.tvPrice.text = "Rs. ${p.basePrice.toInt()} ${p.unit}"
        h.b.root.setOnClickListener { onClick(p) }
    }
}
