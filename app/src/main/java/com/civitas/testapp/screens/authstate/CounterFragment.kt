package com.civitas.testapp.screens.authstate

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.civitas.testapp.databinding.FragmentCounterBinding

class CounterFragment : Fragment() {
    private var _binding: FragmentCounterBinding? = null
    private val binding get() = _binding!!

    private var count = 0
    private var step = 1
    private val history = mutableListOf<String>()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentCounterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        updateDisplay()

        binding.counterIncrement.setOnClickListener {
            count += step
            addHistory("+$step → $count")
            updateDisplay()
        }

        binding.counterDecrement.setOnClickListener {
            count -= step
            addHistory("-$step → $count")
            updateDisplay()
        }

        binding.counterReset.setOnClickListener {
            count = 0
            addHistory("Reset → 0")
            updateDisplay()
        }

        binding.counterStepInput.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                step = s?.toString()?.toIntOrNull() ?: 1
                if (step < 1) step = 1
            }
        })
    }

    private fun addHistory(entry: String) {
        history.add(0, entry)
    }

    private fun updateDisplay() {
        binding.counterValue.text = count.toString()

        val container = binding.counterHistory
        container.removeAllViews()

        if (history.isEmpty()) {
            val emptyText = TextView(requireContext()).apply {
                text = "No operations yet"
                setTextColor(0xFF999999.toInt())
            }
            container.addView(emptyText)
        } else {
            history.forEachIndexed { index, entry ->
                val tv = TextView(requireContext()).apply {
                    text = entry
                    contentDescription = "counter-history-item-${index + 1}"
                    setPadding(8, 6, 8, 6)
                    textSize = 14f
                }
                container.addView(tv)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
