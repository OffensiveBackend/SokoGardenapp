package com.example.sokogarden

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ProgressBar
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Signin
        val signin = findViewById<Button>(R.id.signin) // the id 'signin' is that of the button found in the file 'activity_signin.xml'. If user clicks the button they should be taken  to a next screen
        signin.setOnClickListener { // 'signin' in "signin.setOnClickListener" is the variable we defined in the line exactly above
            val intent = Intent(applicationContext, SigninActivity::class.java)
            startActivity(intent) // 'intent' is the local variable "intent" on line 25
        }

        // sign up
        val signup = findViewById<Button>(R.id.signup)
        signup.setOnClickListener {
            val intent = Intent(applicationContext, SignupActivity::class.java)
            startActivity(intent)
        }

        // speech To text. Takes user to related screen
        val speechtotext : Button = findViewById(R.id.speechtotext)
        speechtotext.setOnClickListener {
            val intent = Intent(applicationContext, SpeechToTextActivity::class.java)
            startActivity(intent)
        }

        // get products
        // fetch the recyclerview and progressbar
        val progressBar = findViewById<ProgressBar>(R.id.progressbar)
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerview)

        // define the api endpoint to fetch items from our backend database
        val url = "http://gekara.alwaysdata.net/api/get_product_details"

        // get the object of the ApiHelper class
        val helper = ApiHelper(applicationContext)

        helper.loadProducts(url, recyclerView, progressBar)
    }
}