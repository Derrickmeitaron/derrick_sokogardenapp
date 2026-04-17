package com.example.derrick_sokogarden

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.MobileAds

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

//        code come here
//        initialize mobile ads
        MobileAds.initialize(applicationContext)
//        variable for ads
        val adRequest = AdRequest.Builder().build()
//        variable for the view
        val adView : AdView = findViewById(R.id.adview)

//        show the ad
        adView.loadAd(adRequest)

//        val for sign up button
        val signUpBtn : Button = findViewById(R.id.signup)
        signUpBtn.setOnClickListener{
            val intent = Intent(applicationContext, SignUpActivity::class.java)
            startActivity(intent)
        }
//        end of sign up
        val signInBtn : Button = findViewById(R.id.signin)
        signInBtn.setOnClickListener{
            val intent = Intent(applicationContext, SignInActivity::class.java)
            startActivity(intent)
        }
//        end of sign in
        val aboutUsBtn : Button = findViewById(R.id.aboutus)
        aboutUsBtn.setOnClickListener{
            val intent = Intent(applicationContext, AboutUsActivity::class.java)
            startActivity(intent)
        }
//        end of about us
        val contactUsBtn : Button = findViewById(R.id.contactus)
        contactUsBtn.setOnClickListener{
            val intent = Intent(applicationContext, ContactUsActivity::class.java)
            startActivity(intent)
        }

        val logoutBtn : Button = findViewById(R.id.logout)
        logoutBtn.setOnClickListener{
            getSharedPreferences("user_session", MODE_PRIVATE).edit().clear().apply()
            recreate()
        }
        //        end of logout
        val prefs = getSharedPreferences("user_session", MODE_PRIVATE)
        val username = prefs.getString("username","")

        val usernameTxt : TextView = findViewById(R.id.username_txt)
        if (username == ""){
            logoutBtn.visibility = View.GONE
        }else{
            signInBtn.visibility = View.GONE
            signUpBtn.visibility = View.GONE
            logoutBtn.visibility = View.VISIBLE
            usernameTxt.visibility = View.VISIBLE
            usernameTxt.text = "welcome $username"
        }

//        find the views for progress bar and recycler view
        val progressBar : ProgressBar = findViewById(R.id.progress_bar)
        val recyclerView : RecyclerView = findViewById(R.id.recycler_view)


//        api end point for get products
        val api = "https://derrick.alwaysdata.net/api/get_products"

//        get the api to fetch the products
        val helper = ApiHelper(applicationContext)
        helper.loadProducts(api,recyclerView,progressBar)

    }
}