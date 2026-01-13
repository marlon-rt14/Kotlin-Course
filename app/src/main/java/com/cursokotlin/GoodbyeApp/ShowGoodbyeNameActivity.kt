package com.cursokotlin.GoodbyeApp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.lifecycle.lifecycleScope
import com.cursokotlin.GoodbyeApp.utils.Prefs
import com.cursokotlin.R
import com.cursokotlin.databinding.ActivityShowGoodbyeNameBinding
import kotlinx.coroutines.launch

class ShowGoodbyeNameActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_NAME = "name"
    }

    private lateinit var binding: ActivityShowGoodbyeNameBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityShowGoodbyeNameBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val name = intent.getStringExtra(EXTRA_NAME).orEmpty()
        binding.tvGreeting.text = name

        binding.btnBack.setOnClickListener { onBackPressedDispatcher.onBackPressed() }

        binding.btnDelete.setOnClickListener {
            lifecycleScope.launch {
                Prefs.remove(stringPreferencesKey("name"))
                finish()
            }
        }
    }
}