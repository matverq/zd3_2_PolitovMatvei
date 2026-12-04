package com.example.pract3_2

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment

class SignInFragment : Fragment(R.layout.fragment_sign_in) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val email = view.findViewById<EditText>(R.id.email)
        val password = view.findViewById<EditText>(R.id.password)
        val btnLogin = view.findViewById<Button>(R.id.login)

        btnLogin.setOnClickListener {
            if (email.text.toString().isNotEmpty() && password.text.toString().isNotEmpty()) {
                (activity as MainActivity).switchFragment(ChannelFragment())
            } else {
                val alert = AlertDialog.Builder(requireContext())
                    .setTitle("Error")
                    .setMessage("У вас есть пустые поля")
                    .setPositiveButton("Ok", null)
                    .create()
                alert.show()
            }
        }
    }
}
