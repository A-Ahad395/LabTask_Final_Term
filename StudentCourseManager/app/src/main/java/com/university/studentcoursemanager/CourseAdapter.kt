package com.university.studentcoursemanager

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.university.studentcoursemanager.databinding.CourseItemBinding

class CourseAdapter(
    private var courseList: ArrayList<Course>,
    private val onEditClick: (Course) -> Unit,
    private val onDeleteClick: (Course) -> Unit,
    private val onItemClick: (Course) -> Unit
) : RecyclerView.Adapter<CourseAdapter.CourseViewHolder>() {

    class CourseViewHolder(val binding: CourseItemBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CourseViewHolder {
        val binding = CourseItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CourseViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CourseViewHolder, position: Int) {
        val course = courseList[position]

        holder.binding.txtCourseName.text = course.courseName
        holder.binding.txtCourseCode.text = course.courseCode
        holder.binding.txtInstructor.text = "Instructor: ${course.instructor}"
        holder.binding.txtCredit.text = "Credits: ${course.creditHours}"
        holder.binding.txtSchedule.text = "Schedule: ${course.schedule}"

        holder.binding.btnEdit.setOnClickListener {
            onEditClick(course)
        }

        holder.binding.btnDelete.setOnClickListener {
            onDeleteClick(course)
        }

        holder.binding.root.setOnClickListener {
            onItemClick(course)
        }
    }

    override fun getItemCount(): Int {
        return courseList.size
    }

    fun updateList(newList: ArrayList<Course>) {
        courseList = newList
        notifyDataSetChanged()
    }
}