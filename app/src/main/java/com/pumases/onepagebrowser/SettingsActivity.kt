package com.pumases.onepagebrowser

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class SettingsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        val urlInput = findViewById<EditText>(R.id.urlInput)
        val intervalInput = findViewById<EditText>(R.id.intervalInput)
        val autoBootCheck = findViewById<CheckBox>(R.id.autoBootCheck)
        val saveBtn = findViewById<Button>(R.id.saveBtn)
        val exitBtn = findViewById<Button>(R.id.exitBtn)

        urlInput.setText(Prefs.getUrl(this))
        intervalInput.setText(Prefs.getInterval(this).toString())
        autoBootCheck.isChecked = Prefs.isAutoBootEnabled(this)

        saveBtn.setOnClickListener {
            val newUrl = urlInput.text.toString().trim()
            val interval = intervalInput.text.toString().toLongOrNull() ?: 5L
            Prefs.setUrl(this, newUrl)
            Prefs.setInterval(this, interval)
            Prefs.setAutoBootEnabled(this, autoBootCheck.isChecked)
            Toast.makeText(this, "Saved!", Toast.LENGTH_SHORT).show()
            finish()
        }

        exitBtn.setOnClickListener {
            finishAffinity()
        }
    }
}

