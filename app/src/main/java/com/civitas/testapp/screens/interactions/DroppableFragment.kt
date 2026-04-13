package com.civitas.testapp.screens.interactions

import android.annotation.SuppressLint
import android.content.ClipData
import android.content.ClipDescription
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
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
import com.civitas.testapp.databinding.FragmentDroppableBinding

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
    private val zoneItems = mutableMapOf(
        "red" to mutableListOf<DropItem>(),
        "blue" to mutableListOf(),
        "green" to mutableListOf()
    )

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentDroppableBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        sourceItems.addAll(initialItems)
        binding.droppableReset.setOnClickListener { reset() }

        setupDropZone(binding.droppableZoneRed, "red")
        setupDropZone(binding.droppableZoneBlue, "blue")
        setupDropZone(binding.droppableZoneGreen, "green")

        renderAll()
    }

    private fun setupDropZone(zoneContainer: LinearLayout, zoneType: String) {
        val normalBg = createZoneBorder(zoneType, false)
        val highlightBg = createZoneBorder(zoneType, true)
        zoneContainer.background = normalBg

        zoneContainer.setOnDragListener { v, event ->
            when (event.action) {
                DragEvent.ACTION_DRAG_STARTED -> {
                    event.clipDescription?.hasMimeType(ClipDescription.MIMETYPE_TEXT_PLAIN) == true
                }
                DragEvent.ACTION_DRAG_ENTERED -> {
                    v.background = highlightBg
                    true
                }
                DragEvent.ACTION_DRAG_EXITED -> {
                    v.background = normalBg
                    true
                }
                DragEvent.ACTION_DROP -> {
                    val data = event.clipData.getItemAt(0).text.toString()
                    val itemId = data.toIntOrNull() ?: return@setOnDragListener false
                    val item = sourceItems.find { it.id == itemId }
                    val zoneName = zoneType.replaceFirstChar { it.uppercase() }
                    if (item != null && item.type == zoneType) {
                        sourceItems.remove(item)
                        zoneItems[zoneType]!!.add(item)
                        binding.droppableStatus.text = "Dropped ${item.label} into $zoneName Zone"
                        renderAll()
                    } else if (item != null) {
                        binding.droppableStatus.text = "Wrong zone! ${item.label} doesn't belong in $zoneName Zone"
                    }
                    v.background = normalBg
                    item?.type == zoneType
                }
                DragEvent.ACTION_DRAG_ENDED -> {
                    v.background = normalBg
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

    // Also accept drops on child views inside zones (title, count, items container)
    private fun setupChildDragForwarding(parent: LinearLayout, zoneType: String) {
        for (i in 0 until parent.childCount) {
            val child = parent.getChildAt(i)
            child.setOnDragListener { _, event ->
                // Forward all drag events to the parent zone
                parent.onDragEvent(event)
            }
        }
    }

    private fun createZoneBorder(type: String, highlighted: Boolean): GradientDrawable {
        val color = getTypeColor(type)
        val dp = resources.displayMetrics.density
        return GradientDrawable().apply {
            shape = GradientDrawable.RECTANGLE
            cornerRadius = 8 * dp
            setStroke(
                (2 * dp).toInt(),
                if (highlighted) color else Color.argb(128, Color.red(color), Color.green(color), Color.blue(color))
            )
            if (highlighted) {
                setColor(Color.argb(40, Color.red(color), Color.green(color), Color.blue(color)))
            } else {
                setColor(Color.TRANSPARENT)
            }
        }
    }

    private fun reset() {
        sourceItems.clear()
        sourceItems.addAll(initialItems)
        zoneItems.forEach { (_, list) -> list.clear() }
        binding.droppableStatus.text = "Ready"
        renderAll()
    }

    @SuppressLint("ClickableViewAccessibility")
    private fun createSourceChip(item: DropItem): TextView {
        val dp = resources.displayMetrics.density
        return TextView(requireContext()).apply {
            text = item.label
            contentDescription = "droppable-item-${item.id}"
            textSize = 14f
            setTextColor(Color.WHITE)
            val bg = GradientDrawable().apply {
                shape = GradientDrawable.RECTANGLE
                cornerRadius = 16 * dp
                setColor(getTypeColor(item.type))
            }
            background = bg
            setPadding((14 * dp).toInt(), (8 * dp).toInt(), (14 * dp).toInt(), (8 * dp).toInt())
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply { marginEnd = (8 * dp).toInt() }

            // Start drag almost immediately on touch-move (no long press needed)
            var startX = 0f
            var startY = 0f
            val touchSlop = 10 * dp

            setOnTouchListener { v, event ->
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
                            // Tap: auto-drop to matching zone
                            dropItemToMatchingZone(item)
                        }
                        true
                    }
                    else -> false
                }
            }
        }
    }

    private fun renderAll() {
        val dp = resources.displayMetrics.density

        binding.droppableSource.removeAllViews()
        sourceItems.forEach { item ->
            binding.droppableSource.addView(createSourceChip(item))
        }

        renderZoneItems(binding.droppableZoneRedItems, zoneItems["red"]!!)
        renderZoneItems(binding.droppableZoneBlueItems, zoneItems["blue"]!!)
        renderZoneItems(binding.droppableZoneGreenItems, zoneItems["green"]!!)

        binding.droppableZoneRed.background = createZoneBorder("red", false)
        binding.droppableZoneBlue.background = createZoneBorder("blue", false)
        binding.droppableZoneGreen.background = createZoneBorder("green", false)

        // Forward drag events from child views to the zone container
        setupChildDragForwarding(binding.droppableZoneRed, "red")
        setupChildDragForwarding(binding.droppableZoneBlue, "blue")
        setupChildDragForwarding(binding.droppableZoneGreen, "green")

        binding.droppableZoneCountRed.text = "${zoneItems["red"]!!.size} items"
        binding.droppableZoneCountBlue.text = "${zoneItems["blue"]!!.size} items"
        binding.droppableZoneCountGreen.text = "${zoneItems["green"]!!.size} items"
    }

    private fun renderZoneItems(container: LinearLayout, items: List<DropItem>) {
        val dp = resources.displayMetrics.density
        container.removeAllViews()
        items.forEach { item ->
            val tv = TextView(requireContext()).apply {
                text = item.label
                contentDescription = "dropped-item-${item.id}"
                setTextColor(getTypeColor(item.type))
                textSize = 13f
                val bg = GradientDrawable().apply {
                    shape = GradientDrawable.RECTANGLE
                    cornerRadius = 4 * dp
                    setColor(Color.argb(30, Color.red(getTypeColor(item.type)), Color.green(getTypeColor(item.type)), Color.blue(getTypeColor(item.type))))
                }
                background = bg
                setPadding((8 * dp).toInt(), (6 * dp).toInt(), (8 * dp).toInt(), (6 * dp).toInt())
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply { topMargin = (4 * dp).toInt() }
            }
            container.addView(tv)
        }
    }

    private fun dropItemToMatchingZone(item: DropItem) {
        val zone = zoneItems[item.type]
        if (zone != null) {
            sourceItems.remove(item)
            zone.add(item)
            binding.droppableStatus.text = "Dropped ${item.label} into ${item.type.replaceFirstChar { it.uppercase() }} Zone"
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
