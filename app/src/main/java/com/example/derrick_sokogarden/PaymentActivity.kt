package com.example.derrick_sokogarden

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.loopj.android.http.RequestParams

class PaymentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//        code comes here

//        create variiables for our views
        val productNameTxt : TextView = findViewById(R.id.product_name)
        val productDescText : TextView = findViewById(R.id.product_description)
        val productCostTxt : TextView = findViewById(R.id.product_cost)
        val productImgView : ImageView = findViewById(R.id.product_photo)

//        retrieve product information from the intent
        val productName = intent.getStringExtra("product_name")
        val productDesc = intent.getStringExtra("product_description")
        val productImage = intent.getStringExtra("product_image")
        val productCost = intent.getIntExtra("product_cost",0)

//        put the product info in the corresponding view
        productNameTxt.text = productName
        productDescText.text = productDesc
        productCostTxt.text = "Ksh $productCost"

//        for the image we define image url
        val imgUrl = "https://derrick.alwaysdata.net/static/images/$productImage"

//        use glide to load image
        Glide.with(applicationContext)
            .load(imgUrl)
            .placeholder(R.mipmap.ic_launcher)
            .into(productImgView)

//        handle mpesa payment
        val phoneEditText : EditText = findViewById(R.id.phonTxt)
        val payBtn : Button = findViewById(R.id.payBtn)
        payBtn.setOnClickListener {
//            create data container to send to api
            val data = RequestParams()

//            retrieve data from view
            val phone = phoneEditText.text.toString()

            if (phone.length < 10){
                Toast.makeText(applicationContext,"Enter a valid number", Toast.LENGTH_SHORT).show()

            }else{
//                add data i.e phone and amount to the data container
                data.put("phone",phone)
                data.put("amount",productCost)

//                define endpoint url for m-pesa payment
                val api = "https://derrick.alwaysdata.net/api/mpesa_payment"
//                get helper to send data to tje api
                val helper = ApiHelper(applicationContext)
                helper.post(api,data)
            }
        }
    }
}