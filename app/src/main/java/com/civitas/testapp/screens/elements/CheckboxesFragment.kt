package com.civitas.testapp.screens.elements

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CompoundButton
import androidx.fragment.app.Fragment
import com.civitas.testapp.databinding.FragmentCheckboxesBinding

class CheckboxesFragment : Fragment() {
    private var _binding: FragmentCheckboxesBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentCheckboxesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val listener = CompoundButton.OnCheckedChangeListener { _, _ -> updateSummary() }
        binding.checkboxUnchecked.setOnCheckedChangeListener(listener)
        binding.checkboxChecked.setOnCheckedChangeListener(listener)
        binding.checkboxIndeterminate.setOnCheckedChangeListener(listener)
        binding.toggleOff.setOnCheckedChangeListener(listener)
        binding.toggleOn.setOnCheckedChangeListener(listener)

        updateSummary()
    }

    private fun updateSummary() {
        val active = mutableListOf<String>()
        if (binding.checkboxUnchecked.isChecked) active.add("Unchecked")
        if (binding.checkboxChecked.isChecked) active.add("Checked")
        if (binding.checkboxIndeterminate.isChecked) active.add("Indeterminate")
        if (binding.toggleOff.isChecked) active.add("Toggle off")
        if (binding.toggleOn.isChecked) active.add("Toggle on")
        binding.checkboxStateSummary.text = if (active.isEmpty()) "None checked" else active.joinToString(", ")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
