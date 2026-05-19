package com.university.studentcoursemanager

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.FirebaseDatabase
import com.university.studentcoursemanager.databinding.ActivityEditCourseBinding

class EditCourseActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEditCourseBinding
    private lateinit var course: Course

    private val database = FirebaseDatabase.getInstance().reference.child("Courses")

    private val credits = arrayOf("1", "2", "3", "4")
    private val semesters = arrayOf("Spring 2025", "Summer 2025", "Fall 2025")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityEditCourseBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupSpinners()

        course = intent.getSerializableExtra("course") as Course
        fillData()

        binding.btnUpdate.setOnClickListener {
            updateCourse()
        }

        binding.btnDelete.setOnClickListener {
            confirmDelete()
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

    private fun fillData() {
        binding.etCourseName.setText(course.courseName)
        binding.etCourseCode.setText(course.courseCode)
        binding.etInstructor.setText(course.instructor)
        binding.etSchedule.setText(course.schedule)
        binding.etRoom.setText(course.room)

        val creditIndex = credits.indexOf(course.creditHours)
        if (creditIndex >= 0) binding.spinnerCredit.setSelection(creditIndex)

        val semesterIndex = semesters.indexOf(course.semester)
        if (semesterIndex >= 0) binding.spinnerSemester.setSelection(semesterIndex)
    }

    private fun updateCourse() {
        val updatedCourse = Course(
            id = course.id,
            courseName = binding.etCourseName.text.toString().trim(),
            courseCode = binding.etCourseCode.text.toString().trim(),
            instructor = binding.etInstructor.text.toString().trim(),
            creditHours = binding.spinnerCredit.selectedItem.toString(),
            schedule = binding.etSchedule.text.toString().trim(),
            room = binding.etRoom.text.toString().trim(),
            semester = binding.spinnerSemester.selectedItem.toString()
        )

        if (
            updatedCourse.courseName.isEmpty() ||
            updatedCourse.courseCode.isEmpty() ||
            updatedCourse.instructor.isEmpty()
        ) {
            Toast.makeText(this, "Required fields cannot be empty", Toast.LENGTH_SHORT).show()
            return
        }

        database.child(course.id).setValue(updatedCourse)
            .addOnSuccessListener {
                Toast.makeText(this, "Course updated successfully", Toast.LENGTH_SHORT).show()
                finish()
            }
            .addOnFailureListener {
                Toast.makeText(this, it.message, Toast.LENGTH_LONG).show()
            }
    }

    private fun confirmDelete() {
        AlertDialog.Builder(this)
            .setTitle("Delete Course")
            .setMessage("Are you sure you want to delete this course?")
            .setPositiveButton("Delete") { _, _ ->
                deleteCourse()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun deleteCourse() {
        database.child(course.id).removeValue()
            .addOnSuccessListener {
                Toast.makeText(this, "Course deleted", Toast.LENGTH_SHORT).show()
                finish()
            }
            .addOnFailureListener {
                Toast.makeText(this, it.message, Toast.LENGTH_LONG).show()
            }
    }
}