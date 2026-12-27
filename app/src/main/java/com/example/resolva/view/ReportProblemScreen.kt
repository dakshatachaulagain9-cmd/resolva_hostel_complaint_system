package com.example.resolva.view

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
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
fun ReportProblemScreen(onSubmit: () -> Unit, onBack: () -> Unit) {
    var title by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    val card = RoundedCornerShape(24.dp)

    Column(Modifier.fillMaxSize().background(Bg)) {

        // Mint top bar
        Row(
            Modifier.fillMaxWidth().background(Indigo).padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Resolva", color = OnMint, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            TextButton(onClick = onBack) {
                Text("Back", color = OnMint, fontWeight = FontWeight.SemiBold)
            }
        }

        Column(
            Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(16.dp)
        ) {
            Column(
                Modifier.fillMaxWidth().clip(card).border(1.dp, Line, card)
                    .background(CardBg).padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text("Submit a complaint", color = Ink, fontSize = 20.sp, fontWeight = FontWeight.Bold)

                LabeledField("Title", title, "For example Fan not working") { title = it }
                LabeledField("Category", category, "For example Electricity") { category = it }
                LabeledField("Description", description, "Describe the problem", minLines = 3) {
                    description = it
                }

                // Photo (optional), placeholder for now
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("Photo (optional)", color = Ink, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        OutlinedButton(
                            onClick = { /* choose photo later */ },
                            shape = RoundedCornerShape(12.dp)
                        ) { Text("Choose File", color = Ink) }
                        Spacer(Modifier.width(12.dp))
                        Text("No file chosen", color = Muted, fontSize = 14.sp)
                    }
                    Text("JPG, PNG or WEBP, up to 3 MB.", color = Muted, fontSize = 12.sp)
                }

                ErrorText(error)

                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = {
                            error = when {
                                title.isBlank() -> "Title is required"
                                category.isBlank() -> "Category is required"
                                description.trim().length < 10 ->
                                    "Description must be at least 10 characters"
                                else -> null
                            }
                            if (error == null) onSubmit()
                        },
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Teal, contentColor = Ink),
                        modifier = Modifier.height(48.dp)
                    ) { Text("Submit complaint", fontWeight = FontWeight.SemiBold) }
                    OutlinedButton(
                        onClick = onBack,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.height(48.dp)
                    ) { Text("Cancel", color = Ink, fontWeight = FontWeight.SemiBold) }
                }
            }
        }

        HorizontalDivider(color = Line)
        Column(Modifier.fillMaxWidth().background(NavBg).padding(16.dp)) {
            Text("Resolva, a Hostel Complaint and Maintenance System", color = Muted, fontSize = 12.sp)
            Text("© 2026 All rights reserved", color = Muted, fontSize = 12.sp)
        }
    }
}

@Composable
private fun LabeledField(
    label: String,
    value: String,
    placeholder: String,
    minLines: Int = 1,
    onChange: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(label, color = Ink, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
        OutlinedTextField(
            value = value,
            onValueChange = onChange,
            placeholder = { Text(placeholder, color = Muted) },
            singleLine = minLines == 1,
            minLines = minLines,
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Indigo,
                unfocusedBorderColor = Line,
                focusedTextColor = Ink,
                unfocusedTextColor = Ink,
                cursorColor = Indigo
            ),
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 850)
@Composable
fun ReportProblemPreview() {
    ResolvaTheme { ReportProblemScreen(onSubmit = {}, onBack = {}) }
}