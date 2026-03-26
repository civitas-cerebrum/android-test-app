package com.civitas.testapp.screens.forms

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import com.civitas.testapp.databinding.FragmentDropdownBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class DropdownFragment : Fragment() {
    private var _binding: FragmentDropdownBinding? = null
    private val binding get() = _binding!!

    private val countries = listOf("Australia", "Brazil", "Canada", "Denmark", "Egypt",
        "France", "Germany", "Hungary", "India", "Japan")
    private val fruits = listOf("Apple", "Banana", "Cherry", "Date", "Elderberry")

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentDropdownBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val spinnerItems = listOf("-- Select a country --") + countries
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, spinnerItems)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.dropdownSingle.adapter = adapter
        binding.dropdownSingle.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, v: View?, position: Int, id: Long) {
                val selected = if (position == 0) "none" else spinnerItems[position]
                binding.dropdownSingleValue.text = "Selected: $selected"
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        binding.dropdownCustom.setOnClickListener {
            MaterialAlertDialogBuilder(requireContext())
                .setTitle("Select a fruit")
                .setItems(fruits.toTypedArray()) { _, which ->
                    val selected = fruits[which]
                    binding.dropdownCustom.text = selected
                    binding.dropdownCustomValue.text = "Selected: $selected"
                }
                .show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
