package com.example.pract3_2

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.squareup.picasso.Picasso
import org.json.JSONObject

class MovieDetailFragment : Fragment(R.layout.fragment_movie_detail) {
    private val apiKey = "d68c3058"

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val imdbID = arguments?.getString("imdbID") ?: return
        val img = view.findViewById<ImageView>(R.id.imgDetailPoster)
        val title = view.findViewById<TextView>(R.id.tvDetailTitle)
        val year = view.findViewById<TextView>(R.id.tvDetailYear)
        val plot = view.findViewById<TextView>(R.id.tvDetailPlot)

        val url = "https://www.omdbapi.com/?apikey=$apiKey&i=$imdbID"
        val queue = Volley.newRequestQueue(requireContext())

        queue.add(StringRequest(Request.Method.GET, url, { response ->
            val json = JSONObject(response)
            title.text = json.getString("Title")
            year.text = "Год: " + json.getString("Year")
            plot.text = json.getString("Plot")

            val poster = json.getString("Poster")
            if (poster != "N/A") {
                Picasso.get().load(poster).into(img)
            } else {
                img.setImageResource(R.drawable.kazan)
            }
        }, { error -> error.printStackTrace() }))
    }
}