package com.civitas.testapp.screens.elements

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.SeekBar
import androidx.fragment.app.Fragment
import com.civitas.testapp.databinding.FragmentDragProgressBinding

class DragProgressFragment : Fragment() {
    private var _binding: FragmentDragProgressBinding? = null
    private val binding get() = _binding!!
    private val handler = Handler(Looper.getMainLooper())
    private var animating = false
    private var animRunnable: Runnable? = null

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentDragProgressBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.dragProgressTrack.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                binding.dragProgressValue.text = "$progress"
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        binding.dragProgressReset.setOnClickListener {
            binding.dragProgressTrack.progress = 0
        }
        binding.dragProgressSetHalf.setOnClickListener {
            binding.dragProgressTrack.progress = 50
        }
        binding.dragProgressSetFull.setOnClickListener {
            binding.dragProgressTrack.progress = 100
        }

        binding.dragProgressAnimateBtn.setOnClickListener {
            if (animating) return@setOnClickListener
            startAnimation()
        }
    }

    private fun startAnimation() {
        animating = true
        binding.dragProgressAnimateBtn.isEnabled = false
        binding.dragProgressAnimateBtn.text = "Animating..."
        binding.dragProgressAnimatedTrack.progress = 0
        binding.dragProgressAnimatedValue.text = "0"

        animRunnable = object : Runnable {
            var pct = 0
            override fun run() {
                pct++
                binding.dragProgressAnimatedTrack.progress = pct
                binding.dragProgressAnimatedValue.text = "$pct"
                if (pct < 100) {
                    handler.postDelayed(this, 40)
                } else {
                    handler.postDelayed({
                        binding.dragProgressAnimatedTrack.progress = 0
                        binding.dragProgressAnimatedValue.text = "0"
                        animating = false
                        binding.dragProgressAnimateBtn.isEnabled = true
                        binding.dragProgressAnimateBtn.text = "Animate"
                    }, 1000)
                }
            }
        }
        handler.post(animRunnable!!)
    }

    override fun onDestroyView() {
        animRunnable?.let { handler.removeCallbacks(it) }
        super.onDestroyView()
        _binding = null
    }
}
