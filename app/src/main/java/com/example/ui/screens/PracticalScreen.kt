package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ExamBankData
import com.example.ui.components.AcademicCard
import com.example.ui.components.AerofoilDiagram
import com.example.ui.components.AtomizerDiagram
import com.example.ui.components.BulletRow
import com.example.ui.components.CarburetorDiagram
import com.example.ui.components.EquationBox
import com.example.ui.components.SectionHeader
import com.example.ui.theme.FormulaMonoFont
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SlateBorder
import com.example.ui.theme.SlateDark
import com.example.ui.theme.SlateMuted
import com.example.ui.theme.SlateSurface

@Composable
fun PracticalScreen(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("practical_screen"),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            SectionHeader(
                eyebrow = "Topic 10 • Lab Manual Summary",
                title = "Venturimeter Cd Experiment",
                subtitle = "Aim, apparatus, procedure, formulas, sample observations, model calculation & viva.",
                modifier = Modifier.widthIn(max = 760.dp)
            )
        }

        item {
            AcademicCard(modifier = Modifier.widthIn(max = 760.dp)) {
                Text("Aim & Apparatus", style = MaterialTheme.typography.titleMedium, color = NavyPrimary)
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    "Aim: To calibrate a horizontal Venturimeter and determine its Coefficient of Discharge (Cd).",
                    style = MaterialTheme.typography.bodyMedium,
                    color = SlateDark
                )
                Spacer(modifier = Modifier.height(6.dp))
                BulletRow("Venturimeter rig (d₁ = 50 mm, d₂ = 25 mm) with centrifugal pump & control valve")
                BulletRow("U-tube mercury differential manometer (Sm = 13.6) with air-bleed cocks")
                BulletRow("Measuring/collecting tank (Area A = 0.15 m²) with piezometer scale & stopwatch")

                Spacer(modifier = Modifier.height(10.dp))
                Text("Procedure", style = MaterialTheme.typography.titleMedium, color = NavyPrimary)
                Spacer(modifier = Modifier.height(4.dp))
                BulletRow("1. Note inlet dia (d₁), throat dia (d₂), and collecting tank area (A).")
                BulletRow("2. Prime pump, open delivery valve, and bleed trapped air from manometer limbs.")
                BulletRow("3. Adjust flow to a steady rate and record mercury deflection x = |h₁ − h₂|.")
                BulletRow("4. Close tank outlet valve and time a fixed water rise R (e.g., 10 cm) using a stopwatch.")
                BulletRow("5. Repeat for 5 different discharge rates by throttling the outlet valve.")

                Spacer(modifier = Modifier.height(10.dp))
                EquationBox(
                    label = "LAB FORMULAS",
                    equation = "h = x(Sm/S − 1)  [m]\nQth = [a₁a₂ / √(a₁² − a₂²)] · √(2gh)\nQact = (A · R) / t   ⇒   Cd = Qact / Qth"
                )
            }
        }

        // Sample Observation Table
        item {
            AcademicCard(modifier = Modifier.widthIn(max = 760.dp)) {
                Text("Sample Observation Table", style = MaterialTheme.typography.titleMedium, color = NavyPrimary)
                Text(
                    "d₁ = 50 mm, d₂ = 25 mm, Tank A = 0.15 m², Sm = 13.6, S = 1.0",
                    style = MaterialTheme.typography.bodySmall,
                    color = SlateMuted
                )
                Spacer(modifier = Modifier.height(8.dp))
                val scroll = rememberScrollState()
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .border(1.dp, SlateBorder, RoundedCornerShape(8.dp))
                        .horizontalScroll(scroll)
                ) {
                    val cols = listOf("S.No", "x (cm)", "h (m)", "R (cm)", "t (s)", "Qth (L/s)", "Qact (L/s)", "Cd")
                    val widths = listOf(52.dp, 68.dp, 68.dp, 68.dp, 64.dp, 82.dp, 86.dp, 68.dp)
                    Row(Modifier.background(NavyPrimary).padding(vertical = 8.dp)) {
                        cols.forEachIndexed { idx, c ->
                            Text(c, modifier = Modifier.width(widths[idx]).padding(horizontal = 6.dp), style = MaterialTheme.typography.labelSmall, color = PureWhite)
                        }
                    }
                    ExamBankData.labObservations.forEachIndexed { rIdx, row ->
                        val bg = if (rIdx % 2 == 0) PureWhite else SlateSurface
                        val vals = listOf(row.sNo.toString(), row.xCm, row.hM, row.riseCm, row.timeSec, row.qThLps, row.qActLps, row.cd)
                        Row(Modifier.background(bg).padding(vertical = 7.dp)) {
                            vals.forEachIndexed { idx, v ->
                                Text(
                                    text = v,
                                    modifier = Modifier.width(widths[idx]).padding(horizontal = 6.dp),
                                    fontFamily = FormulaMonoFont,
                                    fontSize = 11.5.sp,
                                    fontWeight = if (idx == 7) FontWeight.SemiBold else FontWeight.Normal,
                                    color = if (idx == 7) NavyPrimary else SlateDark
                                )
                            }
                        }
                        if (rIdx < ExamBankData.labObservations.lastIndex) HorizontalDivider(color = SlateBorder, thickness = 0.5.dp)
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                EquationBox(
                    label = "MODEL CALCULATION (TRIAL 1)",
                    equation = "h = 0.04×(13.6−1) = 0.504 m\na₁ = 1.9635×10⁻³ m², a₂ = 4.9087×10⁻⁴ m²\nQth = 1.594 L/s  |  Qact = 0.15×0.10/9.7 = 1.546 L/s\nCd = 1.546 / 1.594 = 0.970   (Mean Cd = 0.975)"
                )
            }
        }

        // 5 Viva Questions
        item {
            AcademicCard(modifier = Modifier.widthIn(max = 760.dp)) {
                Text("5 Important Viva-Voce Questions", style = MaterialTheme.typography.titleMedium, color = NavyPrimary)
                Spacer(modifier = Modifier.height(6.dp))
                ExamBankData.vivaQuestions.forEach { qa ->
                    Column(modifier = Modifier.padding(vertical = 5.dp)) {
                        Text(
                            "Q${qa.number}. ${qa.question}",
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                            color = NavyPrimary
                        )
                        Text(qa.answer, style = MaterialTheme.typography.bodySmall, color = SlateDark)
                    }
                    if (qa.number < ExamBankData.vivaQuestions.size) HorizontalDivider(color = SlateBorder, thickness = 0.5.dp)
                }
            }
        }

        // Activity Component: Bernoulli Engineering Applications
        item {
            Spacer(modifier = Modifier.height(6.dp))
            SectionHeader(
                eyebrow = "Topic 11 • Activity Component",
                title = "Bernoulli Engineering Applications",
                subtitle = "Illustrated real-world systems converting flow speed into pressure difference.",
                modifier = Modifier.widthIn(max = 760.dp)
            )
        }

        items(ExamBankData.bernoulliApps, key = { it.id }) { app ->
            AcademicCard(modifier = Modifier.widthIn(max = 760.dp)) {
                Text(app.title, style = MaterialTheme.typography.titleMedium, color = NavyPrimary)
                Text(app.subtitle, style = MaterialTheme.typography.bodySmall, color = SlateMuted)
                Spacer(modifier = Modifier.height(8.dp))
                when (app.id) {
                    "aerofoil" -> AerofoilDiagram()
                    "carburetor" -> CarburetorDiagram()
                    "atomizer" -> AtomizerDiagram()
                }
                Spacer(modifier = Modifier.height(8.dp))
                app.principleSteps.forEach { BulletRow(it) }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    "Note: ${app.realWorldNote}",
                    style = MaterialTheme.typography.labelSmall,
                    color = SlateMuted
                )
            }
        }

        item { Spacer(modifier = Modifier.height(24.dp)) }
    }
}
