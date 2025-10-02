package com.example.perifericos

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.perifericos.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        /*/ Ir a la actividad de Linterna
        binding.btnLinterna.setOnClickListener {
            val intent = Intent(this, LinternaActivity::class.java)
            startActivity(intent)
        }
            */
        // Ir a la actividad de Vibración
        binding.btnVibracion.setOnClickListener {
            val intent = Intent(this, Vibracion::class.java)
            startActivity(intent)
        }
        /*
        // Ir a la actividad de Acelerómetro
        binding.btnAcelerometro.setOnClickListener {
            val intent = Intent(this, AcelerometroActivity::class.java)
            startActivity(intent)
        }
        */
    }
}
