package com.example.primeiroprojeto.motivation.ui

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.primeiroprojeto.R
import com.example.primeiroprojeto.databinding.ActivityUserBinding
import com.example.primeiroprojeto.motivation.helper.MotivationConstants
import com.example.primeiroprojeto.motivation.helper.SecurityPreferences
import kotlin.time.Instant

class UserActivity : AppCompatActivity(), View.OnClickListener {
    private lateinit var binding: ActivityUserBinding
    private lateinit var securityPreferences: SecurityPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityUserBinding.inflate(layoutInflater)
        setContentView(binding.root)

        securityPreferences = SecurityPreferences(this)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets

        }

        setListeners()
        verifyUserName()

    }

    private fun setListeners(){
        binding.buttonSave.setOnClickListener (this)
    }

    private fun verifyUserName(){
        val name = securityPreferences.getSring(MotivationConstants.Key.PERSON_NAME)
        if (name.isNotEmpty()){
            val intent = Intent(this, MainActivity6::class.java)
            startActivity(intent)
            finish()
        }

    }
    override fun onClick(v: View) {
       if(v.id == R.id.button_save){
           handleSave()
       }
    }

    private fun handleSave(){
        val name= binding.edittextName.text.toString()

        if(name.isNotEmpty()){
            securityPreferences.storeString(MotivationConstants.Key.PERSON_NAME, name)
            val intent = Intent(this, MainActivity6::class.java)
            startActivity(intent)
            finish()

        }else{
            Toast.makeText(this, "Informe seu nome", Toast.LENGTH_SHORT).show()
        }

    }
}