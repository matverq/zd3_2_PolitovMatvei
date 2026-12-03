package com.example.pract3_2

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment

class MenuFragment : Fragment(R.layout.fragment_menu) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val btnAction = view.findViewById<Button>(R.id.btnAction)
        val btnComedy = view.findViewById<Button>(R.id.btnComedy)
        val btnSciFi = view.findViewById<Button>(R.id.btnSciFi)

        btnAction.setOnClickListener { openChannel("Action") }
        btnComedy.setOnClickListener { openChannel("Comedy") }
        btnSciFi.setOnClickListener { openChannel("Space") }
    }

    private fun openChannel(genre: String) {
        val fragment = ChannelFragment()
        val bundle = Bundle().apply { putString("genre", genre) }
        fragment.arguments = bundle
        (activity as MainActivity).switchFragment(fragment)
    }
}