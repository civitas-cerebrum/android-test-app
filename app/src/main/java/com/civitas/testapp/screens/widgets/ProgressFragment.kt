package com.civitas.testapp.screens.widgets

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.civitas.testapp.databinding.FragmentProgressBinding

class ProgressFragment : Fragment() {
    private var _binding: FragmentProgressBinding? = null
    private val binding get() = _binding!!
    private val handler = Handler(Looper.getMainLooper())
    private var running = false
    private var animRunnable: Runnable? = null
    private var animatedValue = 0

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentProgressBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.progressStart.setOnClickListener {
            if (running) return@setOnClickListener
            startAnimation()
        }
        binding.progressReset.setOnClickListener {
            resetAnimation()
        }
    }

    private fun startAnimation() {
        running = true
        binding.progressStart.isEnabled = false
        animRunnable = object : Runnable {
            override fun run() {
                if (animatedValue >= 100) {
                    running = false
                    binding.progressStart.isEnabled = true
                    return
                }
                animatedValue++
                binding.progressAnimated.progress = animatedValue
                binding.progressAnimatedValue.text = "$animatedValue%"
                binding.progressCircularValue.text = "$animatedValue%"
                handler.postDelayed(this, 30)
            }
        }
        handler.post(animRunnable!!)
    }

    private fun resetAnimation() {
        animRunnable?.let { handler.removeCallbacks(it) }
        running = false
        animatedValue = 0
        binding.progressAnimated.progress = 0
        binding.progressAnimatedValue.text = "0%"
        binding.progressCircularValue.text = "0%"
        binding.progressStart.isEnabled = true
    }

    override fun onDestroyView() {
        animRunnable?.let { handler.removeCallbacks(it) }
        super.onDestroyView()
        _binding = null
    }
}
