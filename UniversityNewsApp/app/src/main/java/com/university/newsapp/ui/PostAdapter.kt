package com.university.newsapp.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.university.newsapp.databinding.PostItemBinding
import com.university.newsapp.model.Post

class PostAdapter(
    private var postList: ArrayList<Post>,
    private val onReadMoreClick: (Post) -> Unit
) : RecyclerView.Adapter<PostAdapter.PostViewHolder>() {

    class PostViewHolder(
        val binding: PostItemBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PostViewHolder {

        val binding = PostItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return PostViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: PostViewHolder,
        position: Int
    ) {

        val post = postList[position]

        holder.binding.txtPostTitle.text = post.title
        holder.binding.txtPostBody.text = post.body

        holder.binding.btnReadMore.setOnClickListener {
            onReadMoreClick(post)
        }
    }

    override fun getItemCount(): Int {
        return postList.size
    }

    fun updateList(newList: ArrayList<Post>) {
        postList = newList
        notifyDataSetChanged()
    }
}