package com.university.usersettings

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.university.usersettings.databinding.ActivityProfileBinding

class ProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProfileBinding

    private val departments = arrayOf(
        "CSE",
        "EEE",
        "BBA",
        "English",
        "Law"
    )

    private val years = arrayOf(
        "1st Year",
        "2nd Year",
        "3rd Year",
        "4th Year"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        setupSpinners()
        loadProfile()

        binding.btnSaveProfile.setOnClickListener {
            saveProfile()
        }
    }

    private fun setupSpinners() {

        val deptAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            departments
        )

        deptAdapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        binding.spinnerDepartment.adapter = deptAdapter

        val yearAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            years
        )

        yearAdapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        binding.spinnerYear.adapter = yearAdapter
    }

    private fun saveProfile() {

        val studentId = binding.etStudentId.text.toString()
        val fullName = binding.etFullName.text.toString()
        val department = binding.spinnerDepartment.selectedItem.toString()
        val year = binding.spinnerYear.selectedItem.toString()
        val email = binding.etEmail.text.toString()

        val prefs = getSharedPreferences("ProfilePrefs", MODE_PRIVATE)

        prefs.edit()
            .putString("KEY_STUDENT_ID", studentId)
            .putString("KEY_STUDENT_NAME", fullName)
            .putString("KEY_DEPARTMENT", department)
            .putString("KEY_YEAR", year)
            .putString("KEY_EMAIL", email)
            .apply()

        binding.txtWelcome.text = "Welcome back, $fullName!"

        Toast.makeText(
            this,
            "Profile saved successfully",
            Toast.LENGTH_SHORT
        ).show()
    }

    private fun loadProfile() {

        val prefs = getSharedPreferences("ProfilePrefs", MODE_PRIVATE)

        val studentId = prefs.getString("KEY_STUDENT_ID", "")
        val fullName = prefs.getString("KEY_STUDENT_NAME", "")
        val department = prefs.getString("KEY_DEPARTMENT", "CSE")
        val year = prefs.getString("KEY_YEAR", "1st Year")
        val email = prefs.getString("KEY_EMAIL", "")

        binding.etStudentId.setText(studentId)
        binding.etFullName.setText(fullName)
        binding.etEmail.setText(email)

        binding.txtWelcome.text = "Welcome back, $fullName!"

        val deptIndex = departments.indexOf(department)
        if (deptIndex >= 0) {
            binding.spinnerDepartment.setSelection(deptIndex)
        }

        val yearIndex = years.indexOf(year)
        if (yearIndex >= 0) {
            binding.spinnerYear.setSelection(yearIndex)
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}