package com.university.studentcoursemanager

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.university.studentcoursemanager.databinding.ActivityCourseDetailBinding

class CourseDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCourseDetailBinding
    private lateinit var course: Course

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityCourseDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        course = intent.getSerializableExtra("course") as Course

        showDetails()

        binding.btnEdit.setOnClickListener {
            val intent = Intent(this, EditCourseActivity::class.java)
            intent.putExtra("course", course)
            startActivity(intent)
        }
    }

    private fun showDetails() {
        binding.txtCourseName.text = course.courseName

        binding.txtDetails.text = """
            Course Code: ${course.courseCode}
            
            Instructor: ${course.instructor}
            
            Credit Hours: ${course.creditHours}
            
            Schedule: ${course.schedule}
            
            Room: ${course.room}
            
            Semester: ${course.semester}
        """.trimIndent()
    }
}