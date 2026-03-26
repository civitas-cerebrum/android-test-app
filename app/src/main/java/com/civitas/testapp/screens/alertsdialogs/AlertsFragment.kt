package com.civitas.testapp.screens.alertsdialogs

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.civitas.testapp.databinding.FragmentAlertsBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class AlertsFragment : Fragment() {
    private var _binding: FragmentAlertsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentAlertsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.alertInfo.setOnClickListener { showAlert("Info", "Here is some information.") }
        binding.alertSuccess.setOnClickListener { showAlert("Success", "Operation completed successfully!") }
        binding.alertWarning.setOnClickListener { showAlert("Warning", "Please check your input.") }
        binding.alertError.setOnClickListener { showAlert("Error", "Something went wrong.") }
    }

    private fun showAlert(title: String, message: String) {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle(title)
            .setMessage(message)
            .setPositiveButton("OK") { dialog, _ ->
                binding.alertStatus.text = "Status: $title dismissed"
                dialog.dismiss()
            }
            .show()
        binding.alertStatus.text = "Status: $title shown"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
