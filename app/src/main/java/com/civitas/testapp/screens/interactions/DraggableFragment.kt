package com.civitas.testapp.screens.interactions

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.civitas.testapp.databinding.FragmentDraggableBinding
import com.google.android.material.card.MaterialCardView

class DraggableFragment : Fragment() {
    private var _binding: FragmentDraggableBinding? = null
    private val binding get() = _binding!!

    data class DragItem(val id: Int, val label: String, var x: Float, var y: Float)

    private val items = mutableListOf(
        DragItem(1, "Block A", 40f, 40f),
        DragItem(2, "Block B", 200f, 40f),
        DragItem(3, "Block C", 40f, 160f),
        DragItem(4, "Block D", 200f, 160f)
    )

    private var draggingView: View? = null
    private var draggingItem: DragItem? = null
    private var offsetX = 0f
    private var offsetY = 0f

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentDraggableBinding.inflate(inflater, container, false)
        return binding.root
    }

    @SuppressLint("ClickableViewAccessibility")
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val dp = resources.displayMetrics.density

        items.forEach { item ->
            val card = MaterialCardView(requireContext()).apply {
                contentDescription = "draggable-item-${item.id}"
                layoutParams = FrameLayout.LayoutParams((80 * dp).toInt(), (40 * dp).toInt())
                setCardElevation(2 * dp)
                radius = 4 * dp
            }
            val tv = TextView(requireContext()).apply {
                text = item.label
                textSize = 12f
                gravity = android.view.Gravity.CENTER
            }
            card.addView(tv, FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT
            ))
            card.x = item.x * dp
            card.y = item.y * dp
            card.tag = item
            binding.draggableCanvas.addView(card)
        }

        binding.draggableCanvas.setOnTouchListener { _, event ->
            when (event.action) {
                MotionEvent.ACTION_DOWN -> {
                    val child = findChildAt(event.x, event.y)
                    if (child != null) {
                        draggingView = child
                        draggingItem = child.tag as DragItem
                        offsetX = event.x - child.x
                        offsetY = event.y - child.y
                        binding.draggableStatus.text = "item-${draggingItem!!.id}"
                        child.elevation = 8 * dp
                    }
                    true
                }
                MotionEvent.ACTION_MOVE -> {
                    draggingView?.let { v ->
                        val newX = (event.x - offsetX).coerceIn(0f, binding.draggableCanvas.width - v.width.toFloat())
                        val newY = (event.y - offsetY).coerceIn(0f, binding.draggableCanvas.height - v.height.toFloat())
                        v.x = newX
                        v.y = newY
                        draggingItem?.x = newX / dp
                        draggingItem?.y = newY / dp
                    }
                    true
                }
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                    draggingView?.elevation = 2 * dp
                    draggingView = null
                    draggingItem = null
                    binding.draggableStatus.text = "none"
                    true
                }
                else -> false
            }
        }
    }

    private fun findChildAt(x: Float, y: Float): View? {
        for (i in binding.draggableCanvas.childCount - 1 downTo 0) {
            val child = binding.draggableCanvas.getChildAt(i)
            if (x >= child.x && x <= child.x + child.width && y >= child.y && y <= child.y + child.height) {
                return child
            }
        }
        return null
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
