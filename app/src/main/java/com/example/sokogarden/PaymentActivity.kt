package com.example.sokogarden

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.motion.utils.ViewState
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

// intent is an object that allows one to move from one screen to another
// intent allows various components/screens to communicate with others
class PaymentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?){
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)){v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right,systemBars.bottom)
            insets
        }

        // extract product name and cost from the product list in our backend database
        val name = intent.getStringExtra("product_name") // 'product_name' is the name of a column in the Database table
        val cost = intent.getIntExtra("product_cost", 0)

        // find the name and cost TextViews from "activity_payment"
        val txtName : TextView = findViewById(R.id.txtProductName)
        val textCost : TextView = findViewById(R.id.txtProductCost)

        // update the TextViews
        txtName.text = name
        textCost.text = "Ksh $cost"

        // find the pay button
        val btnPay : Button = findViewById(R.id.pay) // the 'pay' id is found exclusively on the button in the activity_payment.xml file

        // find the phone from the EditText
        val edtPhone : EditText = findViewById(R.id.phone)

        //set the listener to monitor when the Button is clicked
        btnPay.setOnClickListener {
            // set api payment endpoint
            val api = "https://gekara.alwaysdata.net/api/mpesa_payment"

            // trim the phone number making it conveniently usable by our api
            val phone = edtPhone.text.toString().trim()

            // create an object using the Requestparams, put phone and amount in key-value pairs
            // this object is the one to carry the info/data to the backend logic via our api
            val data = RequestParams()
            data.put("amount", cost)
            data.put("phone", phone)

            // object of the ApiHelper
            val helper = ApiHelper(applicationContext)

            // post the data to the api endpoint
            helper.post(api, data)
        }

    }
}