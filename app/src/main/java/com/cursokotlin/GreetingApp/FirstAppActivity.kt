package com.cursokotlin.GreetingApp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.cursokotlin.GreetingApp.core.SharedApp
import com.cursokotlin.GreetingApp.utils.Prefs
import com.cursokotlin.R

class FirstAppActivity : AppCompatActivity() {

    private lateinit var btnChangeActivity: Button
    private lateinit var btnSaveText: Button
    private lateinit var etName: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (SharedApp.prefs.name.isNotEmpty()) {
            goToShowName(SharedApp.prefs.name)
            finish() // cerrar esta activity para no volver atras
            return
        }
        enableEdgeToEdge()
        setContentView(R.layout.activity_first_app)
        initUI()
        btnChangeActivity.setOnClickListener {
            if (checkValue()) {
                goToShowName(etName.text.toString())
            }
        }
        btnSaveText.setOnClickListener {
            if(checkValue()){
                val text = etName.text.toString()
                SharedApp.prefs.name = text
                Toast.makeText(this, "Nombre guardado", Toast.LENGTH_SHORT).show()
                goToShowName(text)
            }
        }
    }

    fun initUI() {
        btnChangeActivity = findViewById(R.id.btnChangeActivity)
        btnSaveText = findViewById(R.id.btnSaveText)
        etName = findViewById(R.id.etName)
    }

    private fun checkValue(): Boolean {
        if (etName.text.toString().isEmpty()) {
            Toast.makeText(this, "El nombre no puede estar vacio", Toast.LENGTH_SHORT).show()
            return false
        }
        return true
    }

    private fun goToShowName(name: String) {
        val intent = Intent(this, ShowNameActivity::class.java)
        intent.putExtra("NAME", name)
        startActivity(intent)
    }
}