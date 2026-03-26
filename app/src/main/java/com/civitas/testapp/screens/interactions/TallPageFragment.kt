package com.civitas.testapp.screens.interactions

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.civitas.testapp.databinding.FragmentTallPageBinding

class TallPageFragment : Fragment() {
    private var _binding: FragmentTallPageBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentTallPageBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val dp = resources.displayMetrics.density

        val loremP1 = "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris."
        val loremP2 = "Duis aute irure dolor in reprehenderit in voluptate velit esse cillum dolore eu fugiat nulla pariatur. Excepteur sint occaecat cupidatat non proident, sunt in culpa qui officia deserunt mollit anim."

        for (n in 1..10) {
            val sectionLayout = LinearLayout(requireContext()).apply {
                orientation = LinearLayout.VERTICAL
                contentDescription = "tall-section-$n"
                setPadding(0, 0, 0, (24 * dp).toInt())
            }
            val title = TextView(requireContext()).apply {
                text = "Section $n"
                textSize = 20f
                setTypeface(null, android.graphics.Typeface.BOLD)
                setPadding(0, 0, 0, (8 * dp).toInt())
            }
            val body1 = TextView(requireContext()).apply {
                text = loremP1
                textSize = 14f
                setPadding(0, 0, 0, (6 * dp).toInt())
            }
            val body2 = TextView(requireContext()).apply {
                text = loremP2
                textSize = 14f
            }
            sectionLayout.addView(title)
            sectionLayout.addView(body1)
            sectionLayout.addView(body2)
            binding.tallSectionsContainer.addView(sectionLayout)
        }

        binding.tallScrollView.viewTreeObserver.addOnScrollChangedListener {
            val scrollY = binding.tallScrollView.scrollY
            binding.tallScrollPosition.text = "${scrollY}px"
            binding.tallTopBtn.visibility = if (scrollY > 200) View.VISIBLE else View.GONE
        }

        binding.tallTopBtn.setOnClickListener {
            binding.tallScrollView.smoothScrollTo(0, 0)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
