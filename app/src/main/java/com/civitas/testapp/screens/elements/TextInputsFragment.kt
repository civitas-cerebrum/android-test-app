package com.civitas.testapp.screens.elements

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.civitas.testapp.databinding.FragmentTextInputsBinding

class TextInputsFragment : Fragment() {
    private var _binding: FragmentTextInputsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentTextInputsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Set error state
        binding.inputError.error = "Invalid email address"

        val watcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) { updateValues() }
        }

        binding.inputText.addTextChangedListener(watcher)
        binding.inputPassword.addTextChangedListener(watcher)
        binding.inputEmail.addTextChangedListener(watcher)
        binding.inputNumber.addTextChangedListener(watcher)
        binding.inputTextarea.addTextChangedListener(watcher)

        updateValues()
    }

    private fun updateValues() {
        val values = buildString {
            append("text: ${binding.inputText.text}")
            append(" | password: ${binding.inputPassword.text}")
            append(" | email: ${binding.inputEmail.text}")
            append(" | number: ${binding.inputNumber.text}")
            append(" | textarea: ${binding.inputTextarea.text}")
        }
        binding.inputValues.text = values
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
