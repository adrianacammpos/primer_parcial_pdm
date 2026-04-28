package com.example.parcial1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Pantalla2()
        }
    }
}

// Gradiente requerido
val gradiente = Brush.horizontalGradient(
    listOf(Color(0xFF7F00FF), Color(0xFFE100FF))
)

@Composable
fun Pantalla1() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0F172A))
            .padding(16.dp)
    ) {

        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text("Dashboard", color = Color.Gray)
                Text("Overview", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            }
            Icon(Icons.Default.Notifications, contentDescription = null, tint = Color.White)
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Card principal
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(gradiente)
                .padding(20.dp)
        ) {
            Text("Total Balance", color = Color.White)
            Text("$24,580.00", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)

            Spacer(modifier = Modifier.height(10.dp))

            Row {
                Boton("Add Funds")
                Spacer(modifier = Modifier.width(10.dp))
                Boton("Withdraw")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Cards fila 1
        Row(modifier = Modifier.fillMaxWidth()) {
            CardInfo("Revenue", "$12K")
            Spacer(modifier = Modifier.width(10.dp))
            CardInfo("Users", "1.2K")
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Cards fila 2
        Row(modifier = Modifier.fillMaxWidth()) {
            CardInfo("Growth", "+18%")
            Spacer(modifier = Modifier.width(10.dp))
            CardInfo("Orders", "320")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text("Recent Activity", color = Color.White)

        Spacer(modifier = Modifier.height(10.dp))

        ActivityItem()
        ActivityItem()
        ActivityItem()

        Spacer(modifier = Modifier.height(20.dp))

        Row(modifier = Modifier.fillMaxWidth()) {
            BotonGrande("Send")
            Spacer(modifier = Modifier.width(10.dp))
            BotonGrande("Request")
        }
    }
}

@Composable
fun CardInfo(titulo: String, valor: String) {
    Column(
        modifier = Modifier
            .width(160.dp) // en vez de weight
            .clip(RoundedCornerShape(15.dp))
            .background(Color(0xFF1E293B))
            .padding(16.dp)
    ) {
        Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color.Gray)
        Text(titulo, color = Color.Gray)
        Text(valor, color = Color.White, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun ActivityItem() {
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(10.dp))
                .background(Color(0xFF1E293B))
                .padding(10.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text("Payment Received", color = Color.White)
                Text("Today 12:45 PM", color = Color.Gray, fontSize = 12.sp)
            }
            Text("+240", color = Color.Green)
        }
        Spacer(modifier = Modifier.height(8.dp))
    }
}

@Composable
fun Boton(texto: String) {
    Button(
        onClick = {},
        colors = ButtonDefaults.buttonColors(containerColor = Color(0x66000000))
    ) {
        Text(texto)
    }
}

@Composable
fun BotonGrande(texto: String) {
    Button(
        onClick = {},
        modifier = Modifier
            .width(160.dp) // en vez de weight
            .height(50.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF7F00FF))
    ) {
        Text(texto)
    }
}

@Composable
fun Pantalla2() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0F172A))
            .padding(16.dp)
    ) {

        Text("Transaction", color = Color.White, fontSize = 20.sp)

        Spacer(modifier = Modifier.height(20.dp))

        // Icono circular
        Box(
            modifier = Modifier
                .size(80.dp)
                .clip(CircleShape)
                .background(Color(0xFF22C55E)),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color.White)
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text("Payment Successful", color = Color.White, fontWeight = FontWeight.Bold)
        Text("Completed on Apr 23 2026", color = Color.Gray)

        Spacer(modifier = Modifier.height(20.dp))

        InfoBox("Amount", "$240.00")
        InfoBox("To", "Netflix Subscription")
        InfoBox("Transaction ID", "#A123456789")
        InfoBox("Payment Method", "Visa **** 4242")
        InfoBox("Date", "Apr 23 2026")
        InfoBox("Status", "Completed")

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {}, modifier = Modifier.fillMaxWidth()) {
            Text("Download Receipt")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(onClick = {}, modifier = Modifier.fillMaxWidth()) {
            Text("Share")
        }
    }
}

@Composable
fun InfoBox(titulo: String, valor: String) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1E293B)),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(titulo, color = Color.Gray)
            Text(valor, color = Color.White)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewPantalla1() {
    Pantalla1()
}

@Preview(showBackground = true)
@Composable
fun PreviewPantalla2() {
    Pantalla2()
}


