package com.civitas.testapp.navigation

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.civitas.testapp.R
import com.civitas.testapp.models.NavigationConfig
import com.civitas.testapp.models.ScreenItem

class CategoryListFragment : Fragment() {

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        return inflater.inflate(R.layout.fragment_category_list, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val categoryName = arguments?.getString("category") ?: return
        val category = NavigationConfig.categories.find { it.category == categoryName } ?: return

        val recyclerView = view.findViewById<RecyclerView>(R.id.screen_list)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = ScreenAdapter(category.items) { screen ->
            val navId = screenNavigationId(screen.routeName)
            if (navId != 0) {
                findNavController().navigate(navId)
            }
        }
    }

    private fun screenNavigationId(routeName: String): Int {
        return when (routeName) {
            "buttons" -> R.id.buttonsFragment
            "radiobuttons" -> R.id.radioButtonsFragment
            "textInputs" -> R.id.textInputsFragment
            "checkboxes" -> R.id.checkboxesFragment
            "sliders" -> R.id.slidersFragment
            "sliderIndicator" -> R.id.sliderIndicatorFragment
            "dragProgress" -> R.id.dragProgressFragment
            "forms" -> R.id.submissionFormFragment
            "dropDown" -> R.id.dropdownFragment
            "fileUpload" -> R.id.fileUploadFragment
            "autocomplete" -> R.id.autocompleteFragment
            "otpInput" -> R.id.otpInputFragment
            "alerts" -> R.id.alertsFragment
            "modal" -> R.id.modalFragment
            "toast" -> R.id.toastFragment
            "tooltip" -> R.id.tooltipFragment
            "drawer" -> R.id.drawerFragment
            "tabs" -> R.id.tabsFragment
            "accordion" -> R.id.accordionFragment
            "progress" -> R.id.progressFragment
            "table" -> R.id.tableFragment
            "sortable" -> R.id.sortableFragment
            "draggable" -> R.id.draggableFragment
            "droppable" -> R.id.droppableFragment
            "tall" -> R.id.tallPageFragment
            "loading" -> R.id.loadingStatesFragment
            "dynamicForm" -> R.id.dynamicFormFragment
            "gallery" -> R.id.galleryFragment
            "carousel" -> R.id.carouselFragment
            "productCarousel" -> R.id.productCarouselFragment
            "loginForm" -> R.id.loginFormFragment
            "piniaCounter" -> R.id.counterFragment
            "longList" -> R.id.longListFragment
            "multistep" -> R.id.multistepFormFragment
            "stateViewer" -> R.id.stateViewerFragment
            else -> 0
        }
    }
}

class ScreenAdapter(
    private val screens: List<ScreenItem>,
    private val onClick: (ScreenItem) -> Unit
) : RecyclerView.Adapter<ScreenAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val label: TextView = view.findViewById(R.id.screen_label)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_screen_row, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val screen = screens[position]
        holder.label.text = screen.label
        holder.itemView.contentDescription = "category-item-${screen.routeName}"
        holder.itemView.setOnClickListener { onClick(screen) }
    }

    override fun getItemCount() = screens.size
}
