package com.university.studentcoursemanager

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.firebase.database.*
import com.university.studentcoursemanager.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: CourseAdapter

    private val database = FirebaseDatabase.getInstance().reference.child("Courses")

    private val courseList = ArrayList<Course>()
    private val filteredList = ArrayList<Course>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        loadCourses()
        setupSearch()

        binding.btnAdd.setOnClickListener {
            startActivity(
                Intent(this, AddCourseActivity::class.java)
            )
        }
    }

    private fun setupRecyclerView() {

        adapter = CourseAdapter(
            filteredList,

            onEditClick = { course ->

                val intent = Intent(this, EditCourseActivity::class.java)
                intent.putExtra("course", course)
                startActivity(intent)
            },

            onDeleteClick = { course ->
                deleteCourse(course)
            },

            onItemClick = { course ->

                val intent = Intent(this, CourseDetailActivity::class.java)
                intent.putExtra("course", course)
                startActivity(intent)
            }
        )

        binding.recyclerCourses.layoutManager =
            LinearLayoutManager(this)

        binding.recyclerCourses.adapter = adapter
    }

    private fun loadCourses() {

        database.addValueEventListener(object : ValueEventListener {

            override fun onDataChange(snapshot: DataSnapshot) {

                courseList.clear()

                for (data in snapshot.children) {

                    val course = data.getValue(Course::class.java)

                    if (course != null) {
                        courseList.add(course)
                    }
                }

                filteredList.clear()
                filteredList.addAll(courseList)

                adapter.notifyDataSetChanged()

                binding.txtEmpty.visibility =
                    if (courseList.isEmpty())
                        android.view.View.VISIBLE
                    else
                        android.view.View.GONE
            }

            override fun onCancelled(error: DatabaseError) {

                Toast.makeText(
                    this@MainActivity,
                    error.message,
                    Toast.LENGTH_LONG
                ).show()
            }
        })
    }

    private fun setupSearch() {

        binding.etSearch.addTextChangedListener(object : TextWatcher {

            override fun beforeTextChanged(
                s: CharSequence?,
                start: Int,
                count: Int,
                after: Int
            ) {}

            override fun onTextChanged(
                s: CharSequence?,
                start: Int,
                before: Int,
                count: Int
            ) {

                filterCourses(s.toString())
            }

            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun filterCourses(query: String) {

        filteredList.clear()

        for (course in courseList) {

            if (
                course.courseName.contains(query, true) ||
                course.courseCode.contains(query, true)
            ) {

                filteredList.add(course)
            }
        }

        adapter.notifyDataSetChanged()
    }

    private fun deleteCourse(course: Course) {

        database.child(course.id)
            .removeValue()
            .addOnSuccessListener {

                Toast.makeText(
                    this,
                    "Course deleted",
                    Toast.LENGTH_SHORT
                ).show()
            }
            .addOnFailureListener {

                Toast.makeText(
                    this,
                    it.message,
                    Toast.LENGTH_LONG
                ).show()
            }
    }
}