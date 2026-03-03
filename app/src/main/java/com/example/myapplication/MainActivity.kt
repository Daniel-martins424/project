package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = Color.Gray
                ) { innerPadding ->
                    Column(
                        modifier = Modifier
                            .padding(innerPadding)
                            .fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        FilledCardExample(
                            text = "Daniel Dev em constância"
                        )

                        Bio(inf = "Daniel, 16 anos. Aluno do 3º ano SESI e do SENAI, sou alguém que leva a dedicação e a diciplina a sério, seja nos estudos ou no trabalho. Nos momentos de lazer, gosto de ocupar meu tempo com carros, seja sair, mexer ou apenas apreciar com amigos. Sempre com o foco em evolução e objetivos.")

                        // Seção de ícones de contato
                        ContactIcons()

                        // Espaçador para jogar o texto para o rodapé
                        Spacer(modifier = Modifier.weight(1f))

                        Text(
                            text = "Clique nos botoes para interagir",
                            color = Color.White.copy(alpha = 0.8f),
                            modifier = Modifier.padding(bottom = 32.dp),
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ContactIcons() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 16.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // WhatsApp na esquerda (usando ícone de envio como placeholder)
        IconButton(onClick = { /* Ação WhatsApp */ }) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.Send,
                contentDescription = "WhatsApp",
                tint = Color.White,
                modifier = Modifier.size(32.dp)
            )
        }

        Spacer(modifier = Modifier.width(32.dp))

        // Telefone no centro
        IconButton(onClick = { /* Ação Telefone */ }) {
            Icon(
                imageVector = Icons.Default.Phone,
                contentDescription = "Telefone",
                tint = Color.White,
                modifier = Modifier.size(32.dp)
            )
        }

        Spacer(modifier = Modifier.width(32.dp))

        // E-mail na direita
        IconButton(onClick = { /* Ação E-mail */ }) {
            Icon(
                imageVector = Icons.Default.Email,
                contentDescription = "E-mail",
                tint = Color.White,
                modifier = Modifier.size(32.dp)
            )
        }
    }
}

@Composable
fun Bio(inf: String) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = Color.DarkGray.copy(alpha = 0.7f),
        ),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth(0.9f)
    ) {
        Text(
            modifier = Modifier.padding(20.dp),
            text = inf,
            textAlign = TextAlign.Center,
            color = Color.White,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Composable
fun FilledCardExample(text: String) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = Color.DarkGray,
        ),
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth(0.9f)
            .height(120.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.AccountCircle,
                contentDescription = "Ícone de Perfil",
                modifier = Modifier.size(70.dp),
                tint = Color.White
            )

            Spacer(modifier = Modifier.width(16.dp))

            Text(
                text = text,
                style = MaterialTheme.typography.titleMedium,
                textAlign = TextAlign.Start,
                color = Color.White
            )
        }
    }
}
