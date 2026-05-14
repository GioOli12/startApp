package com.example.exercicio

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

                val intent = Intent(this, VagasOcupadasActivity::class.java)
                val buttonVO = findViewById<Button>(R.id.buttonVO)
                buttonVO.setOnClickListener {
                    startActivity(intent)
            }
                val intentVL = Intent(this, VagasLivresActivity::class.java)
                val buttonVL = findViewById<Button>(R.id.buttonVL)
                buttonVL.setOnClickListener {
                    startActivity(intentVL)
        }

                val intentENTER = Intent(this, EntradaActivity::class.java)
                val buttonENTER = findViewById<Button>(R.id.buttonENTER)
                buttonENTER.setOnClickListener {
                    startActivity(intentENTER)
        }
                val intentEXIT = Intent(this, SaidaActivity::class.java)
                val buttonEXIT = findViewById<Button>(R.id.buttonEXIT)
                buttonEXIT.setOnClickListener {
                    startActivity(intentEXIT)
        }
                val intentSTORY = Intent(this, HistoricoActivity::class.java)
                val buttonSTORY = findViewById<Button>(R.id.buttonSTORY)
                buttonSTORY.setOnClickListener {
                    startActivity(intentSTORY)
        }
    }
}