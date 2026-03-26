package com.civitas.testapp.screens.widgets

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.civitas.testapp.databinding.FragmentAccordionBinding
import com.google.android.material.button.MaterialButton

class AccordionFragment : Fragment() {
    private var _binding: FragmentAccordionBinding? = null
    private val binding get() = _binding!!
    private val bodyViews = mutableListOf<TextView>()

    private val items = listOf(
        "What is this accordion used for?" to "This accordion is a UI test automation target. It demonstrates expand/collapse behavior.",
        "How do I interact with it in tests?" to "Click accordion-header-{n} to toggle an item. Check accordion-body-{n} visibility.",
        "Can multiple items be open at once?" to "Yes - this accordion allows multiple items open simultaneously.",
        "What happens when I expand all?" to "All accordion bodies become visible at once.",
        "Is there animation?" to "No animation - the show/hide is immediate."
    )

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentAccordionBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        items.forEachIndexed { index, (question, answer) ->
            val header = MaterialButton(requireContext(), null, com.google.android.material.R.attr.materialButtonOutlinedStyle).apply {
                text = question
                contentDescription = "accordion-header-${index + 1}"
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                )
            }
            val body = TextView(requireContext()).apply {
                text = answer
                contentDescription = "accordion-body-${index + 1}"
                setPadding(16, 8, 16, 16)
                visibility = if (index == 3) View.VISIBLE else View.GONE
            }
            bodyViews.add(body)

            header.setOnClickListener {
                body.visibility = if (body.visibility == View.VISIBLE) View.GONE else View.VISIBLE
            }

            binding.accordionContainer.addView(header)
            binding.accordionContainer.addView(body)
        }

        binding.accordionExpandAll.setOnClickListener {
            bodyViews.forEach { it.visibility = View.VISIBLE }
        }
        binding.accordionCollapseAll.setOnClickListener {
            bodyViews.forEach { it.visibility = View.GONE }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
