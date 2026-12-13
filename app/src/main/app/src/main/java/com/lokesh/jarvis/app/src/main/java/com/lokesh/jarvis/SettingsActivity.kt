
package com.lokesh.jarvis

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class SettingsActivity : AppCompatActivity() {

    private lateinit var geminiKey: EditText
    private lateinit var elevenLabsKey: EditText
    private lateinit var voiceId: EditText
    private lateinit var assistantName: EditText
    private lateinit var personaPrompt: EditText

    private lateinit var geminiStatus: TextView
    private lateinit var elevenLabsStatus: TextView

    private lateinit var saveButton: Button
    private lateinit var accessibilityButton: Button
    private lateinit var backButton: Button

    private val preferencesName = "JarvisSettings"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_settings)

        initializeViews()

        loadSettings()

        updateConnectionStatus()

        saveButton.setOnClickListener {
            saveSettings()
        }

        accessibilityButton.setOnClickListener {
            openAccessibilitySettings()
        }

        backButton.setOnClickListener {
            finish()
        }
    }

    private fun initializeViews() {

        geminiKey = findViewById(R.id.geminiKey)

        elevenLabsKey =
            findViewById(R.id.elevenLabsKey)

        voiceId =
            findViewById(R.id.voiceId)

        assistantName =
            findViewById(R.id.assistantName)

        personaPrompt =
            findViewById(R.id.personaPrompt)

        geminiStatus =
            findViewById(R.id.geminiStatus)

        elevenLabsStatus =
            findViewById(R.id.elevenLabsStatus)

        saveButton =
            findViewById(R.id.saveButton)

        accessibilityButton =
            findViewById(R.id.accessibilityButton)

        backButton =
            findViewById(R.id.backButton)
    }

    private fun loadSettings() {

        val preferences = getSharedPreferences(
            preferencesName,
            MODE_PRIVATE
        )

        geminiKey.setText(
            preferences.getString("gemini_key", "")
        )

        elevenLabsKey.setText(
            preferences.getString("elevenlabs_key", "")
        )

        voiceId.setText(
            preferences.getString("voice_id", "")
        )

        assistantName.setText(
            preferences.getString(
                "assistant_name",
                "JARVIS"
            )
        )

        personaPrompt.setText(
            preferences.getString(
                "persona_prompt",
                "You are a helpful Hindi and English personal AI assistant."
            )
        )
    }

    private fun saveSettings() {

        val gemini = geminiKey.text.toString().trim()

        val eleven = elevenLabsKey.text.toString().trim()

        val voice = voiceId.text.toString().trim()

        val name = assistantName.text.toString().trim()

        val persona = personaPrompt.text.toString().trim()

        if (name.isEmpty()) {

            assistantName.error =
                "Assistant name is required"

            return
        }

        val preferences = getSharedPreferences(
            preferencesName,
            MODE_PRIVATE
        )

        val saved = preferences.edit()
            .putString("gemini_key", gemini)
            .putString("elevenlabs_key", eleven)
            .putString("voice_id", voice)
            .putString("assistant_name", name)
            .putString("persona_prompt", persona)
            .commit()

        if (saved) {

            updateConnectionStatus()

            Toast.makeText(
                this,
                "Settings saved successfully!",
                Toast.LENGTH_SHORT
            ).show()

        } else {

            Toast.makeText(
                this,
                "Could not save settings.",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    private fun updateConnectionStatus() {

        val gemini = geminiKey.text.toString().trim()

        val eleven = elevenLabsKey.text.toString().trim()

        if (gemini.isNotEmpty()) {

            geminiStatus.text =
                "● API key saved - Connection not tested"

        } else {

            geminiStatus.text =
                "● API key not configured"
        }

        if (
            eleven.isNotEmpty() &&
            voiceId.text.toString().trim().isNotEmpty()
        ) {

            elevenLabsStatus.text =
                "● Credentials saved - Connection not tested"

        } else {

            elevenLabsStatus.text =
                "● Optional voice not configured"
        }
    }

    private fun openAccessibilitySettings() {

        try {

            val intent = Intent(
                Settings.ACTION_ACCESSIBILITY_SETTINGS
            )

            startActivity(intent)

        } catch (exception: Exception) {

            Toast.makeText(
                this,
                "Unable to open Accessibility Settings.",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    override fun onResume() {
        super.onResume()
        updateConnectionStatus()
    }
}
