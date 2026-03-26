package com.civitas.testapp.screens.widgets

import android.graphics.Typeface
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.civitas.testapp.databinding.FragmentTableBinding
import com.civitas.testapp.models.TableData
import com.civitas.testapp.models.TableRow

class TableFragment : Fragment() {
    private var _binding: FragmentTableBinding? = null
    private val binding get() = _binding!!
    private val pageSize = 5
    private var currentPage = 1
    private var searchQuery = ""
    private var sortColumn = ""
    private var sortAsc = true
    private val selectedEmails = mutableSetOf<String>()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentTableBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.tableSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                searchQuery = s.toString()
                currentPage = 1
                renderTable()
            }
        })

        binding.tablePrev.setOnClickListener {
            if (currentPage > 1) { currentPage--; renderTable() }
        }
        binding.tableNext.setOnClickListener {
            if (currentPage < totalPages()) { currentPage++; renderTable() }
        }

        renderTable()
    }

    private fun filteredRows(): List<TableRow> {
        if (searchQuery.isBlank()) return TableData.rows
        val q = searchQuery.lowercase()
        return TableData.rows.filter {
            it.name.lowercase().contains(q) || it.email.lowercase().contains(q) ||
            it.role.lowercase().contains(q) || it.status.lowercase().contains(q)
        }
    }

    private fun sortedRows(): List<TableRow> {
        val rows = filteredRows()
        if (sortColumn.isBlank()) return rows
        return rows.sortedWith(compareBy<TableRow> {
            when (sortColumn) {
                "name" -> it.name
                "email" -> it.email
                "role" -> it.role
                "status" -> it.status
                "joindate" -> it.joinDate
                else -> ""
            }
        }.let { if (sortAsc) it else it.reversed() })
    }

    private fun totalPages(): Int = maxOf(1, (sortedRows().size + pageSize - 1) / pageSize)

    private fun paginatedRows(): List<TableRow> {
        val start = (currentPage - 1) * pageSize
        return sortedRows().drop(start).take(pageSize)
    }

    private fun renderTable() {
        binding.tableContainer.removeAllViews()
        val dp = resources.displayMetrics.density

        // Header row
        val headerRow = LinearLayout(requireContext()).apply {
            orientation = LinearLayout.HORIZONTAL
            setPadding(0, (8 * dp).toInt(), 0, (8 * dp).toInt())
        }
        val selectAllCb = CheckBox(requireContext()).apply {
            contentDescription = "table-select-all"
            isChecked = paginatedRows().isNotEmpty() && paginatedRows().all { selectedEmails.contains(it.email) }
            setOnCheckedChangeListener { _, isChecked ->
                paginatedRows().forEach { row ->
                    if (isChecked) selectedEmails.add(row.email) else selectedEmails.remove(row.email)
                }
                renderTable()
            }
        }
        headerRow.addView(selectAllCb)

        val columns = listOf("name" to "Name", "email" to "Email", "role" to "Role", "status" to "Status", "joindate" to "Join Date")
        columns.forEach { (key, label) ->
            val tv = TextView(requireContext()).apply {
                text = label + if (sortColumn == key) (if (sortAsc) " \u25B2" else " \u25BC") else ""
                contentDescription = "table-header-$key"
                setTypeface(null, Typeface.BOLD)
                setPadding((8 * dp).toInt(), 0, (8 * dp).toInt(), 0)
                minWidth = (80 * dp).toInt()
                setOnClickListener {
                    if (sortColumn == key) sortAsc = !sortAsc else { sortColumn = key; sortAsc = true }
                    currentPage = 1
                    renderTable()
                }
            }
            headerRow.addView(tv)
        }
        binding.tableContainer.addView(headerRow)

        // Data rows
        paginatedRows().forEachIndexed { index, row ->
            val dataRow = LinearLayout(requireContext()).apply {
                orientation = LinearLayout.HORIZONTAL
                contentDescription = "table-row-${index + 1}"
                setPadding(0, (4 * dp).toInt(), 0, (4 * dp).toInt())
            }
            val cb = CheckBox(requireContext()).apply {
                contentDescription = "table-row-checkbox-${index + 1}"
                isChecked = selectedEmails.contains(row.email)
                setOnCheckedChangeListener { _, isChecked ->
                    if (isChecked) selectedEmails.add(row.email) else selectedEmails.remove(row.email)
                    binding.tableSelectedCount.text = "${selectedEmails.size} rows selected"
                }
            }
            dataRow.addView(cb)
            listOf(row.name, row.email, row.role, row.status, row.joinDate).forEach { value ->
                dataRow.addView(TextView(requireContext()).apply {
                    text = value
                    setPadding((8 * dp).toInt(), 0, (8 * dp).toInt(), 0)
                    minWidth = (80 * dp).toInt()
                })
            }
            binding.tableContainer.addView(dataRow)
        }

        binding.tableSelectedCount.text = "${selectedEmails.size} rows selected"
        binding.tablePageInfo.text = "Page $currentPage of ${totalPages()}"
        binding.tablePrev.isEnabled = currentPage > 1
        binding.tableNext.isEnabled = currentPage < totalPages()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
