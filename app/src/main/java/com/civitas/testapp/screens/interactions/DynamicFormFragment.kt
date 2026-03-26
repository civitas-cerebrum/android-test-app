package com.civitas.testapp.screens.interactions

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.civitas.testapp.databinding.FragmentDynamicFormBinding
import com.google.android.material.button.MaterialButton

class DynamicFormFragment : Fragment() {
    private var _binding: FragmentDynamicFormBinding? = null
    private val binding get() = _binding!!

    data class DynamicField(val id: Int, val label: String, var editText: EditText? = null)

    private val fields = mutableListOf<DynamicField>()
    private var nextId = 2
    private var fieldCount = 1

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentDynamicFormBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        fields.add(DynamicField(1, "Field 1"))
        renderFields()

        binding.dynamicAdd.setOnClickListener {
            fieldCount++
            fields.add(DynamicField(nextId++, "Field $fieldCount"))
            renderFields()
        }

        binding.dynamicSubmit.setOnClickListener {
            onSubmit()
        }
    }

    private fun renderFields() {
        val dp = resources.displayMetrics.density
        binding.dynamicForm.removeAllViews()

        fields.forEachIndexed { index, field ->
            val row = LinearLayout(requireContext()).apply {
                orientation = LinearLayout.HORIZONTAL
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply { bottomMargin = (8 * dp).toInt() }
                gravity = android.view.Gravity.CENTER_VERTICAL
            }

            val label = TextView(requireContext()).apply {
                text = field.label
                textSize = 14f
                minWidth = (80 * dp).toInt()
            }

            val editText = EditText(requireContext()).apply {
                contentDescription = "dynamic-field-${field.id}"
                hint = field.label
                setText(field.editText?.text?.toString() ?: "")
                layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
                inputType = android.text.InputType.TYPE_CLASS_TEXT
            }
            field.editText = editText

            row.addView(label)
            row.addView(editText)

            if (fields.size > 1) {
                val removeBtn = MaterialButton(requireContext(), null, com.google.android.material.R.attr.materialButtonOutlinedStyle).apply {
                    text = "Remove"
                    contentDescription = "dynamic-remove-${field.id}"
                    textSize = 10f
                    layoutParams = LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                    ).apply { marginStart = (4 * dp).toInt() }
                    setOnClickListener {
                        if (fields.size > 1) {
                            fields.removeAt(index)
                            renderFields()
                        }
                    }
                }
                row.addView(removeBtn)
            }

            binding.dynamicForm.addView(row)
        }
    }

    private fun onSubmit() {
        val dp = resources.displayMetrics.density
        binding.dynamicResult.removeAllViews()
        binding.dynamicResult.visibility = View.VISIBLE

        val title = TextView(requireContext()).apply {
            text = "Submitted Values"
            textSize = 16f
            setTypeface(null, android.graphics.Typeface.BOLD)
            setPadding(0, 0, 0, (8 * dp).toInt())
        }
        binding.dynamicResult.addView(title)

        fields.forEach { field ->
            val tv = TextView(requireContext()).apply {
                text = "${field.label}: ${field.editText?.text?.toString() ?: ""}"
                textSize = 14f
                setPadding(0, (4 * dp).toInt(), 0, (4 * dp).toInt())
            }
            binding.dynamicResult.addView(tv)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
