package com.civitas.testapp.screens.elements

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.SeekBar
import androidx.fragment.app.Fragment
import com.civitas.testapp.databinding.FragmentSlidersBinding

class SlidersFragment : Fragment() {
    private var _binding: FragmentSlidersBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentSlidersBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // UiAutomator2 doesn't always pick up `android:enabled="false"` on
        // SeekBar from XML — set it explicitly so the accessibility node's
        // `enabled` attribute reflects the disabled state.
        binding.sliderDisabled.isEnabled = false

        binding.sliderBasic.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                binding.sliderBasicValue.text = "$progress"
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        binding.sliderSteps.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                binding.sliderStepsValue.text = "${progress * 10}"
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        val rangeListener = object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                var min = binding.sliderRangeMin.progress
                var max = binding.sliderRangeMax.progress
                if (min > max) {
                    if (seekBar == binding.sliderRangeMin) {
                        binding.sliderRangeMin.progress = max
                        min = max
                    } else {
                        binding.sliderRangeMax.progress = min
                        max = min
                    }
                }
                binding.sliderRangeValue.text = "$min \u2013 $max"
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        }
        binding.sliderRangeMin.setOnSeekBarChangeListener(rangeListener)
        binding.sliderRangeMax.setOnSeekBarChangeListener(rangeListener)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
