package com.example.pract3_2

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.squareup.picasso.Picasso
import org.json.JSONObject

class ChannelFragment : Fragment(R.layout.fragment_channel) {
    private val apiKey = "d68c3058"
    private lateinit var adapter: MovieAdapter
    private val movies = mutableListOf<JSONObject>()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val rv = view.findViewById<RecyclerView>(R.id.recyclerView)
        val etSearch = view.findViewById<EditText>(R.id.etSearch)
        val btnSearch = view.findViewById<Button>(R.id.btnSearch)

        val btnAction = view.findViewById<Button>(R.id.btnChAction)
        val btnComedy = view.findViewById<Button>(R.id.btnChComedy)
        val btnSpace = view.findViewById<Button>(R.id.btnChSpace)

        rv.layoutManager = GridLayoutManager(requireContext(), 3)

        adapter = MovieAdapter(movies) { imdbID ->
            val fragment = MovieDetailFragment()
            val bundle = Bundle().apply { putString("imdbID", imdbID) }
            fragment.arguments = bundle
            (activity as MainActivity).switchFragment(fragment)
        }
        rv.adapter = adapter

        btnAction.setOnClickListener {
            etSearch.setText("")
            loadMovies("Action")
        }
        btnComedy.setOnClickListener {
            etSearch.setText("")
            loadMovies("Comedy")
        }
        btnSpace.setOnClickListener {
            etSearch.setText("")
            loadMovies("Space")
        }

        btnSearch.setOnClickListener {
            val query = etSearch.text.toString()
            if (query.isNotEmpty()) {
                loadMovies(query)
            } else {
                Toast.makeText(context, "Введите название фильма", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun loadMovies(query: String) {
        val url = "https://www.omdbapi.com/?apikey=$apiKey&s=$query"
        val queue = Volley.newRequestQueue(requireContext())

        queue.add(StringRequest(Request.Method.GET, url, { response ->
            try {
                val jsonObject = JSONObject(response)
                val results = jsonObject.getJSONArray("Search")
                movies.clear()
                for (i in 0 until results.length()) {
                    movies.add(results.getJSONObject(i))
                }
                adapter.notifyDataSetChanged()
            } catch (e: Exception) {
                movies.clear()
                adapter.notifyDataSetChanged()
                Toast.makeText(context, "Ничего не найдено", Toast.LENGTH_SHORT).show()
            }
        }, { error -> error.printStackTrace() }))
    }
}

class MovieAdapter(
    private val movies: List<JSONObject>,
    private val onClick: (String) -> Unit
) : RecyclerView.Adapter<MovieAdapter.VH>() {

    class VH(v: View) : RecyclerView.ViewHolder(v) {
        val img: ImageView = v.findViewById(R.id.imgMovie)
        val title: TextView = v.findViewById(R.id.tvTitle)
        val descr: TextView = v.findViewById(R.id.descr)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        return VH(LayoutInflater.from(parent.context).inflate(R.layout.item_movie, parent, false))
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val movie = movies[position]
        holder.title.text = movie.getString("Title")
        holder.descr.text = "Год: " + movie.getString("Year")

        val poster = movie.getString("Poster")
        if (poster != "N/A") {
            Picasso.get().load(poster).into(holder.img)
        } else {
            holder.img.setImageResource(R.drawable.kazan)
        }

        holder.itemView.setOnClickListener { onClick(movie.getString("imdbID")) }
    }

    override fun getItemCount() = movies.size
}
