package com.example.idadekotlin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.idadekotlin.ui.theme.IdadeKotlinTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            IdadeKotlinTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    IdadeScreen()
                }
            }
        }
    }
}

@Composable
fun IdadeScreen() {
    var idade by remember { mutableStateOf(0) }

    val primaryColor = Color(0xFF3F51B5) // Indigo / Blue matching wireframe
    val textColor = Color(0xFF333333)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Title
        Text(
            text = "Qual é a sua idade?",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = primaryColor
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Subtitle
        Text(
            text = "Aperte os botões para informar a sua idade",
            fontSize = 14.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(48.dp))

        // Age number display
        Text(
            text = idade.toString(),
            fontSize = 56.sp,
            fontWeight = FontWeight.Bold,
            color = textColor
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Buttons row
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Minus Button
            Button(
                onClick = {
                    if (idade > 0) {
                        idade--
                    }
                },
                modifier = Modifier
                    .size(64.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = primaryColor
                ),
                contentPadding = PaddingValues(0.dp)
            ) {
                Text(
                    text = "-",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            // Plus Button
            Button(
                onClick = {
                    if (idade < 180) {
                        idade++
                    }
                },
                modifier = Modifier
                    .size(64.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = primaryColor
                ),
                contentPadding = PaddingValues(0.dp)
            ) {
                Text(
                    text = "+",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }

        Spacer(modifier = Modifier.height(48.dp))

        // Result message
        Text(
            text = if (idade >= 18) "Você é MAIOR de idade" else "Você é MENOR de idade",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = primaryColor
        )
    }
}

@Preview(showBackground = true)
@Composable
fun IdadeScreenPreview() {
    IdadeKotlinTheme {
        IdadeScreen()
    }
}
