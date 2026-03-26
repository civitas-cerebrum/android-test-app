package com.civitas.testapp.screens.alertsdialogs

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.civitas.testapp.databinding.FragmentModalBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class ModalFragment : Fragment() {
    private var _binding: FragmentModalBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentModalBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.modalOpen.setOnClickListener {
            binding.modalStatus.text = "open"
            MaterialAlertDialogBuilder(requireContext())
                .setTitle("Confirm Action")
                .setMessage("Are you sure you want to proceed? This action cannot be undone.")
                .setPositiveButton("Confirm") { dialog, _ ->
                    binding.modalStatus.text = "confirmed"
                    dialog.dismiss()
                }
                .setNegativeButton("Cancel") { dialog, _ ->
                    binding.modalStatus.text = "cancelled"
                    dialog.dismiss()
                }
                .setOnCancelListener {
                    binding.modalStatus.text = "cancelled"
                }
                .show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
