package com.civitas.testapp.screens.edgecases

import android.os.Bundle
import android.util.Patterns
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.civitas.testapp.databinding.FragmentMultistepFormBinding

class MultistepFormFragment : Fragment() {
    private var _binding: FragmentMultistepFormBinding? = null
    private val binding get() = _binding!!

    private var currentStep = 1

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentMultistepFormBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        updateStepUI()

        binding.multistepNext.setOnClickListener {
            if (validate()) {
                currentStep++
                updateStepUI()
            }
        }

        binding.multistepBack.setOnClickListener {
            currentStep--
            clearErrors()
            updateStepUI()
        }

        binding.multistepSubmit.setOnClickListener {
            if (validate()) {
                showResult()
            }
        }
    }

    private fun validate(): Boolean {
        clearErrors()
        var valid = true

        when (currentStep) {
            1 -> {
                val firstName = binding.multistepFirstName.text?.toString() ?: ""
                val lastName = binding.multistepLastName.text?.toString() ?: ""
                if (firstName.isBlank()) {
                    binding.multistepFirstNameError.text = "First name is required"
                    binding.multistepFirstNameError.visibility = View.VISIBLE
                    valid = false
                }
                if (lastName.isBlank()) {
                    binding.multistepLastNameError.text = "Last name is required"
                    binding.multistepLastNameError.visibility = View.VISIBLE
                    valid = false
                }
            }
            2 -> {
                val email = binding.multistepEmail.text?.toString() ?: ""
                val phone = binding.multistepPhone.text?.toString() ?: ""
                if (email.isBlank()) {
                    binding.multistepEmailError.text = "Email is required"
                    binding.multistepEmailError.visibility = View.VISIBLE
                    valid = false
                } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    binding.multistepEmailError.text = "Enter a valid email address"
                    binding.multistepEmailError.visibility = View.VISIBLE
                    valid = false
                }
                if (phone.isNotBlank()) {
                    val digits = phone.filter { it.isDigit() }
                    if (digits.length != 10) {
                        binding.multistepPhoneError.text = "Phone number must be 10 digits"
                        binding.multistepPhoneError.visibility = View.VISIBLE
                        valid = false
                    }
                }
            }
            3 -> {
                val message = binding.multistepMessage.text?.toString() ?: ""
                if (message.isBlank()) {
                    binding.multistepMessageError.text = "Message is required"
                    binding.multistepMessageError.visibility = View.VISIBLE
                    valid = false
                }
            }
        }

        return valid
    }

    private fun clearErrors() {
        binding.multistepFirstNameError.visibility = View.GONE
        binding.multistepLastNameError.visibility = View.GONE
        binding.multistepEmailError.visibility = View.GONE
        binding.multistepPhoneError.visibility = View.GONE
        binding.multistepMessageError.visibility = View.GONE
    }

    private fun updateStepUI() {
        binding.multistepCurrentStep.text = "Step $currentStep of 3"

        // Step containers
        binding.multistepStep1Container.visibility = if (currentStep == 1) View.VISIBLE else View.GONE
        binding.multistepStep2Container.visibility = if (currentStep == 2) View.VISIBLE else View.GONE
        binding.multistepStep3Container.visibility = if (currentStep == 3) View.VISIBLE else View.GONE

        // Navigation buttons
        binding.multistepBack.visibility = if (currentStep > 1) View.VISIBLE else View.GONE
        binding.multistepNext.visibility = if (currentStep < 3) View.VISIBLE else View.GONE
        binding.multistepSubmit.visibility = if (currentStep == 3) View.VISIBLE else View.GONE

        // Step indicators
        updateStepIndicator(binding.multistepStep1, 1)
        updateStepIndicator(binding.multistepStep2, 2)
        updateStepIndicator(binding.multistepStep3, 3)
    }

    private fun updateStepIndicator(view: View, stepNumber: Int) {
        val tv = view as? android.widget.TextView ?: return
        when {
            currentStep > stepNumber -> tv.setTextColor(0xFF4CAF50.toInt())
            currentStep == stepNumber -> {
                tv.setTextColor(0xFF1976D2.toInt())
                tv.setTypeface(null, android.graphics.Typeface.BOLD)
            }
            else -> {
                tv.setTextColor(0xFF999999.toInt())
                tv.setTypeface(null, android.graphics.Typeface.NORMAL)
            }
        }
    }

    private fun showResult() {
        val firstName = binding.multistepFirstName.text?.toString() ?: ""
        val lastName = binding.multistepLastName.text?.toString() ?: ""
        val email = binding.multistepEmail.text?.toString() ?: ""
        val phone = binding.multistepPhone.text?.toString() ?: ""
        val message = binding.multistepMessage.text?.toString() ?: ""

        val resultText = buildString {
            appendLine("firstName: $firstName")
            appendLine("lastName: $lastName")
            appendLine("email: $email")
            if (phone.isNotBlank()) appendLine("phone: $phone")
            appendLine("message: $message")
        }

        binding.multistepResultText.text = resultText
        binding.multistepResult.visibility = View.VISIBLE
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
