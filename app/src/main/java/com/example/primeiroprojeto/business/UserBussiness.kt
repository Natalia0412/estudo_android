package com.example.primeiroprojeto.business

class UserBussiness {
    fun checkCredentials(email: String, password: String): Boolean{
        return email.isNotEmpty() && password.isNotEmpty()
    }
}