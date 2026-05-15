package com.example.santepriceindex.ui.pricewatch

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.example.santepriceindex.SharedViewModel
import com.example.santepriceindex.databinding.FragmentPriceWatchBinding

class PriceWatchFragment : Fragment() {

    private var _binding: FragmentPriceWatchBinding? = null
    private val binding get() = _binding!!

    private val sharedViewModel: SharedViewModel by activityViewModels()
    private lateinit var adapter: CommodityAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPriceWatchBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        adapter = CommodityAdapter()
        binding.recyclerView.adapter = adapter

        sharedViewModel.commodities.observe(viewLifecycleOwner) { commodities ->
            adapter.submitList(commodities)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
