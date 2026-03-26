package com.civitas.testapp.screens.interactions

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.civitas.testapp.databinding.FragmentSortableBinding
import com.google.android.material.card.MaterialCardView

class SortableFragment : Fragment() {
    private var _binding: FragmentSortableBinding? = null
    private val binding get() = _binding!!

    data class SortItem(val id: Int, val title: String, var list: Int)

    private val items = mutableListOf(
        SortItem(1, "Item A", 1),
        SortItem(2, "Item B", 1),
        SortItem(3, "Item C", 1),
        SortItem(4, "Item D", 2),
        SortItem(5, "Item E", 2)
    )

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentSortableBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        renderLists()
    }

    private fun renderLists() {
        val dp = resources.displayMetrics.density
        binding.sortableList1.removeAllViews()
        binding.sortableList2.removeAllViews()

        val list1 = items.filter { it.list == 1 }
        val list2 = items.filter { it.list == 2 }

        binding.sortableCount1.text = "${list1.size} items"
        binding.sortableCount2.text = "${list2.size} items"

        list1.forEach { item ->
            binding.sortableList1.addView(createItemView(item, dp))
        }
        list2.forEach { item ->
            binding.sortableList2.addView(createItemView(item, dp))
        }
    }

    private fun createItemView(item: SortItem, dp: Float): MaterialCardView {
        val card = MaterialCardView(requireContext()).apply {
            contentDescription = "sortable-item-${item.id}"
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply { bottomMargin = (4 * dp).toInt() }
            setCardElevation(2 * dp)
            radius = 4 * dp
            setContentPadding((12 * dp).toInt(), (10 * dp).toInt(), (12 * dp).toInt(), (10 * dp).toInt())
        }
        val tv = TextView(requireContext()).apply {
            text = item.title
            textSize = 14f
        }
        card.addView(tv)

        // Tap to move item to the other list
        card.setOnClickListener {
            item.list = if (item.list == 1) 2 else 1
            renderLists()
        }
        return card
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
