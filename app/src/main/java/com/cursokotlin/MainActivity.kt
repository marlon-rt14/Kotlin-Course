package com.cursokotlin

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.cursokotlin.GoodbyeApp.GoodByeActivity
import com.cursokotlin.GreetingApp.FirstAppActivity
import com.cursokotlin.GreetingApp.ShowNameActivity
import com.cursokotlin.SuperheroApp.ui.activity.SuperheroListActivity

class MainActivity : AppCompatActivity() {

    private lateinit var btnGreetingApp: Button
    private lateinit var btnHeroApp: Button
    private lateinit var btnGoodbyeApp: Button


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        initUI()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnGreetingApp.setOnClickListener { navigateGreetingApp() }
        btnHeroApp.setOnClickListener { navigateHeroApp() }
        btnGoodbyeApp.setOnClickListener { navigateGoodbyeApp() }
    }

    fun initUI(){
        btnGreetingApp = findViewById<Button>(R.id.btnGreetingApp)
        btnHeroApp = findViewById<Button>(R.id.btnHeroApp)
        btnGoodbyeApp = findViewById<Button>(R.id.btnGoodbyeApp)
    }

    fun navigateGreetingApp(){
        val intent = Intent(this, FirstAppActivity::class.java)
        startActivity(intent)
    }

    fun navigateHeroApp(){
        val intent = Intent(this, SuperheroListActivity::class.java)
        startActivity(intent)
    }

    fun navigateGoodbyeApp() {
        val intent = Intent(this, GoodByeActivity::class.java)
        startActivity(intent)
    }

}