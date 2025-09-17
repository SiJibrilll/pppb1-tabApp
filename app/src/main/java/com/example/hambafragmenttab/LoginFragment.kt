package com.example.hambafragmenttab

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.hambafragmenttab.R

class LoginFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_login, container, false)

        val usernameEditText = view.findViewById<EditText>(R.id.usernameEditText)
        val passwordEditText = view.findViewById<EditText>(R.id.passwordEditText)
        val rememberMeTextView = view.findViewById<TextView>(R.id.rememberMeTextView)
        val forgotPasswordTextView = view.findViewById<TextView>(R.id.forgotPasswordTextView)
        val loginButton = view.findViewById<Button>(R.id.loginButton)
        val registerLink = view.findViewById<TextView>(R.id.registerLink)

        loginButton.setOnClickListener {
            // Handle login button click
        }

        registerLink.setOnClickListener {
            // Switch to register tab
        }

        forgotPasswordTextView.setOnClickListener {
            // Handle forgot password
        }

        return view
    }
}