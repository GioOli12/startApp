package com.example.exercicio

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets

        }
        val intentCadastro = Intent(this, CadastroActivity::class.java)
        val btnCadastro = findViewById<Button>(R.id.buttonCadastro)
        btnCadastro.setOnClickListener {
            startActivity(intentCadastro)
            }
        val intent = Intent(this, HomeActivity::class.java)
        val btnLogin = findViewById<Button>(R.id.buttonLogin)
        val editTextEmail = findViewById<EditText>(R.id.editTextEmailAddress)
        val editTextSenha = findViewById<EditText>(R.id.editTextPassword)
        btnLogin.setOnClickListener {

            if (editTextEmail.text.isEmpty() || editTextSenha.text.isEmpty()) {
                Toast.makeText(this,"Digite seus dados para prosseguir",  Toast.LENGTH_LONG).show()
            }else {
                if (editTextEmail.text.toString()
                        .equals("teste@teste.com") && editTextSenha.text.toString().equals("teste")
                ){
                    startActivity(intent)
            }else{
                Toast.makeText(this,"Usuário ou senha inválidos",  Toast.LENGTH_LONG).show()
            }
         }
       }
    }
}