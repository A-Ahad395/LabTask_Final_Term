package com.university.newsapp

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.university.newsapp.databinding.ActivityMainBinding
import com.university.newsapp.model.Post
import com.university.newsapp.repository.PostRepository
import com.university.newsapp.ui.PostAdapter
import kotlinx.coroutines.launch
import androidx.lifecycle.lifecycleScope

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: PostAdapter

    private val repository = PostRepository()
    private val postList = ArrayList<Post>()
    private val filteredList = ArrayList<Post>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupSearch()
        loadPosts()
        binding.btnUsers.setOnClickListener {
            startActivity(Intent(this, UsersActivity::class.java))
        }

        binding.btnPosts.setOnClickListener {
            loadPosts()
        }

        binding.btnRetry.setOnClickListener {
            loadPosts()
        }
    }

    private fun setupRecyclerView() {
        adapter = PostAdapter(filteredList) { post ->
            val intent = Intent(this, PostDetailActivity::class.java)
            intent.putExtra("postId", post.id)
            startActivity(intent)
        }

        binding.recyclerPosts.layoutManager = LinearLayoutManager(this)
        binding.recyclerPosts.adapter = adapter
    }

    private fun loadPosts() {
        showLoading()

        lifecycleScope.launch {
            try {
                val posts = repository.getAllPosts()

                postList.clear()
                postList.addAll(posts)

                filteredList.clear()
                filteredList.addAll(posts)

                adapter.updateList(filteredList)

                showSuccess()

            } catch (e: Exception) {
                showError(e.message ?: "Something went wrong")
            }
        }
    }

    private fun setupSearch() {
        binding.etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                filterPosts(s.toString())
            }

            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun filterPosts(query: String) {
        filteredList.clear()

        for (post in postList) {
            if (post.title.contains(query, ignoreCase = true)) {
                filteredList.add(post)
            }
        }

        adapter.updateList(filteredList)
    }

    private fun showLoading() {
        binding.progressBar.visibility = View.VISIBLE
        binding.recyclerPosts.visibility = View.GONE
        binding.txtError.visibility = View.GONE
        binding.btnRetry.visibility = View.GONE
    }

    private fun showSuccess() {
        binding.progressBar.visibility = View.GONE
        binding.recyclerPosts.visibility = View.VISIBLE
        binding.txtError.visibility = View.GONE
        binding.btnRetry.visibility = View.GONE
    }

    private fun showError(message: String) {
        binding.progressBar.visibility = View.GONE
        binding.recyclerPosts.visibility = View.GONE
        binding.txtError.visibility = View.VISIBLE
        binding.btnRetry.visibility = View.VISIBLE
        binding.txtError.text = message

        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }
}