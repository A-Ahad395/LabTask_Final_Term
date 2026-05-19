package com.university.usersettings

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.university.usersettings.databinding.ActivitySettingsViewerBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class SettingsViewerActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySettingsViewerBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivitySettingsViewerBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        showSavedSettings()

        binding.btnEdit.setOnClickListener {
            finish()
        }
    }

    private fun showSavedSettings() {
        val prefs = getSharedPreferences("AppSettings", MODE_PRIVATE)

        if (!prefs.contains("KEY_LAST_SAVED")) {
            binding.txtSavedSettings.text =
                "No settings saved. Go back and save your preferences."
            return
        }

        val theme = prefs.getString("KEY_THEME", "light")
        val notifications = prefs.getBoolean("KEY_NOTIFICATIONS", true)
        val language = prefs.getString("KEY_LANGUAGE", "English")
        val fontSize = prefs.getInt("KEY_FONT_SIZE", 16)
        val lastSaved = prefs.getLong("KEY_LAST_SAVED", 0)

        val dateText = SimpleDateFormat(
            "dd MMM yyyy, hh:mm a",
            Locale.getDefault()
        ).format(Date(lastSaved))

        binding.txtSavedSettings.text = """
            Theme: $theme
            
            Notifications: ${if (notifications) "Enabled" else "Disabled"}
            
            Language: $language
            
            Font Size: ${fontSize}sp
            
            Last Saved: $dateText
        """.trimIndent()
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}