package com.civitas.testapp.screens.interactions

import android.annotation.SuppressLint
import android.content.ClipData
import android.content.ClipDescription
import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.view.DragEvent
import android.view.LayoutInflater
import android.view.MotionEvent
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
        // Set drop targets on the full outer box containers
        setupDropTarget(binding.sortableBox1, 1)
        setupDropTarget(binding.sortableBox2, 2)
        renderLists()
    }

    private fun setupDropTarget(box: LinearLayout, targetList: Int) {
        val normalColor = Color.parseColor("#BDBDBD")
        val highlightColor = Color.parseColor("#E0E0E0")

        box.setOnDragListener { v, event ->
            when (event.action) {
                DragEvent.ACTION_DRAG_STARTED -> event.clipDescription?.hasMimeType(ClipDescription.MIMETYPE_TEXT_PLAIN) == true
                DragEvent.ACTION_DRAG_ENTERED -> {
                    v.setBackgroundColor(highlightColor)
                    true
                }
                DragEvent.ACTION_DRAG_EXITED -> {
                    v.setBackgroundColor(normalColor)
                    true
                }
                DragEvent.ACTION_DROP -> {
                    val itemId = event.clipData.getItemAt(0).text.toString().toInt()
                    val item = items.find { it.id == itemId }
                    if (item != null) {
                        item.list = targetList
                        renderLists()
                    }
                    v.setBackgroundColor(normalColor)
                    true
                }
                DragEvent.ACTION_DRAG_ENDED -> {
                    v.setBackgroundColor(normalColor)
                    if (!event.result) {
                        val draggedView = event.localState as? View
                        draggedView?.visibility = View.VISIBLE
                    }
                    true
                }
                else -> true
            }
        }
    }

    private fun forwardChildDragEvents(parent: ViewGroup) {
        for (i in 0 until parent.childCount) {
            val child = parent.getChildAt(i)
            if (child is ViewGroup && child.id != View.NO_ID) {
                // Skip the item list containers themselves, just forward their children
                forwardChildDragEvents(child)
            }
            child.setOnDragListener { _, event ->
                parent.onDragEvent(event)
            }
        }
    }

    private fun renderLists() {
        val dp = resources.displayMetrics.density
        binding.sortableList1.removeAllViews()
        binding.sortableList2.removeAllViews()

        val list1 = items.filter { it.list == 1 }
        val list2 = items.filter { it.list == 2 }

        binding.sortableCount1.text = "${list1.size} items"
        binding.sortableCount2.text = "${list2.size} items"

        list1.forEach { item -> binding.sortableList1.addView(createItemView(item, dp)) }
        list2.forEach { item -> binding.sortableList2.addView(createItemView(item, dp)) }

        // Forward drag events from all children (titles, counts, items) to the outer box
        forwardChildDragEvents(binding.sortableBox1)
        forwardChildDragEvents(binding.sortableBox2)
    }

    @SuppressLint("ClickableViewAccessibility")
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

        var startX = 0f
        var startY = 0f
        val touchSlop = 10 * dp

        card.setOnTouchListener { v, event ->
            when (event.action) {
                MotionEvent.ACTION_DOWN -> {
                    startX = event.rawX
                    startY = event.rawY
                    true
                }
                MotionEvent.ACTION_MOVE -> {
                    val dx = Math.abs(event.rawX - startX)
                    val dy = Math.abs(event.rawY - startY)
                    if (dx > touchSlop || dy > touchSlop) {
                        val clipData = ClipData.newPlainText("itemId", item.id.toString())
                        val shadow = View.DragShadowBuilder(v)
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                            v.startDragAndDrop(clipData, shadow, v, 0)
                        } else {
                            @Suppress("DEPRECATION")
                            v.startDrag(clipData, shadow, v, 0)
                        }
                        v.visibility = View.INVISIBLE
                    }
                    true
                }
                MotionEvent.ACTION_UP -> {
                    val dx = Math.abs(event.rawX - startX)
                    val dy = Math.abs(event.rawY - startY)
                    if (dx < touchSlop && dy < touchSlop) {
                        item.list = if (item.list == 1) 2 else 1
                        renderLists()
                    }
                    true
                }
                else -> false
            }
        }

        return card
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
