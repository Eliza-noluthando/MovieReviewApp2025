package com.example.moviereviewsapp

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import kotlinx.android.synthetic.main.activity_main.* // if using synthetic; otherwise use findViewById

class MainActivity : AppCompatActivity() {

    // parallel mutable lists to store movie data
    private val titles = mutableListOf("The Godfather", "The Dark Knight", "Pulp Fiction")
    private val directors = mutableListOf("Francis Ford Coppola", "Christopher Nolan", "Quentin Tarantino")
    private val ratings = mutableListOf(5, 5, 4)
    private val comments = mutableListOf(
        "A masterpiece of cinema.",
        "Dark and thrilling.",
        "Quirky and captivating."
    )

    private lateinit var previewAdapter: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // prepare preview list (title - rating)
        setupPreviewList()
        updateAverageText()

        addMovieBtn.setOnClickListener {
            showAddMovieDialog()
        }

        viewReviewsBtn.setOnClickListener {
            // Pass current data to DetailedActivity via Intent extras
            val intent = Intent(this, DetailedActivity::class.java)
            intent.putStringArrayListExtra("titles", ArrayList(titles))
            intent.putStringArrayListExtra("directors", ArrayList(directors))
            intent.putIntegerArrayListExtra("ratings", ArrayList(ratings))
            intent.putStringArrayListExtra("comments", ArrayList(comments))
            startActivity(intent)
        }

        previewListView.setOnItemClickListener { _, _, position, _ ->
            // quick info when clicking an item on main screen
            val msg = "${titles[position]} — Directed by ${directors[position]}\nRating: ${ratings[position]}\n${comments[position]}"
            Toast.makeText(this, msg, Toast.LENGTH_LONG).show()
        }
    }

    private fun setupPreviewList() {
        val previewList = titles.mapIndexed { i, t -> "$t — ${ratings[i]}/5" }
        previewAdapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, previewList.toMutableList())
        previewListView.adapter = previewAdapter
    }

    private fun refreshPreview() {
        previewAdapter.clear()
        previewAdapter.addAll(titles.mapIndexed { i, t -> "$t — ${ratings[i]}/5" })
        previewAdapter.notifyDataSetChanged()
    }

    private fun updateAverageText() {
        val avg = if (ratings.isNotEmpty()) ratings.average() else 0.0
        averageText.text = "Average Rating: %.1f".format(avg)
    }

    private fun showAddMovieDialog() {
        // Build a dialog with inputs for title, director, rating, comment
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Add Movie")

        val container = layoutInflater.inflate(R.layout.dialog_add_movie, null)
        val titleInput = container.findViewById<EditText>(R.id.inputTitle)
        val directorInput = container.findViewById<EditText>(R.id.inputDirector)
        val ratingInput = container.findViewById<EditText>(R.id.inputRating)
        val commentInput = container.findViewById<EditText>(R.id.inputComment)

        builder.setView(container)
        builder.setPositiveButton("Add") { _, _ ->
            val title = titleInput.text.toString().trim()
            val director = directorInput.text.toString().trim()
            val ratingTxt = ratingInput.text.toString().trim()
            val comment = commentInput.text.toString().trim()

            if (title.isEmpty() || director.isEmpty() || ratingTxt.isEmpty()) {
                Toast.makeText(this, "Please fill title, director and rating.", Toast.LENGTH_SHORT).show()
                return@setPositiveButton
            }

            val rating = ratingTxt.toIntOrNull()
            if (rating == null || rating !in 1..5) {
                Toast.makeText(this, "Rating must be number 1-5.", Toast.LENGTH_SHORT).show()
                return@setPositiveButton
            }

            // add to lists
            titles.add(title)
            directors.add(director)
            ratings.add(rating)
            comments.add(if (comment.isEmpty()) "No comment." else comment)

            refreshPreview()
            updateAverageText()
            Toast.makeText(this, "Movie added.", Toast.LENGTH_SHORT).show()
        }
        builder.setNegativeButton("Cancel", null)
        builder.show()
    }
}