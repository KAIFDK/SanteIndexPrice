package com.example.santepriceindex.ui.pricewatch

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.santepriceindex.data.Commodity
import com.example.santepriceindex.databinding.ItemCommodityBinding

class CommodityAdapter : RecyclerView.Adapter<CommodityAdapter.CommodityViewHolder>() {

    private var commodities = listOf<Commodity>()

    fun submitList(list: List<Commodity>) {
        commodities = list
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CommodityViewHolder {
        val binding = ItemCommodityBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CommodityViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CommodityViewHolder, position: Int) {
        holder.bind(commodities[position])
    }

    override fun getItemCount(): Int = commodities.size

    class CommodityViewHolder(private val binding: ItemCommodityBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(commodity: Commodity) {
            binding.tvCommodityName.text = commodity.name
            binding.tvMandiPrice.text = "₹${commodity.mandiPrice}"
            binding.tvTrend.text = "Trend: ${commodity.trend}"
        }
    }
}
