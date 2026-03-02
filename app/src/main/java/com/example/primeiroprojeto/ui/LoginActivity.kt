package com.example.primeiroprojeto.ui

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.primeiroprojeto.utils.AppConstants
import com.example.primeiroprojeto.R
import com.example.primeiroprojeto.business.UserBussiness
import com.example.primeiroprojeto.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity(), View.OnClickListener{

    private lateinit var binding: ActivityLoginBinding

    private val userBussiness = UserBussiness()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
//        setContentView(R.layout.activity_login)
//        val editTextEmail: EditText = findViewById<EditText>(R.id.edittext_email)
//        val editTextPassword: EditText = findViewById<EditText>(R.id.edittext_password)
//        val buttonLogin: Button = findViewById<Button>(R.id.button_login)
//        val buttonCadastro: Button = findViewById<Button>(R.id.button_cadastro)
//        val str = editTextEmail.text.toString()

        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//        binding.edittextEmail.text.toString()
        binding.buttonLogin.setOnClickListener(this)
        binding.buttonCadastro.setOnClickListener(this)






    }

    override fun onClick(v: View) {
      if(v.id == R.id.button_login){
          val email = binding.edittextEmail.text.toString()
          val senha = binding.edittextPassword.text.toString()
          if (userBussiness.checkCredentials(email, senha)){
              val bundle = Bundle()
              bundle.putString(AppConstants.Companion.EMAIL_KEY, email)
              val intent: Intent = Intent(this, HomeActivity::class.java)
              intent.putExtras(bundle)
              startActivity(intent)
          }else{
              Toast.makeText(this, R.string.data_validation, Toast.LENGTH_SHORT).show()
          }
      } else if (v.id == R.id.button_cadastro){

      }
    }
}