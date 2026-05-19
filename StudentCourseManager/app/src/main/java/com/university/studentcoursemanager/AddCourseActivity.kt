package com.university.studentcoursemanager

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.FirebaseDatabase
import com.university.studentcoursemanager.databinding.ActivityAddCourseBinding

class AddCourseActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddCourseBinding

    private val database = FirebaseDatabase.getInstance().reference.child("Courses")

    private val credits = arrayOf("1", "2", "3", "4")
    private val semesters = arrayOf("Spring 2025", "Summer 2025", "Fall 2025")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityAddCourseBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupSpinners()

        binding.btnSave.setOnClickListener {
            saveCourse()
        }

        binding.btnCancel.setOnClickListener {
            finish()
        }
    }

    private fun setupSpinners() {
        binding.spinnerCredit.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            credits
        )

        binding.spinnerSemester.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            semesters
        )
    }

    private fun saveCourse() {
        val courseName = binding.etCourseName.text.toString().trim()
        val courseCode = binding.etCourseCode.text.toString().trim()
        val instructor = binding.etInstructor.text.toString().trim()
        val creditHours = binding.spinnerCredit.selectedItem.toString()
        val schedule = binding.etSchedule.text.toString().trim()
        val room = binding.etRoom.text.toString().trim()
        val semester = binding.spinnerSemester.selectedItem.toString()

        if (courseName.isEmpty() || courseCode.isEmpty() || instructor.isEmpty()) {
            Toast.makeText(this, "Required fields cannot be empty", Toast.LENGTH_SHORT).show()
            return
        }

        binding.progressBar.visibility = View.VISIBLE

        val courseId = database.push().key ?: return

        val course = Course(
            id = courseId,
            courseName = courseName,
            courseCode = courseCode,
            instructor = instructor,
            creditHours = creditHours,
            schedule = schedule,
            room = room,
            semester = semester
        )

        database.child(courseId).setValue(course)
            .addOnSuccessListener {
                binding.progressBar.visibility = View.GONE
                Toast.makeText(this, "Course added successfully", Toast.LENGTH_SHORT).show()
                finish()
            }
            .addOnFailureListener {
                binding.progressBar.visibility = View.GONE
                Toast.makeText(this, it.message, Toast.LENGTH_LONG).show()
            }
    }
}