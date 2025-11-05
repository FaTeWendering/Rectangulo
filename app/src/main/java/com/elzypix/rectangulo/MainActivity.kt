package com.elzypix.rectangulo

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var etxBase: EditText
    private lateinit var etxAltura: EditText
    private lateinit var  txvArea: TextView
    private lateinit var  txvPeri: TextView
    private lateinit var  btnCalcular: Button
    private lateinit var btnLimpiar: Button


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        etxBase = findViewById(R.id.etxBase)
        etxAltura = findViewById(R.id.etxAltura)
        txvArea = findViewById(R.id.txvArea)
        txvPeri = findViewById(R.id.txvPerimetro)
        btnCalcular = findViewById(R.id.btnCalcular)
        btnLimpiar = findViewById(R.id.btnLimpiar)

        btnCalcular.setOnClickListener {
            calcularResultados()
        }
        btnLimpiar.setOnClickListener {
            limpiar()
        }
    }

    private fun calcularResultados() {
        val b = etxBase.text.toString().toDoubleOrNull() ?: 0.0
        val h = etxAltura.text.toString().toDoubleOrNull() ?: 0.0

        val area = b * h
        val peri = 2 * (b + h)

        txvArea.text = "Area: $area"
        txvPeri.text = "Perimetro: $peri"
    }
    private fun limpiar(){
        etxBase.text.clear()
        etxAltura.text.clear()
        txvArea.text = "Area: "
        txvPeri.text = "Perimetro: "
    }
}