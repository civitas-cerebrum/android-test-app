package com.civitas.testapp.screens.media

import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.civitas.testapp.databinding.FragmentGalleryBinding

class GalleryFragment : Fragment() {
    private var _binding: FragmentGalleryBinding? = null
    private val binding get() = _binding!!

    data class GalleryItem(val id: Int, val alt: String, val color: String)

    private val items = listOf(
        GalleryItem(1, "Mountain landscape", "#6366f1"),
        GalleryItem(2, "Ocean sunset", "#f59e0b"),
        GalleryItem(3, "Forest path", "#22c55e"),
        GalleryItem(4, "City skyline", "#3b82f6"),
        GalleryItem(5, "Desert dunes", "#ef4444"),
        GalleryItem(6, "Snowy peaks", "#06b6d4"),
        GalleryItem(7, "Autumn leaves", "#f97316"),
        GalleryItem(8, "Tropical beach", "#8b5cf6")
    )

    private var activeIndex = 0

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentGalleryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.galleryGrid.layoutManager = GridLayoutManager(requireContext(), 4)
        binding.galleryGrid.adapter = GalleryAdapter()

        binding.galleryPrev.setOnClickListener {
            activeIndex = (activeIndex - 1 + items.size) % items.size
            updateOverlay()
        }
        binding.galleryNext.setOnClickListener {
            activeIndex = (activeIndex + 1) % items.size
            updateOverlay()
        }
        binding.galleryClose.setOnClickListener {
            binding.galleryOverlay.visibility = View.GONE
        }
        binding.galleryOverlay.setOnClickListener {
            binding.galleryOverlay.visibility = View.GONE
        }
    }

    private fun openOverlay(index: Int) {
        activeIndex = index
        updateOverlay()
        binding.galleryOverlay.visibility = View.VISIBLE
    }

    private fun updateOverlay() {
        val item = items[activeIndex]
        binding.galleryFullImage.setBackgroundColor(Color.parseColor(item.color))
        binding.galleryCaption.text = "Image ${activeIndex + 1} of ${items.size}"
    }

    inner class GalleryAdapter : RecyclerView.Adapter<GalleryAdapter.VH>() {
        inner class VH(val view: View) : RecyclerView.ViewHolder(view)

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
            val dp = resources.displayMetrics.density
            val tv = TextView(requireContext()).apply {
                gravity = Gravity.CENTER
                setTextColor(Color.WHITE)
                textSize = 10f
                setPadding((4 * dp).toInt(), (4 * dp).toInt(), (4 * dp).toInt(), (4 * dp).toInt())
                layoutParams = ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, (100 * dp).toInt())
            }
            return VH(tv)
        }

        override fun onBindViewHolder(holder: VH, position: Int) {
            val item = items[position]
            val tv = holder.view as TextView
            tv.text = item.alt
            tv.setBackgroundColor(Color.parseColor(item.color))
            tv.contentDescription = "gallery-item-${position + 1}"
            tv.setOnClickListener { openOverlay(position) }
        }

        override fun getItemCount() = items.size
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
