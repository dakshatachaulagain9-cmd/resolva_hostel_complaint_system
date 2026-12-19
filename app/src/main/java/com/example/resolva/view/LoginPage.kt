package com.example.resolva.view

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.resolva.ui.theme.*

@Composable
fun LoginScreen(onLogin: (isAdmin: Boolean) -> Unit, onRegister: () -> Unit) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    val shape = RoundedCornerShape(24.dp)

    Column(
        Modifier.fillMaxSize().background(Bg)
            .verticalScroll(rememberScrollState()).padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Resolva", color = Indigo, fontSize = 34.sp, fontWeight = FontWeight.Bold)
        Text("Hostel Complaint and Maintenance", color = Muted, fontSize = 14.sp)
        Spacer(Modifier.height(28.dp))

        Column(
            Modifier.fillMaxWidth().clip(shape).border(1.dp, Line, shape)
                .background(CardBg).padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text("Log in", color = Ink, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Text("Welcome back. Enter your details.", color = Muted, fontSize = 14.sp)
            AppField(email, { email = it }, "Email", Icons.Default.Email)
            AppField(password, { password = it }, "Password", Icons.Default.Lock, password = true)
            ErrorText(error)
            PrimaryButton("Log in") {
                error = when {
                    !email.contains("@") -> "Enter a valid email"
                    password.length < 6 -> "Password must be at least 6 characters"
                    else -> null
                }

                if (error == null) onLogin(email.contains("admin"))
            }
        }
        Spacer(Modifier.height(10.dp))
        TextButton(onClick = onRegister) {
            Text("No account? Create one", color = Indigo)
        }
    }
}
@Preview(showBackground = true, backgroundColor = 0xFF111D1B)
@Composable
fun LoginScreenPreview() {
    ResolvaTheme {
        LoginScreen(onLogin = { _ -> }, onRegister = {})
    }
}