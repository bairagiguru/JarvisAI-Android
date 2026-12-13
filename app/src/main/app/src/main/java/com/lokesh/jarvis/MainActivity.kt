
package com.lokesh.jarvis

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var statusText: TextView
    private lateinit var chatHistory: TextView
    private lateinit var micButton: Button

    private var isListening = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        statusText = findViewById(R.id.statusText)
        chatHistory = findViewById(R.id.chatHistory)
        micButton = findViewById(R.id.micButton)

        val settingsButton: Button =
            findViewById(R.id.settingsButton)

        val stopButton: Button =
            findViewById(R.id.stopButton)

        loadAssistantName()

        micButton.setOnClickListener {
            toggleListening()
        }

        stopButton.setOnClickListener {
            stopListening()
        }

        settingsButton.setOnClickListener {
            val intent = Intent(
                this,
                SettingsActivity::class.java
            )
            startActivity(intent)
        }

        addMessage(
            "JARVIS",
            "नमस्ते! मैं आपका AI Assistant हूँ।"
        )
    }

    private fun loadAssistantName() {

        val preferences = getSharedPreferences(
            "JarvisSettings",
            MODE_PRIVATE
        )

        val assistantName = preferences.getString(
            "assistant_name",
            "JARVIS"
        ) ?: "JARVIS"

        title = assistantName
    }

    private fun toggleListening() {

        if (!isListening) {

            isListening = true

            statusText.text = "Listening..."

            micButton.text = "● Listening"

            addMessage(
                "SYSTEM",
                "Listening mode activated."
            )

        } else {

            stopListening()
        }
    }

    private fun stopListening() {

        isListening = false

        statusText.text = "Ready"

        micButton.text = "🎙 START LISTENING"

        addMessage(
            "SYSTEM",
            "Listening mode stopped."
        )
    }

    private fun addMessage(
        sender: String,
        message: String
    ) {

        val currentText = chatHistory.text.toString()

        val newMessage = "\n$sender:\n$message\n"

        chatHistory.text = currentText + newMessage
    }

    override fun onResume() {
        super.onResume()
        loadAssistantName()
    }
}
