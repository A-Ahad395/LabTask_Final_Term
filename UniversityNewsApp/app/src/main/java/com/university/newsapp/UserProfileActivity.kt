package com.university.newsapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.university.newsapp.databinding.ActivityUserProfileBinding
import com.university.newsapp.repository.PostRepository
import kotlinx.coroutines.launch

class UserProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityUserProfileBinding
    private val repository = PostRepository()

    private var userId: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityUserProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        userId = intent.getIntExtra("userId", 0)

        loadUserProfile()
    }

    private fun loadUserProfile() {
        binding.progressBar.visibility = View.VISIBLE

        lifecycleScope.launch {
            try {
                val user = repository.getUserById(userId)
                val posts = repository.getPostsByUser(userId)

                binding.txtAvatar.text = user.name.first().uppercase()

                binding.txtUserInfo.text = """
                    Name: ${user.name}
                    
                    Username: @${user.username}
                    
                    Email: ${user.email}
                    
                    Phone: ${user.phone}
                    
                    Website: ${user.website}
                    
                    Company: ${user.company.name}
                    
                    Catchphrase: ${user.company.catchPhrase}
                """.trimIndent()

                binding.postsContainer.removeAllViews()

                for (post in posts) {
                    val textView = TextView(this@UserProfileActivity)
                    textView.text = post.title
                    textView.textSize = 18f
                    textView.setPadding(0, 16, 0, 16)

                    textView.setOnClickListener {
                        val intent = Intent(this@UserProfileActivity, PostDetailActivity::class.java)
                        intent.putExtra("postId", post.id)
                        startActivity(intent)
                    }

                    binding.postsContainer.addView(textView)
                }

                binding.progressBar.visibility = View.GONE

            } catch (e: Exception) {
                binding.progressBar.visibility = View.GONE
                binding.txtUserInfo.text = "Error: ${e.message}"
            }
        }
    }
}