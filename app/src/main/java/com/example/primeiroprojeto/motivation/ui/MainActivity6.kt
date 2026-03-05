package com.example.primeiroprojeto.motivation.ui

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.primeiroprojeto.R
import com.example.primeiroprojeto.databinding.ActivityMain6Binding
import com.example.primeiroprojeto.motivation.helper.MotivationConstants
import com.example.primeiroprojeto.motivation.repository.PhreseRepository
import com.example.primeiroprojeto.motivation.helper.SecurityPreferences
import java.util.Locale

class MainActivity6 : AppCompatActivity(), View.OnClickListener {
    private lateinit var binding: ActivityMain6Binding
    private lateinit var securityPreferences: SecurityPreferences
    private val phreseRepository = PhreseRepository()

    private var filter: Int = MotivationConstants.PHRASE.ALL

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMain6Binding.inflate(layoutInflater)
        setContentView(binding.root)

        securityPreferences = SecurityPreferences(this)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //Adiciona eventos
        setListener()

        // inicializa
        handleFilter(R.id.image_all)
        refreshPhrase()
        showUserName()






    }

    // Trata eventos do click
    override fun onClick(v: View) {
        val listId = listOf(R.id.image_all, R.id.image_happy, R.id.image_sunny)

        val id: Int = v.id

        if(id == R.id.button_new_phrase){
            refreshPhrase()
        }else if (id in listId){
            handleFilter(v.id)
        }
    }

    // Atribui eventos aos elementos
    private fun setListener(){
        binding.buttonNewPhrase.setOnClickListener(this)
        binding.imageAll.setOnClickListener(this)
        binding.imageHappy.setOnClickListener(this)
        binding.imageSunny.setOnClickListener(this)
    }

    private fun showUserName(){
        val name = securityPreferences.getSring(MotivationConstants.Key.PERSON_NAME)
        binding.textviewName.text = name
    }



    private fun handleFilter(id: Int){
        binding.imageAll.setColorFilter(ContextCompat.getColor(this, R.color.black))
        binding.imageHappy.setColorFilter(ContextCompat.getColor(this, R.color.black))
        binding.imageSunny.setColorFilter(ContextCompat.getColor(this, R.color.black))

        when (id){
            R.id.image_all ->{
                filter = MotivationConstants.PHRASE.ALL
                binding.imageAll.setColorFilter(ContextCompat.getColor(this, R.color.white))
            }
            R.id.image_happy ->{
                filter = MotivationConstants.PHRASE.HAPPY
                binding.imageHappy.setColorFilter(ContextCompat.getColor(this, R.color.white))
            }
            R.id.image_sunny ->{
                filter = MotivationConstants.PHRASE.SUNNY
                binding.imageSunny.setColorFilter(ContextCompat.getColor(this, R.color.white))
            }
        }
    }

    // atualiza frase de motivação
    private fun refreshPhrase(){
        binding.textviewPhase.text = phreseRepository.getPhrase(filter, Locale.getDefault().language)
    }
}