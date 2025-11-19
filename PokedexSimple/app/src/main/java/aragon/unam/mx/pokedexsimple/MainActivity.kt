package aragon.unam.mx.pokedexsimple

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Obtener referencias a los controles, ESPECIFICANDO EL TIPO correcto:
        val txtNumero = findViewById<EditText>(R.id.txtNumero)
        val btnBuscar = findViewById<ImageButton>(R.id.btnBuscar)
        val lblResultado = findViewById<TextView>(R.id.lblResultado)

        // 2. Definir la acción al hacer clic en el ImageButton
        btnBuscar.setOnClickListener {
            val numeroTexto = txtNumero.text.toString()

            // 3. Conversión segura: usa toIntOrNull() para evitar errores
            val numero: Int? = numeroTexto.toIntOrNull()

            if (numero != null) {
                // La conversión fue exitosa

                // 4. Lógica de la Pokedex
                val nombrePokemon = when (numero) {
                    1 -> "Bulbasaur 🌱"
                    2 -> "Ivysaur 🌿"
                    3 -> "Venusaur 🌸"
                    4 -> "Charmander 🔥"
                    5 -> "Charmeleon 🐉"
                    else -> "Pokémon no encontrado. Intenta con un número del 1 al 5."
                }

                // 5. Mostrar el resultado
                lblResultado.text = nombrePokemon

            } else {
                // Si se introduce un valor no válido, mostrar un mensaje de error
                lblResultado.text = "¡Error! Ingresa un número válido."
            }
        }
    }
}