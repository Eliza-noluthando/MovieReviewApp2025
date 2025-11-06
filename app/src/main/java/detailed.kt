package com.example.moviereviewsapp

import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import kotlinx.android.synthetic.main.activity_detailed.*

class DetailedActivity : AppCompatActivity() {

    private val titles = mutableListOf<String>()
    private val directors = mutableListOf<String>()
    private val ratings = mutableListOf<Int>()
    private val comments = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detailed)

        // read data from intent extras
        intent.getStringArrayListExtra("titles")?.let { titles.addAll(it) }
        intent.getStringArrayListExtra("directors")?.let { directors.addAll(it) }
        intent.getIntegerArrayListExtra("ratings")?.let { ratings.addAll(it) }
        intent.getStringArrayListExtra("comments")?.let { comments.addAll(it) }

        // prepare display strings with all details
        val detailedList = titles.mapIndexed { i, t ->
            val d = directors.getOrNull(i) ?: "-"
            val r = ratings.getOrNull(i)?.toString() ?: "-"
            val c = comments.getOrNull(i) ?: "-"
            "Title: $t\nDirector: $d\nRating: $r/5\nComment: $c"
        }

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, detailedList)
        detailedListView.adapter = adapter

        backButton.setOnClickListener { finish() }
    }
}