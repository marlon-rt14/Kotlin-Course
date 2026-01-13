package com.cursokotlin.GreetingApp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.cursokotlin.GreetingApp.core.SharedApp
import com.cursokotlin.R

class ShowNameActivity : AppCompatActivity() {

    private lateinit var tvGreeting: TextView
    private lateinit var btnBack: Button
    private lateinit var btnDelete: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_show_name)
        initUI()
        getShowName()
        btnBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
        btnDelete.setOnClickListener {
            finish()
            SharedApp.prefs.name = ""
        }
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }
    }

    fun getShowName() {
        val bundle = intent.extras
        val name: String = bundle?.getString("NAME").orEmpty()
        tvGreeting.text = getString(R.string.welcome, name)
    }

    fun initUI() {
        tvGreeting = findViewById(R.id.tvGreeting)
        btnBack = findViewById(R.id.btnBack)
        btnDelete = findViewById(R.id.btnDelete)
    }
}