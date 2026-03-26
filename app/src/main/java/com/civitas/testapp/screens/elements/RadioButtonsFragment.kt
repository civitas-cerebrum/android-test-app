package com.civitas.testapp.screens.elements

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.civitas.testapp.databinding.FragmentRadioButtonsBinding

class RadioButtonsFragment : Fragment() {
    private var _binding: FragmentRadioButtonsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentRadioButtonsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.radioGroup.setOnCheckedChangeListener { _, checkedId ->
            binding.radioResult.visibility = View.VISIBLE
            when (checkedId) {
                binding.radioYes.id -> binding.radioResult.text = "Thanks!"
                binding.radioImpressive.id -> binding.radioResult.text = "Isn't it!"
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
