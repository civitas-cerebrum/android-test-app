package com.civitas.testapp.screens.alertsdialogs

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.civitas.testapp.databinding.FragmentToastBinding
import com.google.android.material.snackbar.Snackbar

class ToastFragment : Fragment() {
    private var _binding: FragmentToastBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentToastBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.toastTriggerSuccess.setOnClickListener {
            showSnackbar("Operation completed successfully")
        }
        binding.toastTriggerError.setOnClickListener {
            showSnackbar("Something went wrong")
        }
        binding.toastTriggerWarning.setOnClickListener {
            showSnackbar("Please check your input")
        }
        binding.toastTriggerInfo.setOnClickListener {
            showSnackbar("Here is some information")
        }
    }

    private fun showSnackbar(message: String) {
        Snackbar.make(binding.root, message, Snackbar.LENGTH_SHORT)
            .setAction("Dismiss") {}
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
