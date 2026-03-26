package com.civitas.testapp.screens.alertsdialogs

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.civitas.testapp.databinding.FragmentTooltipBinding

class TooltipFragment : Fragment() {
    private var _binding: FragmentTooltipBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentTooltipBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Tooltips: toggle visibility on click (since Android doesn't have hover)
        binding.tooltipTrigger1.setOnClickListener {
            binding.tooltipContent1.visibility = if (binding.tooltipContent1.visibility == View.VISIBLE) View.GONE else View.VISIBLE
        }
        binding.tooltipTrigger2.setOnClickListener {
            binding.tooltipContent2.visibility = if (binding.tooltipContent2.visibility == View.VISIBLE) View.GONE else View.VISIBLE
        }
        binding.tooltipTrigger3.setOnClickListener {
            binding.tooltipContent3.visibility = if (binding.tooltipContent3.visibility == View.VISIBLE) View.GONE else View.VISIBLE
        }

        // Popovers: toggle with exclusive visibility
        binding.popoverTrigger1.setOnClickListener {
            val show = binding.popoverContent1.visibility != View.VISIBLE
            binding.popoverContent1.visibility = View.GONE
            binding.popoverContent2.visibility = View.GONE
            if (show) binding.popoverContent1.visibility = View.VISIBLE
        }
        binding.popoverTrigger2.setOnClickListener {
            val show = binding.popoverContent2.visibility != View.VISIBLE
            binding.popoverContent1.visibility = View.GONE
            binding.popoverContent2.visibility = View.GONE
            if (show) binding.popoverContent2.visibility = View.VISIBLE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
