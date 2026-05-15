package com.example.santepriceindex.ui.calculator

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.santepriceindex.R
import com.example.santepriceindex.SharedViewModel
import com.example.santepriceindex.databinding.FragmentCalculatorBinding

class CalculatorFragment : Fragment() {

    private var _binding: FragmentCalculatorBinding? = null
    private val binding get() = _binding!!

    private val sharedViewModel: SharedViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCalculatorBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnSettings.setOnClickListener {
            findNavController().navigate(R.id.action_navigation_calculator_to_navigation_settings)
        }

        sharedViewModel.profitMargin.observe(viewLifecycleOwner) { margin ->
            binding.tvCurrentMargin.text = getString(R.string.current_margin, margin)
        }

        sharedViewModel.calculatedRRP.observe(viewLifecycleOwner) { rrp ->
            binding.tvResultRRP.text = getString(R.string.rrp_result, String.format("%.2f", rrp))
        }

        binding.btnCalculate.setOnClickListener {
            val mandiPrice = binding.etMandiPrice.text.toString().toDoubleOrNull() ?: 0.0
            val transportCost = binding.etTransportCost.text.toString().toDoubleOrNull() ?: 0.0
            sharedViewModel.calculateRRP(mandiPrice, transportCost)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
