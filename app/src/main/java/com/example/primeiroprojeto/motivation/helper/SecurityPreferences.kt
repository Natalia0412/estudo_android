package com.example.primeiroprojeto.motivation.helper

import android.content.Context

class SecurityPreferences(context: Context){
    private val shared =  context.getSharedPreferences("Motivation", Context.MODE_PRIVATE)

    fun storeString(key: String, valure: String){
        shared.edit().putString(key,valure).apply()
    }

    fun getSring(key: String): String {
       return  shared.getString(key, "") ?: ""
    }
}
