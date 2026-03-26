package com.civitas.testapp.screens.interactions

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.civitas.testapp.databinding.FragmentDroppableBinding
import com.google.android.material.button.MaterialButton

class DroppableFragment : Fragment() {
    private var _binding: FragmentDroppableBinding? = null
    private val binding get() = _binding!!

    data class DropItem(val id: Int, val label: String, val type: String)

    private val initialItems = listOf(
        DropItem(1, "Red 1", "red"),
        DropItem(2, "Red 2", "red"),
        DropItem(3, "Blue 1", "blue"),
        DropItem(4, "Blue 2", "blue"),
        DropItem(5, "Green 1", "green"),
        DropItem(6, "Green 2", "green")
    )

    private val sourceItems = mutableListOf<DropItem>()
    private val zoneItems = mutableMapOf("red" to mutableListOf<DropItem>(), "blue" to mutableListOf(), "green" to mutableListOf())

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentDroppableBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        sourceItems.addAll(initialItems)

        binding.droppableReset.setOnClickListener { reset() }
        renderAll()
    }

    private fun reset() {
        sourceItems.clear()
        sourceItems.addAll(initialItems)
        zoneItems.forEach { (_, list) -> list.clear() }
        binding.droppableStatus.text = "Ready"
        renderAll()
    }

    private fun renderAll() {
        val dp = resources.displayMetrics.density
        binding.droppableSource.removeAllViews()
        binding.droppableZoneRed.removeAllViews()
        binding.droppableZoneBlue.removeAllViews()
        binding.droppableZoneGreen.removeAllViews()

        sourceItems.forEach { item ->
            val btn = MaterialButton(requireContext(), null, com.google.android.material.R.attr.materialButtonOutlinedStyle).apply {
                text = item.label
                contentDescription = "droppable-item-${item.id}"
                textSize = 12f
                setTextColor(getTypeColor(item.type))
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply { marginEnd = (4 * dp).toInt() }
                setOnClickListener { dropItem(item) }
            }
            binding.droppableSource.addView(btn)
        }

        fun renderZone(container: LinearLayout, items: List<DropItem>) {
            items.forEach { item ->
                val tv = TextView(requireContext()).apply {
                    text = item.label
                    setTextColor(getTypeColor(item.type))
                    setPadding((8 * dp).toInt(), (6 * dp).toInt(), (8 * dp).toInt(), (6 * dp).toInt())
                    textSize = 12f
                }
                container.addView(tv)
            }
        }

        renderZone(binding.droppableZoneRed, zoneItems["red"]!!)
        renderZone(binding.droppableZoneBlue, zoneItems["blue"]!!)
        renderZone(binding.droppableZoneGreen, zoneItems["green"]!!)

        binding.droppableZoneCountRed.text = "${zoneItems["red"]!!.size} items"
        binding.droppableZoneCountBlue.text = "${zoneItems["blue"]!!.size} items"
        binding.droppableZoneCountGreen.text = "${zoneItems["green"]!!.size} items"
    }

    private fun dropItem(item: DropItem) {
        // Simulate dropping: tap an item, then tap a zone. For simplicity, auto-drop into matching zone.
        val zone = zoneItems[item.type]
        if (zone != null) {
            sourceItems.remove(item)
            zone.add(item)
            binding.droppableStatus.text = "Dropped ${item.label} into ${item.type.replaceFirstChar { it.uppercase() }} Zone"
        } else {
            binding.droppableStatus.text = "Wrong zone!"
        }
        renderAll()
    }

    private fun getTypeColor(type: String): Int = when (type) {
        "red" -> Color.parseColor("#ef4444")
        "blue" -> Color.parseColor("#3b82f6")
        "green" -> Color.parseColor("#22c55e")
        else -> Color.BLACK
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
