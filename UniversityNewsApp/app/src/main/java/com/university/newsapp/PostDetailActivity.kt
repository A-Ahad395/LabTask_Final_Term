package com.university.newsapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.university.newsapp.databinding.ActivityPostDetailBinding
import com.university.newsapp.model.Post
import com.university.newsapp.repository.PostRepository
import kotlinx.coroutines.launch

class PostDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPostDetailBinding
    private val repository = PostRepository()

    private var userId: Int = 0
    private var postId: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityPostDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        postId = intent.getIntExtra("postId", 0)

        loadPostDetails()

        binding.btnAuthor.setOnClickListener {
            val intent = Intent(this, UserProfileActivity::class.java)
            intent.putExtra("userId", userId)
            startActivity(intent)
        }
    }

    private fun loadPostDetails() {
        binding.progressBar.visibility = View.VISIBLE

        lifecycleScope.launch {
            try {
                val post = repository.getPostById(postId)
                val comments = repository.getCommentsByPost(postId)

                userId = post.userId
                showPost(post)

                binding.commentsContainer.removeAllViews()

                for (comment in comments) {
                    val textView = TextView(this@PostDetailActivity)
                    textView.text = """
                        ${comment.name}
                        ${comment.email}
                        
                        ${comment.body}
                    """.trimIndent()
                    textView.textSize = 16f
                    textView.setPadding(0, 16, 0, 16)
                    binding.commentsContainer.addView(textView)
                }

                binding.progressBar.visibility = View.GONE

            } catch (e: Exception) {
                binding.progressBar.visibility = View.GONE
                binding.txtPostTitle.text = "Error: ${e.message}"
            }
        }
    }

    private fun showPost(post: Post) {
        binding.txtPostTitle.text = post.title
        binding.txtPostBody.text = post.body
        binding.btnAuthor.text = "View Author Profile"
    }
}