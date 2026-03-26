package com.civitas.testapp.screens.forms

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.civitas.testapp.databinding.FragmentSubmissionFormBinding

class SubmissionFormFragment : Fragment() {
    private var _binding: FragmentSubmissionFormBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentSubmissionFormBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.formSubmit.setOnClickListener {
            val name = binding.formName.text.toString()
            val email = binding.formEmail.text.toString()
            val message = binding.formMessage.text.toString()
            var valid = true

            binding.formNameError.visibility = View.GONE
            binding.formEmailError.visibility = View.GONE

            if (name.isBlank()) {
                binding.formNameError.text = "Name is required"
                binding.formNameError.visibility = View.VISIBLE
                valid = false
            }
            if (email.isBlank()) {
                binding.formEmailError.text = "Email is required"
                binding.formEmailError.visibility = View.VISIBLE
                valid = false
            } else if (!email.contains("@")) {
                binding.formEmailError.text = "Enter a valid email"
                binding.formEmailError.visibility = View.VISIBLE
                valid = false
            }

            if (valid) {
                binding.formResult.text = "Submitted!\nName: $name\nEmail: $email\nMessage: $message"
                binding.formResult.visibility = View.VISIBLE
            }
        }

        binding.formReset.setOnClickListener {
            binding.formName.setText("")
            binding.formEmail.setText("")
            binding.formMessage.setText("")
            binding.formResult.visibility = View.GONE
            binding.formNameError.visibility = View.GONE
            binding.formEmailError.visibility = View.GONE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
