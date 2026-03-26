package com.civitas.testapp.screens.alertsdialogs

import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.fragment.app.Fragment
import com.civitas.testapp.databinding.FragmentDrawerBinding

class DrawerFragment : Fragment() {
    private var _binding: FragmentDrawerBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentDrawerBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.drawerOpenLeft.setOnClickListener { openDrawer("left") }
        binding.drawerOpenRight.setOnClickListener { openDrawer("right") }
        binding.drawerClose.setOnClickListener { closeDrawer() }
        binding.drawerOverlay.setOnClickListener { closeDrawer() }
    }

    private fun openDrawer(side: String) {
        binding.drawerOverlay.visibility = View.VISIBLE
        binding.drawerPanel.visibility = View.VISIBLE
        val params = binding.drawerPanel.layoutParams as FrameLayout.LayoutParams
        params.gravity = if (side == "left") Gravity.START else Gravity.END
        binding.drawerPanel.layoutParams = params
        binding.drawerHeading.text = if (side == "left") "Left Drawer" else "Right Drawer"
        binding.drawerBody.text = "This is the $side drawer. Click the button or backdrop to close it."
        binding.drawerStatus.text = side
    }

    private fun closeDrawer() {
        binding.drawerOverlay.visibility = View.GONE
        binding.drawerPanel.visibility = View.GONE
        binding.drawerStatus.text = "closed"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
