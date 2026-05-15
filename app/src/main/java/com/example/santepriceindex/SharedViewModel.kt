package com.example.santepriceindex

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.santepriceindex.data.Commodity
import com.example.santepriceindex.data.PriceRepository

class SharedViewModel : ViewModel() {
    private val repository = PriceRepository()
    
    val commodities: LiveData<List<Commodity>> = repository.getCommodities()

    // Default profit margin in percentage
    private val _profitMargin = MutableLiveData<Int>(10)
    val profitMargin: LiveData<Int> = _profitMargin

    private val _calculatedRRP = MutableLiveData<Double>(0.0)
    val calculatedRRP: LiveData<Double> = _calculatedRRP

    fun setProfitMargin(margin: Int) {
        _profitMargin.value = margin
    }

    // Pricing Algorithm: RRP = MandiPrice + TransportCost + (MandiPrice * profitMarginPercent / 100)
    fun calculateRRP(mandiPrice: Double, transportCost: Double) {
        val margin = _profitMargin.value ?: 10
        val rrp = mandiPrice + transportCost + (mandiPrice * margin / 100.0)
        _calculatedRRP.value = rrp
    }
}
