package com.civitas.testapp.screens.edgecases

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.civitas.testapp.databinding.FragmentStateViewerBinding

class StateViewerFragment : Fragment() {
    private var _binding: FragmentStateViewerBinding? = null
    private val binding get() = _binding!!
    private val handler = Handler(Looper.getMainLooper())
    private var loadTimer: Runnable? = null

    private val populatedItems = listOf(
        "First result", "Second result", "Third result", "Fourth result", "Fifth result"
    )

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentStateViewerBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setState("empty")

        binding.stateBtnEmpty.setOnClickListener { setState("empty") }
        binding.stateBtnLoading.setOnClickListener { simulateLoad() }
        binding.stateBtnError.setOnClickListener { setState("error") }
        binding.stateBtnPopulated.setOnClickListener { setState("populated") }
        binding.stateRetry.setOnClickListener { simulateLoad() }
    }

    private fun setState(state: String) {
        loadTimer?.let { handler.removeCallbacks(it) }

        binding.stateCurrent.text = state

        binding.stateEmptyView.visibility = if (state == "empty") View.VISIBLE else View.GONE
        binding.stateLoadingView.visibility = if (state == "loading") View.VISIBLE else View.GONE
        binding.stateErrorView.visibility = if (state == "error") View.VISIBLE else View.GONE
        binding.statePopulatedView.visibility = if (state == "populated") View.VISIBLE else View.GONE

        if (state == "populated") {
            populateItems()
        }
    }

    private fun simulateLoad() {
        setState("loading")
        loadTimer = Runnable { setState("populated") }
        handler.postDelayed(loadTimer!!, 1500)
    }

    private fun populateItems() {
        binding.statePopulatedView.removeAllViews()
        populatedItems.forEachIndexed { index, item ->
            val tv = TextView(requireContext()).apply {
                text = item
                contentDescription = "state-populated-item-${index + 1}"
                setPadding(16, 12, 16, 12)
                textSize = 14f
            }
            binding.statePopulatedView.addView(tv)
        }
    }

    override fun onDestroyView() {
        loadTimer?.let { handler.removeCallbacks(it) }
        super.onDestroyView()
        _binding = null
    }
}
