package com.civitas.testapp.screens.edgecases

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.civitas.testapp.R
import com.civitas.testapp.databinding.FragmentLongListBinding

data class ListItem(val id: Int, val name: String, val category: String)

class LongListFragment : Fragment() {
    private var _binding: FragmentLongListBinding? = null
    private val binding get() = _binding!!

    private val allItems = (1..200).map { i ->
        ListItem(i, "Item $i", listOf("Alpha", "Beta", "Gamma", "Delta")[(i - 1) % 4])
    }
    private var filteredItems = allItems.toList()
    private lateinit var adapter: LongListAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentLongListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = LongListAdapter(filteredItems)
        binding.longListRecycler.layoutManager = LinearLayoutManager(requireContext())
        binding.longListRecycler.adapter = adapter

        updateCount()

        binding.longListSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                filterList(s?.toString() ?: "")
            }
        })

        binding.longListClear.setOnClickListener {
            binding.longListSearch.setText("")
        }
    }

    private fun filterList(query: String) {
        val q = query.lowercase()
        filteredItems = if (q.isEmpty()) {
            allItems
        } else {
            allItems.filter { item ->
                item.name.lowercase().contains(q) || item.category.lowercase().contains(q)
            }
        }
        adapter.updateItems(filteredItems)
        updateCount()

        binding.longListClear.visibility = if (query.isNotEmpty()) View.VISIBLE else View.GONE
        binding.longListEmpty.visibility = if (filteredItems.isEmpty()) View.VISIBLE else View.GONE
        binding.longListRecycler.visibility = if (filteredItems.isEmpty()) View.GONE else View.VISIBLE
    }

    private fun updateCount() {
        binding.longListCount.text = "Showing ${filteredItems.size} of ${allItems.size} items"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

class LongListAdapter(
    private var items: List<ListItem>
) : RecyclerView.Adapter<LongListAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val name: TextView = view.findViewById(android.R.id.text1)
        val category: TextView = view.findViewById(android.R.id.text2)
    }

    fun updateItems(newItems: List<ListItem>) {
        items = newItems
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(
            android.R.layout.simple_list_item_2, parent, false
        )
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.name.text = item.name
        holder.category.text = item.category
        holder.itemView.contentDescription = "long-list-item-${item.id}"
    }

    override fun getItemCount() = items.size
}
