package com.example.santepriceindex.ui.priceboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.example.santepriceindex.SharedViewModel
import com.example.santepriceindex.databinding.FragmentPriceBoardBinding

class PriceBoardFragment : Fragment() {

    private var _binding: FragmentPriceBoardBinding? = null
    private val binding get() = _binding!!

    private val sharedViewModel: SharedViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPriceBoardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        sharedViewModel.calculatedRRP.observe(viewLifecycleOwner) { rrp ->
            binding.tvPriceBoardRRP.text = "₹${String.format("%.1f", rrp)}"
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
