package com.cursokotlin.GoodbyeApp

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.lifecycleScope
import com.cursokotlin.R
import com.cursokotlin.databinding.ActivityGoodByeBinding
import com.cursokotlin.GoodbyeApp.ShowGoodbyeNameActivity.Companion.EXTRA_NAME
import com.cursokotlin.GoodbyeApp.utils.Prefs
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class GoodByeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityGoodByeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Prefs.init(applicationContext)
        lifecycleScope.launch {
            val value = Prefs.getOnce(stringPreferencesKey("name"), "")
            if (value.isNotEmpty()) {
                goToShowGoodbye(value)
                finish()
            }
        }
        enableEdgeToEdge()
        binding = ActivityGoodByeBinding.inflate(layoutInflater)
        setContentView(binding.root)
//        setContentView(R.layout.activity_good_bye)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.btnChangeActivity.setOnClickListener {
            val text = binding.etName.text.toString()
            if (checkValue(text)) {
                goToShowGoodbye(text)
            }
        }

        binding.btnSaveText.setOnClickListener {
            val text = binding.etName.text.toString()
            if (checkValue(text)) {
                // ✅ Guardar en DataStore
                lifecycleScope.launch {
                    Prefs.save(stringPreferencesKey("name"), text)
                    Toast.makeText(this@GoodByeActivity, "Nombre guardado", Toast.LENGTH_SHORT)
                        .show()
                    goToShowGoodbye(text)
                }


            }
        }
    }

    private fun checkValue(text: String): Boolean {
        if (text.isEmpty()) {
            Toast.makeText(this, "El texto no puede estar vacío", Toast.LENGTH_SHORT).show()
            return false
        }
        return true
    }

    private fun goToShowGoodbye(text: String) {
        val intent = Intent(this, ShowGoodbyeNameActivity::class.java)
        intent.putExtra(EXTRA_NAME, text)
        startActivity(intent)
    }
}