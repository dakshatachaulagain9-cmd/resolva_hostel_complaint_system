package com.example.resolva.view

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.resolva.ui.theme.*
import androidx.compose.ui.tooling.preview.Preview
@Composable
fun HomeScreen(onLogin: () -> Unit, onRegister: () -> Unit) {
    Column(Modifier.fillMaxSize().background(Bg).verticalScroll(rememberScrollState())) {


        Row(
            Modifier.fillMaxWidth().background(NavBg).padding(horizontal = 20.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Resolva", color = Indigo, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Row(verticalAlignment = Alignment.CenterVertically) {
                TextButton(onClick = onLogin) {
                    Text("Log in", color = Ink, fontWeight = FontWeight.SemiBold)
                }
                Button(
                    onClick = onRegister,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Teal, contentColor = Color.White)
                ) { Text("Get started", fontWeight = FontWeight.SemiBold) }
            }
        }
        HorizontalDivider(color = Line)

        Column(Modifier.padding(20.dp)) {
            Spacer(Modifier.height(20.dp))
            Text("HOSTEL SUPPORT", color = Indigo, fontSize = 12.sp,
                fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
            Spacer(Modifier.height(10.dp))
            Text("Every hostel problem, solved.", color = Ink, fontSize = 42.sp,
                lineHeight = 46.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(14.dp))
            Text("Report a hostel issue, follow the repair, and tell us how the fix went.",
                color = Muted, fontSize = 17.sp, lineHeight = 24.sp)
            Spacer(Modifier.height(20.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(
                    onClick = onRegister,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.height(48.dp)
                ) { Text("Create an account", fontWeight = FontWeight.SemiBold) }
                OutlinedButton(
                    onClick = onLogin,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.height(48.dp)
                ) { Text("Log in", color = Ink, fontWeight = FontWeight.SemiBold) }
            }

            Spacer(Modifier.height(28.dp))
            TrackingCard()

            Spacer(Modifier.height(28.dp))
            HorizontalDivider(color = Line)
            Spacer(Modifier.height(28.dp))

            Text("FROM REPORT TO REPAIR", color = Orange, fontSize = 12.sp,
                fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
            Spacer(Modifier.height(6.dp))
            Text("How it works", color = Ink, fontSize = 28.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(14.dp))
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                StepCard("01", "Report a problem", "Tell the hostel team what's wrong and where it's happening.")
                StepCard("02", "Track the repair", "Check your dashboard to see when work starts and when it's done.")
                StepCard("03", "Rate the fix", "Once the issue is resolved, let the hostel team know how it went.")
            }
        }


        HorizontalDivider(color = Line)
        Column(Modifier.fillMaxWidth().background(NavBg).padding(20.dp)) {
            Text("Resolva, a Hostel Complaint and Maintenance System", color = Muted, fontSize = 13.sp)
            Spacer(Modifier.height(4.dp))
            Text("© 2026 All rights reserved", color = Muted, fontSize = 13.sp)
        }
    }
}

@Composable
private fun TrackingCard() {
    val shape = RoundedCornerShape(24.dp)
    Column(Modifier.fillMaxWidth().clip(shape).background(Forest).padding(18.dp)) {
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("REPAIR TRACKING", color = Indigo, fontSize = 12.sp,
                fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
            Text("Example", color = Muted, fontSize = 12.sp,
                modifier = Modifier.clip(RoundedCornerShape(8.dp)).background(IndigoSoft)
                    .padding(horizontal = 10.dp, vertical = 4.dp))
        }
        Spacer(Modifier.height(14.dp))
        val inner = RoundedCornerShape(18.dp)
        Column(Modifier.fillMaxWidth().clip(inner).border(1.dp, Line, inner).background(ForestDeep).padding(16.dp)) {
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column {
                    Text("Tap leaking", color = Ink, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Text("Room 204", color = Muted, fontSize = 14.sp)
                }
                Text("In progress", color = OrangeText, fontSize = 12.sp,
                    modifier = Modifier.clip(RoundedCornerShape(50)).background(OrangeSoft)
                        .padding(horizontal = 12.dp, vertical = 5.dp))
            }
            Spacer(Modifier.height(12.dp))
            HorizontalDivider(color = Line)
            Spacer(Modifier.height(12.dp))
            TrackRow(0, "1", "Reported", "Issue submitted")
            Spacer(Modifier.height(12.dp))
            TrackRow(1, "2", "In progress", "Repair underway")
            Spacer(Modifier.height(12.dp))
            TrackRow(2, "3", "Resolved", "Ready for your feedback")
        }
    }
}


@Composable
private fun TrackRow(state: Int, number: String, label: String, note: String) {
    val bg: Color
    val fg: Color
    when (state) {
        0 -> { bg = MintSoft; fg = MintText }
        1 -> { bg = OrangeSoft; fg = OrangeText }
        else -> { bg = Bg; fg = Muted }
    }
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(30.dp).clip(CircleShape).background(bg), contentAlignment = Alignment.Center) {
            if (state == 0) Icon(Icons.Default.Check, null, tint = fg, modifier = Modifier.size(16.dp))
            else Text(number, color = fg, fontSize = 13.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(label, color = Ink, fontWeight = FontWeight.SemiBold)
            Text(note, color = Muted, fontSize = 12.sp)
        }
    }
}

@Composable
private fun StepCard(number: String, title: String, text: String) {
    val shape = RoundedCornerShape(18.dp)
    Column(Modifier.fillMaxWidth().clip(shape).border(1.dp, Line, shape).background(CardBg).padding(18.dp)) {
        Text(number, color = Orange, fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
        Spacer(Modifier.height(8.dp))
        Text(title, color = Ink, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(6.dp))
        Text(text, color = Muted, fontSize = 15.sp, lineHeight = 22.sp)
    }
}


@Preview(showBackground = true, backgroundColor = 0xFF111D1B)
@Composable
fun HomeScreenPreview() {
    ResolvaTheme {
        HomeScreen(onLogin = {}, onRegister = {})
    }
}