package com.example.sokogarden

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

// a group of classes that comprise of ur app

class SigninActivity : AppCompatActivity(){
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signin) // activity_sign is a xml file containing the layout
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)){v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // we r now capturing the users inputs from the field
        // find the views by id
        val email = findViewById<EditText>(R.id.email) // email input field
        val password = findViewById<EditText>(R.id.password) // the id 'password' is that which we gave to password input field
        val signin_btn = findViewById<Button>(R.id.signin)

        // set button onClick listener => role i8s to listen to the user actio 'clicking'
        signin_btn.setOnClickListener{
            // set  API endpoint; the backend we hosted on AlwaysData
            val api = "https://gekara.alwaysdata.net/api/signin"

            // add the user input text to requestParam that is email and password
            val data = RequestParams() // the variable 'data' will store the form data for posting
            // add the user input into the variable data
            data.put("email",email)
            data.put("password",password)

            //access the helper and post the data
            // create an instance for the helper class
            val helper = ApiHelper(applicationContext)
            helper.post(api, data)
        }
    }
}