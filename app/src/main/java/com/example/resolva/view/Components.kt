package com.example.resolva.view

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Create
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.resolva.model.Complaint
import com.example.resolva.ui.theme.*

val BrandGradient = Brush.linearGradient(listOf(Forest, ForestDeep))

data class StatusStyle(val label: String, val bg: Color, val fg: Color, val dot: Color)

fun statusStyle(status: String) = when (status) {
    "pending" -> StatusStyle("Pending", AmberSoft, AmberText, Amber)
    "in_progress" -> StatusStyle("In progress", OrangeSoft, OrangeText, Orange)
    else -> StatusStyle("Resolved", MintSoft, MintText, Mint)
}

fun categoryIcon(category: String): ImageVector = when (category) {
    "Plumbing" -> Icons.Default.Build
    "Electrical" -> Icons.Default.Warning
    "Furniture" -> Icons.Default.Home
    "Internet" -> Icons.Default.Info
    "Cleaning" -> Icons.Default.CheckCircle
    else -> Icons.Default.Create
}

@Composable
fun StatusBadge(status: String) {
    val s = statusStyle(status)
    Row(
        Modifier.clip(RoundedCornerShape(50)).background(s.bg)
            .padding(horizontal = 10.dp, vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(Modifier.size(7.dp).clip(CircleShape).background(s.dot))
        Spacer(Modifier.width(6.dp))
        Text(s.label, color = s.fg, fontSize = 12.sp, fontWeight = FontWeight.Medium)
    }
}

@Composable
fun HeroCard(title: String, subtitle: String, trailing: @Composable () -> Unit = {}) {
    Box(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(24.dp))
            .background(BrandGradient).padding(20.dp)
    ) {
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Text(subtitle, color = Muted, fontSize = 14.sp)
                Text(title, color = Ink, fontSize = 26.sp, fontWeight = FontWeight.Bold)
            }
            trailing()
        }
    }
}

@Composable
fun StatCard(
    label: String, value: String, icon: ImageVector,
    tint: Color, soft: Color, modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(18.dp)
    Column(
        modifier.clip(shape).border(1.dp, Line, shape).background(CardBg).padding(14.dp)
    ) {
        Box(
            Modifier.size(34.dp).clip(CircleShape).background(soft),
            contentAlignment = Alignment.Center
        ) { Icon(icon, null, tint = tint, modifier = Modifier.size(18.dp)) }
        Spacer(Modifier.height(10.dp))
        Text(value, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Ink)
        Text(label, fontSize = 12.sp, color = Muted)
    }
}

@Composable
fun SectionTitle(text: String) {
    Text(text, fontSize = 18.sp, fontWeight = FontWeight.SemiBold, color = Ink)
}

@Composable
fun ComplaintCard(
    complaint: Complaint,
    showActions: Boolean = false,
    actions: @Composable RowScope.() -> Unit = {}
) {
    val shape = RoundedCornerShape(20.dp)
    Column(
        Modifier.fillMaxWidth().clip(shape).border(1.dp, Line, shape)
            .background(CardBg).padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier.size(44.dp).clip(RoundedCornerShape(14.dp)).background(IndigoSoft),
                contentAlignment = Alignment.Center
            ) { Icon(categoryIcon(complaint.category), null, tint = Indigo) }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(complaint.title, fontWeight = FontWeight.SemiBold, fontSize = 16.sp, color = Ink)
                Text("Room ${complaint.room}  •  ${complaint.category}", fontSize = 12.sp, color = Muted)
            }
        }
        Spacer(Modifier.height(10.dp))
        Text(complaint.description, fontSize = 14.sp, color = Muted)
        Spacer(Modifier.height(10.dp))
        StatusBadge(complaint.status)
        if (showActions) {
            Spacer(Modifier.height(10.dp))
            HorizontalDivider(color = Line)
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), content = actions)
        }
    }
}

@Composable
fun AppField(
    value: String, onChange: (String) -> Unit, label: String, icon: ImageVector,
    password: Boolean = false, minLines: Int = 1
) {
    OutlinedTextField(
        value = value,
        onValueChange = onChange,
        label = { Text(label) },
        leadingIcon = { Icon(icon, null) },
        singleLine = minLines == 1,
        minLines = minLines,
        visualTransformation = if (password) PasswordVisualTransformation() else VisualTransformation.None,
        shape = RoundedCornerShape(14.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Indigo,
            unfocusedBorderColor = Line,
            focusedLabelColor = Indigo,
            unfocusedLabelColor = Muted,
            focusedTextColor = Ink,
            unfocusedTextColor = Ink,
            cursorColor = Indigo,
            focusedLeadingIconColor = Indigo,
            unfocusedLeadingIconColor = Muted
        ),
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun PrimaryButton(text: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier.fillMaxWidth().height(52.dp)
    ) { Text(text, fontSize = 16.sp, fontWeight = FontWeight.SemiBold) }
}

@Composable
fun ErrorText(message: String?) {
    if (message != null) {
        Text(
            message, color = RoseText, fontSize = 13.sp,
            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp))
                .background(RoseSoft).padding(10.dp)
        )
    }
}

@Composable
fun EmptyState(text: String) {
    Box(Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
        Text(text, color = Muted)
    }
}