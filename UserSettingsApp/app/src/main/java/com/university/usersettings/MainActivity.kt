package com.university.usersettings

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.university.usersettings.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val languages = arrayOf("English", "Bangla", "Arabic", "French")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupSpinner()
        setupSeekBar()
        setupButtons()
    }

    override fun onResume() {
        super.onResume()
        restoreSettings()
    }

    private fun setupSpinner() {
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            languages
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerLanguage.adapter = adapter
    }

    private fun setupSeekBar() {
        binding.seekBarFont.setOnSeekBarChangeListener(
            object : android.widget.SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(
                    seekBar: android.widget.SeekBar?,
                    progress: Int,
                    fromUser: Boolean
                ) {
                    val fontSize = progress + 12
                    binding.txtFontSize.text = "Font Size: ${fontSize}sp"
                }

                override fun onStartTrackingTouch(seekBar: android.widget.SeekBar?) {}

                override fun onStopTrackingTouch(seekBar: android.widget.SeekBar?) {}
            }
        )
    }

    private fun setupButtons() {
        binding.btnSave.setOnClickListener {
            saveSettings()
        }

        binding.btnReset.setOnClickListener {
            resetSettings()
        }

        binding.btnView.setOnClickListener {
            startActivity(Intent(this, SettingsViewerActivity::class.java))
        }

        binding.btnProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
    }

    private fun saveSettings() {
        val selectedTheme = when (binding.radioGroupTheme.checkedRadioButtonId) {
            R.id.rbDark -> "dark"
            R.id.rbSystem -> "system"
            else -> "light"
        }

        val fontSize = binding.seekBarFont.progress + 12
        val selectedLanguage = binding.spinnerLanguage.selectedItem.toString()

        val prefs = getSharedPreferences("AppSettings", MODE_PRIVATE)

        prefs.edit()
            .putString("KEY_THEME", selectedTheme)
            .putBoolean("KEY_NOTIFICATIONS", binding.switchNotif.isChecked)
            .putString("KEY_LANGUAGE", selectedLanguage)
            .putInt("KEY_FONT_SIZE", fontSize)
            .putLong("KEY_LAST_SAVED", System.currentTimeMillis())
            .apply()

        Toast.makeText(this, "Settings saved successfully", Toast.LENGTH_SHORT).show()
    }

    private fun restoreSettings() {
        val prefs = getSharedPreferences("AppSettings", MODE_PRIVATE)

        when (prefs.getString("KEY_THEME", "light")) {
            "dark" -> binding.rbDark.isChecked = true
            "system" -> binding.rbSystem.isChecked = true
            else -> binding.rbLight.isChecked = true
        }

        binding.switchNotif.isChecked =
            prefs.getBoolean("KEY_NOTIFICATIONS", true)

        val fontSize = prefs.getInt("KEY_FONT_SIZE", 16)
        binding.seekBarFont.progress = fontSize - 12
        binding.txtFontSize.text = "Font Size: ${fontSize}sp"

        val language = prefs.getString("KEY_LANGUAGE", "English")
        val index = languages.indexOf(language)
        if (index >= 0) {
            binding.spinnerLanguage.setSelection(index)
        }
    }

    private fun resetSettings() {
        val prefs = getSharedPreferences("AppSettings", MODE_PRIVATE)
        prefs.edit().clear().apply()

        binding.rbLight.isChecked = true
        binding.switchNotif.isChecked = true
        binding.spinnerLanguage.setSelection(0)
        binding.seekBarFont.progress = 4
        binding.txtFontSize.text = "Font Size: 16sp"

        Toast.makeText(this, "Settings reset to default", Toast.LENGTH_SHORT).show()
    }
}