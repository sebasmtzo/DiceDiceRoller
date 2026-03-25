package com.example.diceroller

import android.os.Bundle
import androidx.compose.ui.unit.dp
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.example.diceroller.ui.theme.DiceRollerTheme


// Actividad principal de la app.
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            DiceRollerTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { padding ->
                    DiceRoller(modifier = Modifier.padding(padding))
                }
            }
        }
    }
}

// Composable principal que muestra el dado y el botón.
@Composable
fun DiceRoller(modifier: Modifier = Modifier) {

    var result by remember { mutableStateOf((1..6).random()) }

    val imageResource = when (result) {
        1 -> R.drawable.dice_1_png
        2 -> R.drawable.dice_2_png
        3 -> R.drawable.dice_3_png
        4 -> R.drawable.dice_4_png
        5 -> R.drawable.dice_5_png
        else -> R.drawable.dice_6_png
    }

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Image(
            painter = painterResource(id = imageResource),
            contentDescription = "Dice $result",
            modifier = Modifier.size(160.dp, 200.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            val dice = Dice(6)
            result = dice.roll()
        }) {
            Text("Roll")
        }
    }
}


// Clase que representa un dado.
class Dice(private val numSides: Int) {

    fun roll(): Int {
        return (1..numSides).random()
    }
}