package com.university.newsapp.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.university.newsapp.databinding.UserItemBinding
import com.university.newsapp.model.User

class UserAdapter(
    private var userList: ArrayList<User>,
    private val onUserClick: (User) -> Unit
) : RecyclerView.Adapter<UserAdapter.UserViewHolder>() {

    class UserViewHolder(
        val binding: UserItemBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): UserViewHolder {

        val binding = UserItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return UserViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: UserViewHolder,
        position: Int
    ) {

        val user = userList[position]

        holder.binding.txtName.text = user.name
        holder.binding.txtEmail.text = user.email

        holder.binding.txtAvatar.text =
            user.name.first().uppercase()

        holder.binding.root.setOnClickListener {
            onUserClick(user)
        }
    }

    override fun getItemCount(): Int {
        return userList.size
    }

    fun updateList(newList: ArrayList<User>) {
        userList = newList
        notifyDataSetChanged()
    }
}