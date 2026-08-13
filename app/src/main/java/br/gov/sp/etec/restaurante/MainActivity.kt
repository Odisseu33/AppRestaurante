package br.gov.sp.etec.restaurante

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.gov.sp.etec.restaurante.R.id.buttonEntrar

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
        val status = findViewById<TextView>(R.id.textStatus)
        val contador = findViewById<TextView>(R.id.textContador)
        val btnEntrar = findViewById<TextView>(buttonEntrar)
        val btnSair = findViewById<TextView>(R.id.buttonSair)

        btnEntrar.setOnClickListener {
            var cont = contador.text.toString().toInt()
            cont++
            if (cont <=10){
            contador.text = cont.toString()
        }
            else{
            status.text = "Lotado!"
            }
        }
        btnSair.setOnClickListener {
            var cont = contador.text.toString().toInt()
            cont--
            if(cont >= 0 && cont <10)
            contador.text = cont.toString()
            status.text = "Pode entrar!"
    }
}}