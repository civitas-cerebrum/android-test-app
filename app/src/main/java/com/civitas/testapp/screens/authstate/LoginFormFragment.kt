package com.civitas.testapp.screens.authstate

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.text.InputType
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.civitas.testapp.databinding.FragmentLoginFormBinding

class LoginFormFragment : Fragment() {
    private var _binding: FragmentLoginFormBinding? = null
    private val binding get() = _binding!!
    private val handler = Handler(Looper.getMainLooper())
    private var loginTimer: Runnable? = null
    private var isPasswordVisible = false

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentLoginFormBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.loginShowPassword.setOnClickListener {
            isPasswordVisible = !isPasswordVisible
            binding.loginPassword.inputType = if (isPasswordVisible)
                InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
            else
                InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
            binding.loginPassword.setSelection(binding.loginPassword.text?.length ?: 0)
            binding.loginShowPassword.text = if (isPasswordVisible) "Hide" else "Show"
        }

        binding.loginSubmit.setOnClickListener { onSubmit() }
    }

    private fun onSubmit() {
        // Clear errors
        binding.loginUsernameError.visibility = View.GONE
        binding.loginPasswordError.visibility = View.GONE
        binding.loginError.visibility = View.GONE

        val username = binding.loginUsername.text?.toString() ?: ""
        val password = binding.loginPassword.text?.toString() ?: ""
        var valid = true

        if (username.isBlank()) {
            binding.loginUsernameError.text = "Username is required"
            binding.loginUsernameError.visibility = View.VISIBLE
            valid = false
        }
        if (password.isBlank()) {
            binding.loginPasswordError.text = "Password is required"
            binding.loginPasswordError.visibility = View.VISIBLE
            valid = false
        } else if (password.length < 6) {
            binding.loginPasswordError.text = "Password must be at least 6 characters"
            binding.loginPasswordError.visibility = View.VISIBLE
            valid = false
        }

        if (!valid) return

        // Simulate loading
        binding.loginSubmit.isEnabled = false
        binding.loginLoading.visibility = View.VISIBLE

        loginTimer = Runnable {
            binding.loginLoading.visibility = View.GONE
            binding.loginSubmit.isEnabled = true

            if (username == "admin" && password == "password123") {
                binding.loginFormContainer.visibility = View.GONE
                binding.loginSuccess.text = "Login successful! Welcome, $username."
                binding.loginSuccess.visibility = View.VISIBLE
            } else {
                binding.loginError.text = "Invalid username or password"
                binding.loginError.visibility = View.VISIBLE
            }
        }
        handler.postDelayed(loginTimer!!, 1500)
    }

    override fun onDestroyView() {
        loginTimer?.let { handler.removeCallbacks(it) }
        super.onDestroyView()
        _binding = null
    }
}
