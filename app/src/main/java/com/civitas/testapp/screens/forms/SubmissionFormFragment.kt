package com.civitas.testapp.screens.forms

import android.app.DatePickerDialog
import android.os.Bundle
import android.util.Patterns
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import com.civitas.testapp.databinding.FragmentSubmissionFormBinding
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class SubmissionFormFragment : Fragment() {
    private var _binding: FragmentSubmissionFormBinding? = null
    private val binding get() = _binding!!
    private val genderOptions = arrayOf("Select Gender", "Male", "Female", "Other")
    private var selectedGender = ""

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentSubmissionFormBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Gender spinner
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, genderOptions)
        binding.formGender.adapter = adapter

        // Date picker
        binding.formDob.setOnClickListener {
            val cal = Calendar.getInstance()
            DatePickerDialog(requireContext(), { _, year, month, day ->
                val sdf = SimpleDateFormat("MMM d, yyyy", Locale.getDefault())
                cal.set(year, month, day)
                binding.formDob.setText(sdf.format(cal.time))
            }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show()
        }

        binding.formSubmit.setOnClickListener { submit() }
        binding.formReset.setOnClickListener { reset() }
        binding.formResultClose.setOnClickListener {
            binding.formResultOverlay.visibility = View.GONE
        }
    }

    private fun submit() {
        clearErrors()
        val name = binding.formName.text.toString()
        val email = binding.formEmail.text.toString()
        val mobile = binding.formMobile.text.toString()
        val genderIdx = binding.formGender.selectedItemPosition
        selectedGender = if (genderIdx > 0) genderOptions[genderIdx] else ""
        var valid = true

        if (name.isBlank()) {
            binding.formNameError.text = "Name is required"
            binding.formNameError.visibility = View.VISIBLE
            valid = false
        }
        if (email.isBlank()) {
            binding.formEmailError.text = "Email is required"
            binding.formEmailError.visibility = View.VISIBLE
            valid = false
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.formEmailError.text = "Enter a valid email address"
            binding.formEmailError.visibility = View.VISIBLE
            valid = false
        }
        if (mobile.isNotBlank()) {
            val digits = mobile.filter { it.isDigit() }
            if (digits.length != 10) {
                binding.formMobileError.text = "Phone number must be 10 digits"
                binding.formMobileError.visibility = View.VISIBLE
                valid = false
            }
        }
        if (valid) {
            val result = buildString {
                appendLine("Name: $name")
                appendLine("Email: $email")
                if (selectedGender.isNotEmpty()) appendLine("Gender: $selectedGender")
                if (mobile.isNotBlank()) appendLine("Mobile: $mobile")
                val dob = binding.formDob.text.toString()
                if (dob.isNotBlank()) appendLine("DOB: $dob")
                val hobbies = binding.formHobbies.text.toString()
                if (hobbies.isNotBlank()) appendLine("Hobbies: $hobbies")
                val address = binding.formAddress.text.toString()
                if (address.isNotBlank()) appendLine("Address: $address")
                val city = binding.formCity.text.toString()
                if (city.isNotBlank()) appendLine("City: $city")
            }
            binding.formResult.text = result
            binding.formResultOverlay.visibility = View.VISIBLE
        }
    }

    private fun reset() {
        binding.formName.setText("")
        binding.formEmail.setText("")
        binding.formMobile.setText("")
        binding.formDob.setText("")
        binding.formHobbies.setText("")
        binding.formAddress.setText("")
        binding.formCity.setText("")
        binding.formGender.setSelection(0)
        binding.formResultOverlay.visibility = View.GONE
        clearErrors()
    }

    private fun clearErrors() {
        binding.formNameError.visibility = View.GONE
        binding.formEmailError.visibility = View.GONE
        binding.formMobileError.visibility = View.GONE
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
