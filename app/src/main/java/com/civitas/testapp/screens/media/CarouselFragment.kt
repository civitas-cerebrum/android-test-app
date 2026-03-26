package com.civitas.testapp.screens.media

import android.graphics.Color
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.civitas.testapp.databinding.FragmentCarouselBinding

class CarouselFragment : Fragment() {
    private var _binding: FragmentCarouselBinding? = null
    private val binding get() = _binding!!
    private val handler = Handler(Looper.getMainLooper())
    private var autoplayRunnable: Runnable? = null
    private var isPlaying = true
    private var currentSlide = 0

    data class Slide(val id: Int, val title: String, val desc: String, val color: String)

    private val slides = listOf(
        Slide(1, "Welcome to the Carousel", "This is slide one", "#6366f1"),
        Slide(2, "Interactive Components", "This is slide two", "#f59e0b"),
        Slide(3, "Built with Vue 3", "This is slide three", "#22c55e"),
        Slide(4, "Test Automation Ready", "This is slide four", "#3b82f6"),
        Slide(5, "Fully Responsive", "This is slide five", "#ef4444")
    )

    private val slideViews = mutableListOf<View>()
    private val dotViews = mutableListOf<View>()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentCarouselBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val dp = resources.displayMetrics.density

        // Create slide views
        slides.forEachIndexed { i, slide ->
            val slideView = LinearLayout(requireContext()).apply {
                orientation = LinearLayout.VERTICAL
                gravity = Gravity.CENTER
                setBackgroundColor(Color.parseColor(slide.color))
                contentDescription = "carousel-slide-${i + 1}"
                layoutParams = FrameLayout.LayoutParams(
                    FrameLayout.LayoutParams.MATCH_PARENT,
                    FrameLayout.LayoutParams.MATCH_PARENT
                )
                visibility = if (i == 0) View.VISIBLE else View.GONE
            }
            val title = TextView(requireContext()).apply {
                text = slide.title
                textSize = 18f
                setTextColor(Color.WHITE)
                gravity = Gravity.CENTER
                setTypeface(null, android.graphics.Typeface.BOLD)
            }
            val desc = TextView(requireContext()).apply {
                text = slide.desc
                textSize = 14f
                setTextColor(Color.WHITE)
                gravity = Gravity.CENTER
                alpha = 0.9f
            }
            slideView.addView(title)
            slideView.addView(desc)
            binding.carouselTrack.addView(slideView)
            slideViews.add(slideView)
        }

        // Create dots
        slides.forEachIndexed { i, _ ->
            val dot = View(requireContext()).apply {
                contentDescription = "carousel-dot-${i + 1}"
                layoutParams = LinearLayout.LayoutParams((10 * dp).toInt(), (10 * dp).toInt()).apply {
                    marginStart = (4 * dp).toInt()
                    marginEnd = (4 * dp).toInt()
                }
                setOnClickListener { goTo(i) }
            }
            binding.carouselDots.addView(dot)
            dotViews.add(dot)
        }

        updateSlide()

        binding.carouselPrev.setOnClickListener { prev() }
        binding.carouselNext.setOnClickListener { next() }
        binding.carouselAutoplay.setOnClickListener { togglePlay() }

        startAutoplay()
    }

    private fun prev() {
        currentSlide = (currentSlide - 1 + slides.size) % slides.size
        updateSlide()
    }

    private fun next() {
        currentSlide = (currentSlide + 1) % slides.size
        updateSlide()
    }

    private fun goTo(index: Int) {
        currentSlide = index
        updateSlide()
    }

    private fun updateSlide() {
        slideViews.forEachIndexed { i, v -> v.visibility = if (i == currentSlide) View.VISIBLE else View.GONE }
        dotViews.forEachIndexed { i, v ->
            v.setBackgroundColor(if (i == currentSlide) Color.parseColor("#2196F3") else Color.parseColor("#CCCCCC"))
        }
        binding.carouselIndicator.text = "Slide ${currentSlide + 1} of ${slides.size}"
    }

    private fun togglePlay() {
        isPlaying = !isPlaying
        binding.carouselAutoplay.text = if (isPlaying) "Pause" else "Play"
        if (isPlaying) startAutoplay() else stopAutoplay()
    }

    private fun startAutoplay() {
        stopAutoplay()
        autoplayRunnable = object : Runnable {
            override fun run() {
                next()
                handler.postDelayed(this, 3000)
            }
        }
        handler.postDelayed(autoplayRunnable!!, 3000)
    }

    private fun stopAutoplay() {
        autoplayRunnable?.let { handler.removeCallbacks(it) }
        autoplayRunnable = null
    }

    override fun onDestroyView() {
        stopAutoplay()
        super.onDestroyView()
        _binding = null
    }
}
