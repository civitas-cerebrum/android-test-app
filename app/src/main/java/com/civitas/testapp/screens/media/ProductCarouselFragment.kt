package com.civitas.testapp.screens.media

import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.civitas.testapp.databinding.FragmentProductCarouselBinding
import com.google.android.material.card.MaterialCardView

class ProductCarouselFragment : Fragment() {
    private var _binding: FragmentProductCarouselBinding? = null
    private val binding get() = _binding!!
    private var currentSlide = 0

    data class Product(val id: Int, val name: String, val price: String, val description: String, val color: String)

    private val products = listOf(
        Product(1, "Wireless Headphones", "$79.99", "Premium noise-cancelling over-ear headphones", "#6366f1"),
        Product(2, "Smart Watch", "$199.99", "Fitness tracking with heart rate monitoring", "#f59e0b"),
        Product(3, "Portable Speaker", "$49.99", "Waterproof bluetooth speaker with 12h battery", "#22c55e"),
        Product(4, "Laptop Stand", "$34.99", "Adjustable aluminum ergonomic stand", "#3b82f6"),
        Product(5, "Mechanical Keyboard", "$129.99", "RGB backlit with cherry MX switches", "#ef4444"),
        Product(6, "USB-C Hub", "$44.99", "7-in-1 multiport adapter with HDMI and SD card", "#8b5cf6")
    )

    private val slideViews = mutableListOf<View>()
    private val dotViews = mutableListOf<View>()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentProductCarouselBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val dp = resources.displayMetrics.density

        // Create carousel slides
        products.forEachIndexed { i, product ->
            val slideLayout = LinearLayout(requireContext()).apply {
                orientation = LinearLayout.VERTICAL
                contentDescription = "product-slide-$i"
                layoutParams = FrameLayout.LayoutParams(
                    FrameLayout.LayoutParams.MATCH_PARENT,
                    FrameLayout.LayoutParams.MATCH_PARENT
                )
                visibility = if (i == 0) View.VISIBLE else View.GONE
            }
            val imageView = View(requireContext()).apply {
                contentDescription = "product-image-$i"
                setBackgroundColor(Color.parseColor(product.color))
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT, (160 * dp).toInt()
                )
            }
            val infoLayout = LinearLayout(requireContext()).apply {
                orientation = LinearLayout.VERTICAL
                setPadding((12 * dp).toInt(), (8 * dp).toInt(), (12 * dp).toInt(), (8 * dp).toInt())
            }
            val nameView = TextView(requireContext()).apply {
                text = product.name
                contentDescription = "product-name-$i"
                textSize = 16f
                setTypeface(null, android.graphics.Typeface.BOLD)
            }
            val priceView = TextView(requireContext()).apply {
                text = product.price
                contentDescription = "product-price-$i"
                textSize = 14f
                setTextColor(Color.parseColor("#2196F3"))
                setTypeface(null, android.graphics.Typeface.BOLD)
            }
            val descView = TextView(requireContext()).apply {
                text = product.description
                textSize = 12f
            }
            infoLayout.addView(nameView)
            infoLayout.addView(priceView)
            infoLayout.addView(descView)
            slideLayout.addView(imageView)
            slideLayout.addView(infoLayout)
            binding.productCarouselTrack.addView(slideLayout)
            slideViews.add(slideLayout)
        }

        // Dots
        products.forEachIndexed { i, _ ->
            val dot = View(requireContext()).apply {
                contentDescription = "product-dot-$i"
                layoutParams = LinearLayout.LayoutParams((10 * dp).toInt(), (10 * dp).toInt()).apply {
                    marginStart = (4 * dp).toInt()
                    marginEnd = (4 * dp).toInt()
                }
                setOnClickListener { goTo(i) }
            }
            binding.productDots.addView(dot)
            dotViews.add(dot)
        }

        updateSlide()

        binding.productCarouselPrev.setOnClickListener { prev() }
        binding.productCarouselNext.setOnClickListener { next() }

        // Product grid
        binding.productGrid.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.productGrid.adapter = ProductGridAdapter()
    }

    private fun prev() {
        currentSlide = (currentSlide - 1 + products.size) % products.size
        updateSlide()
    }

    private fun next() {
        currentSlide = (currentSlide + 1) % products.size
        updateSlide()
    }

    private fun goTo(i: Int) {
        currentSlide = i
        updateSlide()
    }

    private fun updateSlide() {
        slideViews.forEachIndexed { i, v -> v.visibility = if (i == currentSlide) View.VISIBLE else View.GONE }
        dotViews.forEachIndexed { i, v ->
            v.setBackgroundColor(if (i == currentSlide) Color.parseColor("#2196F3") else Color.parseColor("#CCCCCC"))
        }
        binding.productCarouselIndicator.text = "${currentSlide + 1} / ${products.size}"
    }

    inner class ProductGridAdapter : RecyclerView.Adapter<ProductGridAdapter.VH>() {
        inner class VH(val card: MaterialCardView) : RecyclerView.ViewHolder(card)

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
            val dp = resources.displayMetrics.density
            val card = MaterialCardView(requireContext()).apply {
                layoutParams = RecyclerView.LayoutParams(
                    RecyclerView.LayoutParams.MATCH_PARENT,
                    RecyclerView.LayoutParams.WRAP_CONTENT
                ).apply {
                    bottomMargin = (8 * dp).toInt()
                    marginStart = (4 * dp).toInt()
                    marginEnd = (4 * dp).toInt()
                }
                radius = 8 * dp
            }
            return VH(card)
        }

        override fun onBindViewHolder(holder: VH, position: Int) {
            val dp = resources.displayMetrics.density
            val product = products[position]
            holder.card.removeAllViews()
            holder.card.contentDescription = "product-card-$position"

            val layout = LinearLayout(requireContext()).apply {
                orientation = LinearLayout.VERTICAL
            }
            val thumb = View(requireContext()).apply {
                contentDescription = "product-thumb-$position"
                setBackgroundColor(Color.parseColor(product.color))
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT, (100 * dp).toInt()
                )
            }
            val info = LinearLayout(requireContext()).apply {
                orientation = LinearLayout.VERTICAL
                setPadding((8 * dp).toInt(), (6 * dp).toInt(), (8 * dp).toInt(), (6 * dp).toInt())
            }
            val name = TextView(requireContext()).apply {
                text = product.name
                textSize = 13f
                setTypeface(null, android.graphics.Typeface.BOLD)
            }
            val price = TextView(requireContext()).apply {
                text = product.price
                textSize = 12f
                setTextColor(Color.parseColor("#2196F3"))
                setTypeface(null, android.graphics.Typeface.BOLD)
            }
            info.addView(name)
            info.addView(price)
            layout.addView(thumb)
            layout.addView(info)
            holder.card.addView(layout)
        }

        override fun getItemCount() = products.size
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
