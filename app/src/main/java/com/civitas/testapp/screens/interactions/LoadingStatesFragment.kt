package com.civitas.testapp.screens.interactions

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.civitas.testapp.databinding.FragmentLoadingStatesBinding

class LoadingStatesFragment : Fragment() {
    private var _binding: FragmentLoadingStatesBinding? = null
    private val binding get() = _binding!!
    private val handler = Handler(Looper.getMainLooper())
    private var btnLoadingRunnable: Runnable? = null
    private var showSkeleton = true
    private var btnLoading = false

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentLoadingStatesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.loadingSkeletonToggle.setOnClickListener {
            showSkeleton = !showSkeleton
            binding.loadingSkeleton.visibility = if (showSkeleton) View.VISIBLE else View.GONE
            binding.loadingSkeletonToggle.text = if (showSkeleton) "Hide Skeleton" else "Show Skeleton"
        }

        binding.loadingBtn.setOnClickListener {
            if (btnLoading) return@setOnClickListener
            btnLoading = true
            binding.loadingBtn.isEnabled = false
            binding.loadingBtn.text = "Loading..."
            btnLoadingRunnable = Runnable {
                btnLoading = false
                binding.loadingBtn.isEnabled = true
                binding.loadingBtn.text = "Click Me"
            }
            handler.postDelayed(btnLoadingRunnable!!, 2000)
        }
    }

    override fun onDestroyView() {
        btnLoadingRunnable?.let { handler.removeCallbacks(it) }
        super.onDestroyView()
        _binding = null
    }
}
