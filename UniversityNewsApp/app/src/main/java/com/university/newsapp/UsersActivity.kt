package com.university.newsapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.university.newsapp.databinding.ActivityUsersBinding
import com.university.newsapp.model.User
import com.university.newsapp.repository.PostRepository
import com.university.newsapp.ui.UserAdapter
import kotlinx.coroutines.launch

class UsersActivity : AppCompatActivity() {

    private lateinit var binding: ActivityUsersBinding
    private lateinit var adapter: UserAdapter

    private val repository = PostRepository()
    private val userList = ArrayList<User>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityUsersBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        loadUsers()
    }

    private fun setupRecyclerView() {

        adapter = UserAdapter(userList) { user ->

            val intent = Intent(this, UserProfileActivity::class.java)
            intent.putExtra("userId", user.id)
            startActivity(intent)
        }

        binding.recyclerUsers.layoutManager =
            LinearLayoutManager(this)

        binding.recyclerUsers.adapter = adapter
    }

    private fun loadUsers() {

        binding.progressBar.visibility = View.VISIBLE

        lifecycleScope.launch {

            try {

                val users = repository.getAllUsers()

                userList.clear()
                userList.addAll(users)

                adapter.updateList(userList)

                binding.progressBar.visibility = View.GONE

            } catch (e: Exception) {

                binding.progressBar.visibility = View.GONE

                binding.txtTitle.text =
                    "Error: ${e.message}"
            }
        }
    }
}