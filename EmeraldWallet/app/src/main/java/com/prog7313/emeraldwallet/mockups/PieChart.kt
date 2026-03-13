package com.prog7313.emeraldwallet.mockups

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.prog7313.emeraldwallet.ui.theme.Emerald

@Composable
fun PieChart() {

    val values = listOf(40f, 25f, 20f, 15f)

    val colors = listOf(
        Emerald,
        Color(0xFF42A5F5),
        Color(0xFFFFA726),
        Color(0xFFAB47BC)
    )

    Canvas(
        modifier = Modifier
            .size(200.dp)
    ) {

        var startAngle = -90f

        values.forEachIndexed { index, value ->

            val sweep = value / values.sum() * 360f

            drawArc(
                color = colors[index],
                startAngle = startAngle,
                sweepAngle = sweep,
                useCenter = true
            )

            startAngle += sweep
        }
    }
}
