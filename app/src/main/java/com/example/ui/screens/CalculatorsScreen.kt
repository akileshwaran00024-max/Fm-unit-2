package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.ui.components.AcademicCard
import com.example.ui.components.EquationBox
import com.example.ui.components.KeyValueMetricPill
import com.example.ui.components.SectionHeader
import com.example.ui.theme.BadgeHighPriorityBg
import com.example.ui.theme.BadgeHighPriorityFg
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.PureWhite
import com.example.ui.viewmodel.FlowMeterInputs
import com.example.ui.viewmodel.FlowMeterResult
import com.example.ui.viewmodel.PipeBendInputs
import com.example.ui.viewmodel.PipeBendResult
import java.util.Locale

@Composable
fun CalculatorsScreen(
    flowInputs: FlowMeterInputs,
    flowResult: FlowMeterResult,
    onFlowInputChange: ((FlowMeterInputs) -> FlowMeterInputs) -> Unit,
    onMeterTypeChange: (Boolean) -> Unit,
    bendInputs: PipeBendInputs,
    bendResult: PipeBendResult,
    onBendInputChange: ((PipeBendInputs) -> PipeBendInputs) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("calculators_screen"),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            SectionHeader(
                eyebrow = "Verified Unit 2 Solvers",
                title = "Interactive Engineering Calculators",
                subtitle = "Cross-check your homework and exam numerical answers instantaneously.",
                modifier = Modifier.widthIn(max = 760.dp)
            )
        }

        // Calculator 1: Venturimeter & Orifice Meter
        item {
            AcademicCard(modifier = Modifier.widthIn(max = 760.dp)) {
                Text(
                    text = "1. Venturimeter & Orifice Meter Calculator",
                    style = MaterialTheme.typography.titleLarge,
                    color = NavyPrimary
                )
                Spacer(modifier = Modifier.height(8.dp))
                SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                    SegmentedButton(
                        selected = !flowInputs.isOrifice,
                        onClick = { onMeterTypeChange(false) },
                        shape = SegmentedButtonDefaults.itemShape(0, 2),
                        colors = SegmentedButtonDefaults.colors(
                            activeContainerColor = NavyPrimary,
                            activeContentColor = PureWhite
                        ),
                        modifier = Modifier.testTag("calc_mode_venturi")
                    ) { Text("Venturimeter") }
                    SegmentedButton(
                        selected = flowInputs.isOrifice,
                        onClick = { onMeterTypeChange(true) },
                        shape = SegmentedButtonDefaults.itemShape(1, 2),
                        colors = SegmentedButtonDefaults.colors(
                            activeContainerColor = NavyPrimary,
                            activeContentColor = PureWhite
                        ),
                        modifier = Modifier.testTag("calc_mode_orifice")
                    ) { Text("Orifice Meter") }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    NumericField("Inlet d₁ (mm)", flowInputs.d1Mm, { v -> onFlowInputChange { it.copy(d1Mm = v) } }, Modifier.weight(1f), "input_d1")
                    NumericField(if (flowInputs.isOrifice) "Orifice d₀ (mm)" else "Throat d₂ (mm)", flowInputs.d2Mm, { v -> onFlowInputChange { it.copy(d2Mm = v) } }, Modifier.weight(1f), "input_d2")
                }
                Spacer(modifier = Modifier.height(8.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    NumericField("Manometer x (mm)", flowInputs.xMm, { v -> onFlowInputChange { it.copy(xMm = v) } }, Modifier.weight(1f), "input_x")
                    NumericField("Mano. SG (Sm)", flowInputs.sm, { v -> onFlowInputChange { it.copy(sm = v) } }, Modifier.weight(1f), "input_sm")
                }
                Spacer(modifier = Modifier.height(8.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    NumericField("Fluid SG (S)", flowInputs.s, { v -> onFlowInputChange { it.copy(s = v) } }, Modifier.weight(1f), "input_s")
                    NumericField("Coeff. (Cd)", flowInputs.cd, { v -> onFlowInputChange { it.copy(cd = v) } }, Modifier.weight(1f), "input_cd")
                }

                Spacer(modifier = Modifier.height(12.dp))
                if (flowResult.isValid) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        KeyValueMetricPill("Head (h)", String.format(Locale.US, "%.3f", flowResult.headM), "m", Modifier.weight(1f))
                        KeyValueMetricPill("Qth", String.format(Locale.US, "%.4f", flowResult.qThM3s), "m³/s", Modifier.weight(1f))
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        KeyValueMetricPill("Actual Qact", String.format(Locale.US, "%.4f", flowResult.qActM3s), "m³/s", Modifier.weight(1f), highlight = true)
                        KeyValueMetricPill("Discharge", String.format(Locale.US, "%.2f", flowResult.qActLps), "L/s", Modifier.weight(1f), highlight = true)
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    EquationBox(
                        label = "MEAN VELOCITIES",
                        equation = String.format(Locale.US, "V₁ = %.2f m/s   |   V₂ = %.2f m/s", flowResult.v1, flowResult.v2)
                    )
                } else {
                    ErrorBanner(flowResult.errorMsg ?: "Invalid input")
                }
            }
        }

        // Calculator 2: Horizontal Reducing Pipe Bend Force Calculator
        item {
            AcademicCard(modifier = Modifier.widthIn(max = 760.dp)) {
                Text(
                    text = "2. Pipe Bend Force Calculator",
                    style = MaterialTheme.typography.titleLarge,
                    color = NavyPrimary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Horizontal reducing bend deflecting flow upward by angle θ (ignores friction loss).",
                    style = MaterialTheme.typography.bodySmall,
                    color = NavyPrimary.copy(alpha = 0.7f)
                )
                Spacer(modifier = Modifier.height(10.dp))

                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    NumericField("Discharge Q (m³/s)", bendInputs.qM3s, { v -> onBendInputChange { it.copy(qM3s = v) } }, Modifier.weight(1f), "bend_q")
                    NumericField("Inlet p₁ (kPa)", bendInputs.p1Kpa, { v -> onBendInputChange { it.copy(p1Kpa = v) } }, Modifier.weight(1f), "bend_p1")
                }
                Spacer(modifier = Modifier.height(8.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    NumericField("Inlet d₁ (mm)", bendInputs.d1Mm, { v -> onBendInputChange { it.copy(d1Mm = v) } }, Modifier.weight(1f), "bend_d1")
                    NumericField("Outlet d₂ (mm)", bendInputs.d2Mm, { v -> onBendInputChange { it.copy(d2Mm = v) } }, Modifier.weight(1f), "bend_d2")
                }
                Spacer(modifier = Modifier.height(8.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    NumericField("Bend Angle θ (°)", bendInputs.thetaDeg, { v -> onBendInputChange { it.copy(thetaDeg = v) } }, Modifier.weight(1f), "bend_theta")
                    NumericField("Density ρ (kg/m³)", bendInputs.density, { v -> onBendInputChange { it.copy(density = v) } }, Modifier.weight(1f), "bend_rho")
                }

                Spacer(modifier = Modifier.height(12.dp))
                if (bendResult.isValid) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        KeyValueMetricPill("V₁", String.format(Locale.US, "%.2f", bendResult.v1), "m/s", Modifier.weight(1f))
                        KeyValueMetricPill("V₂", String.format(Locale.US, "%.2f", bendResult.v2), "m/s", Modifier.weight(1f))
                        KeyValueMetricPill("p₂ (Bernoulli)", String.format(Locale.US, "%.2f", bendResult.p2Kpa), "kPa", Modifier.weight(1f))
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        KeyValueMetricPill("Fx (on bend)", String.format(Locale.US, "%.2f", bendResult.fxN / 1000.0), "kN", Modifier.weight(1f))
                        KeyValueMetricPill("Fy (on bend)", String.format(Locale.US, "%.2f", bendResult.fyN / 1000.0), "kN", Modifier.weight(1f))
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        KeyValueMetricPill("Resultant FR", String.format(Locale.US, "%.2f", bendResult.frN / 1000.0), "kN", Modifier.weight(1f), highlight = true)
                        KeyValueMetricPill("Direction α", String.format(Locale.US, "%.2f°", bendResult.alphaDeg), "w.r.t x", Modifier.weight(1f), highlight = true)
                    }
                } else {
                    ErrorBanner(bendResult.errorMsg ?: "Invalid input")
                }
            }
        }

        item { Spacer(modifier = Modifier.height(24.dp)) }
    }
}

@Composable
private fun NumericField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    tag: String
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label, maxLines = 1) },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
        modifier = modifier.testTag(tag)
    )
}

@Composable
private fun ErrorBanner(message: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(BadgeHighPriorityBg)
            .padding(10.dp)
    ) {
        Text(
            text = message,
            style = MaterialTheme.typography.bodySmall,
            color = BadgeHighPriorityFg
        )
    }
}
