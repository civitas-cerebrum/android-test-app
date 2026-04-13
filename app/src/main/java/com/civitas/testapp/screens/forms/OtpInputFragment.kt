package com.civitas.testapp.screens.forms

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.text.Editable
import android.text.InputFilter
import android.text.InputType
import android.text.TextWatcher
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.LinearLayout
import androidx.fragment.app.Fragment
import com.civitas.testapp.databinding.FragmentOtpInputBinding

class OtpInputFragment : Fragment() {
    private var _binding: FragmentOtpInputBinding? = null
    private val binding get() = _binding!!
    private val handler = Handler(Looper.getMainLooper())

    private var digitCount1 = 6
    private var digitCount2 = 4
    private var generatedCode1 = ""
    private var generatedCode2 = ""
    private var timeLeft = 30
    private var timerRunnable: Runnable? = null

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentOtpInputBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        generateCode(1)
        generateCode(2)
        buildDigitInputs(1)
        buildDigitInputs(2)

        updateTimerDisplay()
        timerRunnable = object : Runnable {
            override fun run() {
                timeLeft--
                if (timeLeft <= 0) {
                    generateCode(1)
                    generateCode(2)
                    timeLeft = 30
                    binding.otpCompleteMessage.visibility = View.GONE
                    binding.otpCompleteMessageBasic.visibility = View.GONE
                }
                updateTimerDisplay()
                handler.postDelayed(this, 1000)
            }
        }
        handler.postDelayed(timerRunnable!!, 1000)

        binding.otpAddDigitAutocomplete.setOnClickListener {
            if (digitCount1 < 10) {
                digitCount1++
                generateCode(1)
                buildDigitInputs(1)
                binding.otpCompleteMessage.visibility = View.GONE
            }
        }
        binding.otpRemoveDigitAutocomplete.setOnClickListener {
            if (digitCount1 > 2) {
                digitCount1--
                generateCode(1)
                buildDigitInputs(1)
                binding.otpCompleteMessage.visibility = View.GONE
            }
        }
        binding.otpAddDigitBasic.setOnClickListener {
            if (digitCount2 < 10) {
                digitCount2++
                generateCode(2)
                buildDigitInputs(2)
                binding.otpCompleteMessageBasic.visibility = View.GONE
            }
        }
        binding.otpRemoveDigitBasic.setOnClickListener {
            if (digitCount2 > 2) {
                digitCount2--
                generateCode(2)
                buildDigitInputs(2)
                binding.otpCompleteMessageBasic.visibility = View.GONE
            }
        }
        binding.otpSubmitBasic.setOnClickListener {
            val entered = getEnteredCode(2)
            if (entered == generatedCode2) {
                binding.otpCompleteMessageBasic.text = "\u2713 Code verified successfully!"
            } else {
                binding.otpCompleteMessageBasic.text = "\u2717 Incorrect code. Try again."
            }
            binding.otpCompleteMessageBasic.visibility = View.VISIBLE
        }
    }

    private fun generateCode(section: Int) {
        val len = if (section == 1) digitCount1 else digitCount2
        val code = (1..len).map { (0..9).random() }.joinToString("")
        if (section == 1) {
            generatedCode1 = code
            binding.otpGeneratedCodeAutocomplete.text = code
            binding.otpDigitCountAutocomplete.text = "$digitCount1 digits"
        } else {
            generatedCode2 = code
            binding.otpGeneratedCodeBasic.text = code
            binding.otpDigitCountBasic.text = "$digitCount2 digits"
        }
    }

    private fun buildDigitInputs(section: Int) {
        val container = if (section == 1) binding.otpDigitsContainer1 else binding.otpDigitsContainer2
        val count = if (section == 1) digitCount1 else digitCount2
        container.removeAllViews()

        val editTexts = mutableListOf<EditText>()
        for (i in 0 until count) {
            val et = EditText(requireContext()).apply {
                layoutParams = LinearLayout.LayoutParams(48.dp(), 56.dp()).apply { marginEnd = 4.dp() }
                inputType = InputType.TYPE_CLASS_NUMBER
                filters = arrayOf(InputFilter.LengthFilter(1))
                gravity = Gravity.CENTER
                textSize = 18f
            }
            editTexts.add(et)
            container.addView(et)
        }

        // Auto-advance focus
        editTexts.forEachIndexed { index, et ->
            et.addTextChangedListener(object : TextWatcher {
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
                override fun afterTextChanged(s: Editable?) {
                    if (s?.length == 1 && index < editTexts.size - 1) {
                        editTexts[index + 1].requestFocus()
                    }
                    if (section == 1 && editTexts.all { it.text.length == 1 }) {
                        val entered = editTexts.joinToString("") { it.text.toString() }
                        if (entered == generatedCode1) {
                            binding.otpCompleteMessage.text = "\u2713 Code verified successfully!"
                        } else {
                            binding.otpCompleteMessage.text = "\u2717 Incorrect code. Try again."
                        }
                        binding.otpCompleteMessage.visibility = View.VISIBLE
                    }
                }
            })
        }
    }

    private fun getEnteredCode(section: Int): String {
        val container = if (section == 1) binding.otpDigitsContainer1 else binding.otpDigitsContainer2
        return (0 until container.childCount).mapNotNull {
            (container.getChildAt(it) as? EditText)?.text?.toString()
        }.joinToString("")
    }

    private fun updateTimerDisplay() {
        val text = "Code refreshes in ${timeLeft}s"
        binding.otpTimerAutocomplete.text = text
        binding.otpTimerBasic.text = text
    }

    private fun Int.dp(): Int = (this * resources.displayMetrics.density).toInt()

    override fun onDestroyView() {
        timerRunnable?.let { handler.removeCallbacks(it) }
        super.onDestroyView()
        _binding = null
    }
}
