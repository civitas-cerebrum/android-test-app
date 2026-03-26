package com.civitas.testapp.screens.elements

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.civitas.testapp.databinding.FragmentButtonsBinding

class ButtonsFragment : Fragment() {
    private var _binding: FragmentButtonsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentButtonsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val buttons = listOf(
            binding.btnPrimary, binding.btnSecondary, binding.btnDanger,
            binding.btnGhost, binding.btnOutline, binding.btnSmall,
            binding.btnMedium, binding.btnLarge
        )

        buttons.forEach { btn ->
            btn.setOnClickListener {
                binding.btnResult.text = "Last clicked: ${btn.text}"
            }
        }

        binding.btnDisabled.isEnabled = false
        binding.btnLoading.isEnabled = false
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
