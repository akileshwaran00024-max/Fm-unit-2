package com.example.ui.screens

import android.graphics.Paint
import android.graphics.Typeface
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.AcademicCard
import com.example.ui.components.EquationBox
import com.example.ui.components.KeyValueMetricPill
import com.example.ui.components.SectionHeader
import com.example.ui.theme.BadgeHighPriorityBg
import com.example.ui.theme.BadgeHighPriorityFg
import com.example.ui.theme.FormulaMonoFont
import com.example.ui.theme.HydroAccent
import com.example.ui.theme.HydroContainer
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.PressureHighColor
import com.example.ui.theme.PressureLowColor
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SlateBorder
import com.example.ui.theme.SlateMuted
import com.example.ui.theme.SlateSurface
import com.example.ui.theme.SlateSurfaceAlt
import com.example.ui.theme.VelocityColor
import com.example.ui.viewmodel.SimulatorState
import java.util.Locale
import kotlin.math.cos
import kotlin.math.sin

private data class FlowParticle(
    var xNorm: Float, // 0f..1f
    val laneNorm: Float // -0.78f..0.78f across local half-height
)

@Composable
fun SimulatorScreen(
    state: SimulatorState,
    onVelocityChange: (Float) -> Unit,
    onRatioChange: (Float) -> Unit,
    onTogglePlay: () -> Unit,
    modifier: Modifier = Modifier
) {
    val particles = remember {
        val list = mutableListOf<FlowParticle>()
        val lanes = listOf(-0.72f, -0.44f, -0.15f, 0.15f, 0.44f, 0.72f)
        lanes.forEachIndexed { rowIdx, lane ->
            for (i in 0 until 8) {
                val offset = (i / 8f + (rowIdx % 2) * 0.06f) % 1f
                list.add(FlowParticle(offset, lane))
            }
        }
        list
    }

    var frameTick by remember { mutableLongStateOf(0L) }

    LaunchedEffect(state.isPlaying, state.inletVelocity, state.diameterRatio) {
        if (!state.isPlaying) return@LaunchedEffect
        var lastNanos = 0L
        while (true) {
            withFrameNanos { now ->
                if (lastNanos != 0L) {
                    val dt = ((now - lastNanos) / 1_000_000_000f).coerceAtMost(0.05f)
                    val ratio = state.diameterRatio
                    val v1Norm = state.inletVelocity * 0.11f
                    particles.forEach { p ->
                        val localR = venturiHalfHeightRatio(p.xNorm, ratio)
                        val areaRatioLocal = 1f / (localR * localR)
                        val speed = v1Norm * areaRatioLocal
                        p.xNorm = (p.xNorm + speed * dt) % 1f
                    }
                    frameTick++
                }
                lastNanos = now
            }
        }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("simulator_screen"),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            SectionHeader(
                eyebrow = "Interactive Bernoulli Lab • Topic 11",
                title = "Live Venturi Flow Simulator",
                subtitle = "Observe continuity acceleration (V₂ > V₁) and static pressure drop (P₂ < P₁) in real time.",
                modifier = Modifier.widthIn(max = 760.dp)
            )
        }

        // Animated Venturi Canvas Card
        item {
            AcademicCard(modifier = Modifier.widthIn(max = 760.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Water Flow (d₁ = 200 mm, P₁ = 180 kPa)",
                            style = MaterialTheme.typography.titleSmall,
                            color = NavyPrimary
                        )
                        Text(
                            text = "Particle color shifts blue → emerald as speed rises",
                            style = MaterialTheme.typography.bodySmall,
                            color = SlateMuted
                        )
                    }
                    FilledTonalButton(
                        onClick = onTogglePlay,
                        modifier = Modifier.testTag("sim_play_pause_button")
                    ) {
                        Icon(
                            imageVector = if (state.isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                            contentDescription = if (state.isPlaying) "Pause simulation" else "Play simulation"
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(if (state.isPlaying) "Pause" else "Play")
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(SlateSurface)
                        .border(1.dp, SlateBorder, RoundedCornerShape(10.dp))
                        .testTag("venturi_simulator_canvas")
                ) {
                    // Read frameTick so Compose redraws smoothly each animation frame
                    @Suppress("UNUSED_EXPRESSION")
                    frameTick

                    val w = size.width
                    val h = size.height
                    val cy = h * 0.50f
                    val maxHalf = h * 0.36f
                    val steps = 60

                    // Build top & bottom curved Venturi walls
                    val fillPath = Path()
                    val topWall = Path()
                    val botWall = Path()
                    for (i in 0..steps) {
                        val u = i.toFloat() / steps
                        val x = u * w
                        val half = maxHalf * venturiHalfHeightRatio(u, state.diameterRatio)
                        if (i == 0) {
                            fillPath.moveTo(x, cy - half)
                            topWall.moveTo(x, cy - half)
                            botWall.moveTo(x, cy + half)
                        } else {
                            fillPath.lineTo(x, cy - half)
                            topWall.lineTo(x, cy - half)
                            botWall.lineTo(x, cy + half)
                        }
                    }
                    for (i in steps downTo 0) {
                        val u = i.toFloat() / steps
                        val x = u * w
                        val half = maxHalf * venturiHalfHeightRatio(u, state.diameterRatio)
                        fillPath.lineTo(x, cy + half)
                    }
                    fillPath.close()

                    // Pressure gradient fill (high P blue at inlet, lower P cyan/rose at throat)
                    val throatAlpha = ((state.pressureDropKpa / 140f).coerceIn(0.08f, 0.55f))
                    drawPath(
                        fillPath,
                        brush = Brush.horizontalGradient(
                            0.0f to HydroContainer,
                            0.36f to PressureLowColor.copy(alpha = throatAlpha * 0.45f),
                            0.50f to HydroContainer.copy(alpha = 0.7f),
                            1.0f to HydroContainer
                        )
                    )

                    // Faint streamlines
                    listOf(-0.6f, -0.3f, 0f, 0.3f, 0.6f).forEach { lane ->
                        val sp = Path()
                        for (i in 0..steps) {
                            val u = i.toFloat() / steps
                            val x = u * w
                            val y = cy + lane * maxHalf * venturiHalfHeightRatio(u, state.diameterRatio)
                            if (i == 0) sp.moveTo(x, y) else sp.lineTo(x, y)
                        }
                        drawPath(
                            sp,
                            color = HydroAccent.copy(alpha = 0.28f),
                            style = Stroke(width = 1.6f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f)))
                        )
                    }

                    // Moving fluid particles
                    particles.forEach { p ->
                        val x = p.xNorm * w
                        val localR = venturiHalfHeightRatio(p.xNorm, state.diameterRatio)
                        val y = cy + p.laneNorm * maxHalf * localR
                        val speedRatio = (1f / (localR * localR) - 1f) / ((1f / (state.diameterRatio * state.diameterRatio)) - 1f).coerceAtLeast(0.01f)
                        val pColor = lerpColor(HydroAccent, VelocityColor, speedRatio.coerceIn(0f, 1f))
                        val streakLen = (6f + speedRatio * 14f) * (state.inletVelocity / 2f).coerceIn(0.6f, 2.0f)
                        drawLine(
                            color = pColor.copy(alpha = 0.75f),
                            start = Offset(x - streakLen, y),
                            end = Offset(x, y),
                            strokeWidth = 3.2f
                        )
                        drawCircle(color = pColor, radius = 4.2f, center = Offset(x, y))
                    }

                    // Solid pipe walls
                    drawPath(topWall, color = NavyPrimary, style = Stroke(width = 5f))
                    drawPath(botWall, color = NavyPrimary, style = Stroke(width = 5f))

                    // Labels
                    val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                        color = NavyPrimary.toArgb()
                        textSize = (w / 32f).coerceIn(22f, 34f)
                        textAlign = Paint.Align.CENTER
                        typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
                    }
                    drawContext.canvas.nativeCanvas.apply {
                        drawText("Sec (1) V₁", w * 0.12f, h * 0.10f, paint)
                        drawText("Throat (2) V₂", w * 0.37f, h * 0.10f, paint.apply { color = VelocityColor.toArgb() })
                        drawText("Outlet (3)", w * 0.87f, h * 0.10f, paint.apply { color = NavyPrimary.toArgb() })
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Sliders
                Column(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Inlet Velocity (V₁)", style = MaterialTheme.typography.labelLarge, color = NavyPrimary)
                        Text(
                            String.format(Locale.US, "%.2f m/s", state.inletVelocity),
                            fontFamily = FormulaMonoFont,
                            fontWeight = FontWeight.SemiBold,
                            color = HydroAccent
                        )
                    }
                    Slider(
                        value = state.inletVelocity,
                        onValueChange = onVelocityChange,
                        valueRange = 0.5f..4.5f,
                        colors = SliderDefaults.colors(thumbColor = NavyPrimary, activeTrackColor = HydroAccent),
                        modifier = Modifier.testTag("slider_inlet_velocity")
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Throat Ratio (d₂ / d₁)", style = MaterialTheme.typography.labelLarge, color = NavyPrimary)
                        Text(
                            String.format(Locale.US, "%.2f  (A₁/A₂ = %.2f)", state.diameterRatio, state.areaRatio),
                            fontFamily = FormulaMonoFont,
                            fontWeight = FontWeight.SemiBold,
                            color = VelocityColor
                        )
                    }
                    Slider(
                        value = state.diameterRatio,
                        onValueChange = onRatioChange,
                        valueRange = 0.35f..0.80f,
                        colors = SliderDefaults.colors(thumbColor = NavyPrimary, activeTrackColor = VelocityColor),
                        modifier = Modifier.testTag("slider_diameter_ratio")
                    )
                }
            }
        }

        // Live Static Pressure Bar Gauges + Readouts
        item {
            AcademicCard(modifier = Modifier.widthIn(max = 760.dp)) {
                Text(
                    text = "Live Static Pressure Gauges (Bernoulli Trade-Off)",
                    style = MaterialTheme.typography.titleMedium,
                    color = NavyPrimary
                )
                Spacer(modifier = Modifier.height(10.dp))

                PressureGaugeBar(
                    label = "Inlet Static Pressure (P₁)",
                    pressureKpa = state.inletPressureKpa,
                    maxPressureKpa = 200f,
                    barColor = PressureHighColor
                )
                Spacer(modifier = Modifier.height(10.dp))
                PressureGaugeBar(
                    label = "Throat Static Pressure (P₂)",
                    pressureKpa = state.throatPressureKpa,
                    maxPressureKpa = 200f,
                    barColor = PressureLowColor
                )

                if (state.cavRisk) {
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .background(BadgeHighPriorityBg)
                            .padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Outlined.WarningAmber,
                            contentDescription = "Cavitation warning",
                            tint = BadgeHighPriorityFg
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Cavitation Warning: P₂ dropped near/below vapor pressure! Reduce V₁ or widen d₂/d₁.",
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                            color = BadgeHighPriorityFg
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    KeyValueMetricPill(
                        label = "Throat Vel (V₂)",
                        value = String.format(Locale.US, "%.2f", state.throatVelocity),
                        unit = "m/s",
                        modifier = Modifier.weight(1f),
                        highlight = true
                    )
                    KeyValueMetricPill(
                        label = "ΔP (P₁ − P₂)",
                        value = String.format(Locale.US, "%.1f", state.pressureDropKpa),
                        unit = "kPa",
                        modifier = Modifier.weight(1f)
                    )
                    KeyValueMetricPill(
                        label = "Discharge (Q)",
                        value = String.format(Locale.US, "%.1f", state.dischargeLps),
                        unit = "L/s",
                        modifier = Modifier.weight(1f)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))
                EquationBox(
                    label = "LIVE ENERGY BALANCE CHECK",
                    equation = String.format(
                        Locale.US,
                        "½ρ(V₂² − V₁²) = 0.5×1000×(%.2f² − %.2f²) = %.1f kPa = ΔP",
                        state.throatVelocity, state.inletVelocity, state.pressureDropKpa
                    )
                )
            }
        }

        item { Spacer(modifier = Modifier.height(24.dp)) }
    }
}

@Composable
private fun PressureGaugeBar(
    label: String,
    pressureKpa: Float,
    maxPressureKpa: Float,
    barColor: Color
) {
    val fillFrac = (pressureKpa / maxPressureKpa).coerceIn(0f, 1f)
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = label, style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold), color = NavyPrimary)
            Text(
                text = String.format(Locale.US, "%.1f kPa", pressureKpa),
                fontFamily = FormulaMonoFont,
                fontWeight = FontWeight.SemiBold,
                fontSize = 13.sp,
                color = barColor
            )
        }
        Spacer(modifier = Modifier.height(5.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(22.dp)
                .clip(RoundedCornerShape(6.dp))
                .background(SlateSurfaceAlt)
                .border(1.dp, SlateBorder, RoundedCornerShape(6.dp))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .fillMaxWidth(fillFrac)
                    .clip(RoundedCornerShape(6.dp))
                    .background(barColor)
            )
        }
    }
}

private fun venturiHalfHeightRatio(u: Float, dRatio: Float): Float {
    // u: 0..0.15 inlet, 0.15..0.32 convergent, 0.32..0.42 throat, 0.42..0.82 divergent, 0.82..1.0 outlet
    return when {
        u < 0.15f -> 1f
        u < 0.32f -> {
            val t = (u - 0.15f) / 0.17f
            val smooth = 0.5f - 0.5f * cos(Math.PI * t).toFloat()
            1f + (dRatio - 1f) * smooth
        }
        u < 0.42f -> dRatio
        u < 0.82f -> {
            val t = (u - 0.42f) / 0.40f
            val smooth = 0.5f - 0.5f * cos(Math.PI * t).toFloat()
            dRatio + (1f - dRatio) * smooth
        }
        else -> 1f
    }
}

private fun lerpColor(a: Color, b: Color, t: Float): Color {
    val c = t.coerceIn(0f, 1f)
    return Color(
        red = a.red + (b.red - a.red) * c,
        green = a.green + (b.green - a.green) * c,
        blue = a.blue + (b.blue - a.blue) * c,
        alpha = 1f
    )
}
