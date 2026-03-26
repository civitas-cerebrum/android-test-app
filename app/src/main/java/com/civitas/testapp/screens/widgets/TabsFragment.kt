package com.civitas.testapp.screens.widgets

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.civitas.testapp.databinding.FragmentTabsBinding
import com.google.android.material.tabs.TabLayout

class TabsFragment : Fragment() {
    private var _binding: FragmentTabsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentTabsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tabLabels = listOf("Overview", "Details", "Code", "Settings")
        tabLabels.forEachIndexed { index, label ->
            val tab = binding.tabsContainer.newTab().setText(label)
            tab.view.contentDescription = "tab-${index + 1}"
            binding.tabsContainer.addTab(tab)
        }

        val panels = listOf(binding.tabPanel1, binding.tabPanel2, binding.tabPanel3, binding.tabPanel4)

        binding.tabsContainer.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab?) {
                panels.forEach { it.visibility = View.GONE }
                tab?.position?.let { panels.getOrNull(it)?.visibility = View.VISIBLE }
            }
            override fun onTabUnselected(tab: TabLayout.Tab?) {}
            override fun onTabReselected(tab: TabLayout.Tab?) {}
        })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
