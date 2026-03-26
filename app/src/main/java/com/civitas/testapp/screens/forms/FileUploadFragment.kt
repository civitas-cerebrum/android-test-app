package com.civitas.testapp.screens.forms

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.civitas.testapp.databinding.FragmentFileUploadBinding

class FileUploadFragment : Fragment() {
    private var _binding: FragmentFileUploadBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentFileUploadBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.fileInputSingle.setOnClickListener {
            // Simulate file pick
            binding.fileSingleName.text = "sample-file.pdf"
        }

        binding.fileInputMultiple.setOnClickListener {
            binding.fileMultipleList.text = "document.pdf\nimage.png\ndata.csv"
        }

        binding.fileInputTyped.setOnClickListener {
            // Simulate typed file pick
        }

        binding.fileDropClear.setOnClickListener {
            binding.fileDropList.text = "No files dropped"
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
