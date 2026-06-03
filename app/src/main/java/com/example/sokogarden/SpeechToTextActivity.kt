package com.example.sokogarden

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.CalendarContract
import android.speech.RecognizerIntent
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Locale

// logic beneath layout file
class SpeechToTextActivity : AppCompatActivity() {

    // render spoken speach as text
    lateinit var speechText : TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_speech_to_text) // target layout file
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //
        val btnSpeak : Button = findViewById(R.id.btnSpeak)
        speechText = findViewById(R.id.textView)
        btnSpeak.setOnClickListener {
            speakNow()
        }
    }

    // function to help record user speech
    private fun speakNow(){
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH) // detects which speech language
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, Locale.getDefault())
        intent.putExtra(RecognizerIntent.EXTRA_PROMPT, "Speak now...")


        //Exception Handling
        try{
            startActivityForResult(intent, 100) // meaning the speech should comes directly from user nowhere else
        } catch (e : Exception) {
            Toast.makeText(this, "Speech recognition is not supported", Toast.LENGTH_SHORT).show()
        }
    }

    //
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 100 && resultCode == Activity.RESULT_OK && data != null){
            val result = data.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
            speechText.text = result?.get(0) ?: "Couldn't recognise speech"
        }
    }
}