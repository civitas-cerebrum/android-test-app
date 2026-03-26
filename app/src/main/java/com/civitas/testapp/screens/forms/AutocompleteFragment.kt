package com.civitas.testapp.screens.forms

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import com.civitas.testapp.databinding.FragmentAutocompleteBinding

class AutocompleteFragment : Fragment() {
    private var _binding: FragmentAutocompleteBinding? = null
    private val binding get() = _binding!!

    private val countries = listOf(
        "Afghanistan", "Australia", "Brazil", "Canada", "China", "Denmark", "Egypt",
        "Finland", "France", "Germany", "India", "Indonesia", "Italy", "Japan", "Kenya",
        "Mexico", "Netherlands", "New Zealand", "Nigeria", "Norway", "Pakistan", "Poland",
        "Portugal", "Russia", "South Africa", "South Korea", "Spain", "Sweden",
        "Turkey", "United Kingdom", "United States", "Vietnam"
    )

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentAutocompleteBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, countries)
        binding.autocompleteInput.setAdapter(adapter)
        binding.autocompleteInput.threshold = 1

        binding.autocompleteInput.onItemClickListener = AdapterView.OnItemClickListener { _, _, position, _ ->
            val selected = adapter.getItem(position) ?: ""
            binding.autocompleteSelected.text = "Selected: $selected"
        }

        binding.autocompleteClear.setOnClickListener {
            binding.autocompleteInput.setText("")
            binding.autocompleteSelected.text = "Selected: \u2014"
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
