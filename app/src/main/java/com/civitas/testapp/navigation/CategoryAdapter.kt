package com.civitas.testapp.navigation

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.civitas.testapp.R
import com.civitas.testapp.models.CategoryItem

class CategoryAdapter(
    private val categories: List<CategoryItem>,
    private val onClick: (CategoryItem) -> Unit
) : RecyclerView.Adapter<CategoryAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val icon: TextView = view.findViewById(R.id.category_icon)
        val title: TextView = view.findViewById(R.id.category_title)
        val count: TextView = view.findViewById(R.id.category_count)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_category_card, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val category = categories[position]
        holder.icon.text = category.icon
        holder.title.text = category.category
        holder.count.text = "${category.items.size} screens"
        holder.itemView.contentDescription = "home-card-${category.items.firstOrNull()?.routeName ?: position}"
        holder.itemView.setOnClickListener { onClick(category) }
    }

    override fun getItemCount() = categories.size
}
