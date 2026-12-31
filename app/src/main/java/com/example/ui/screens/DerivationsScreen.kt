package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.DerivationsNumericalsData
import com.example.data.PriorityBadgeType
import com.example.ui.components.AcademicCard
import com.example.ui.components.BulletRow
import com.example.ui.components.EquationBox
import com.example.ui.components.PriorityBadge
import com.example.ui.components.SectionHeader
import com.example.ui.theme.BadgeNumericalBg
import com.example.ui.theme.BadgeNumericalFg
import com.example.ui.theme.FormulaMonoFont
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SlateBorder
import com.example.ui.theme.SlateDark
import com.example.ui.theme.SlateMuted
import com.example.ui.theme.SlateSurface

@Composable
fun DerivationsScreen(
    subTab: Int,
    onSelectSubTab: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("derivations_list"),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Column(modifier = Modifier.fillMaxWidth().widthIn(max = 760.dp)) {
                SectionHeader(
                    eyebrow = "12–16 Mark University Exam Prep",
                    title = "Step-by-Step Derivations & Numericals",
                    subtitle = "Switch between complete mathematical derivations and worked problems."
                )
                Spacer(modifier = Modifier.height(10.dp))
                SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                    SegmentedButton(
                        selected = subTab == 0,
                        onClick = { onSelectSubTab(0) },
                        shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
                        colors = SegmentedButtonDefaults.colors(
                            activeContainerColor = NavyPrimary,
                            activeContentColor = PureWhite
                        ),
                        modifier = Modifier.testTag("derivations_subtab_0")
                    ) {
                        Text("Derivations (4)")
                    }
                    SegmentedButton(
                        selected = subTab == 1,
                        onClick = { onSelectSubTab(1) },
                        shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
                        colors = SegmentedButtonDefaults.colors(
                            activeContainerColor = NavyPrimary,
                            activeContentColor = PureWhite
                        ),
                        modifier = Modifier.testTag("derivations_subtab_1")
                    ) {
                        Text("Numericals (4)")
                    }
                }
            }
        }

        if (subTab == 0) {
            items(DerivationsNumericalsData.derivations, key = { it.id }) { deriv ->
                AcademicCard(modifier = Modifier.widthIn(max = 760.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        PriorityBadge(PriorityBadgeType.DERIVATION)
                        Text(
                            text = deriv.marks,
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                            color = SlateMuted
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(deriv.title, style = MaterialTheme.typography.titleLarge, color = NavyPrimary)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(deriv.objective, style = MaterialTheme.typography.bodySmall, color = SlateMuted)

                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Assumptions", style = MaterialTheme.typography.labelLarge, color = NavyPrimary)
                    deriv.assumptions.forEach { BulletRow(it) }

                    Spacer(modifier = Modifier.height(10.dp))
                    deriv.steps.forEach { (stepTitle, stepBody) ->
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(SlateSurface)
                                .border(1.dp, SlateBorder, RoundedCornerShape(8.dp))
                                .padding(10.dp)
                        ) {
                            Text(
                                text = stepTitle,
                                style = MaterialTheme.typography.labelLarge,
                                color = NavyPrimary
                            )
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = stepBody,
                                fontFamily = FormulaMonoFont,
                                fontSize = 12.sp,
                                lineHeight = 18.sp,
                                color = SlateDark
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    EquationBox(equation = deriv.finalResult, label = "FINAL RESULT")
                }
            }
        } else {
            items(DerivationsNumericalsData.solvedNumericals, key = { it.id }) { num ->
                AcademicCard(modifier = Modifier.widthIn(max = 760.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        PriorityBadge(PriorityBadgeType.NUMERICAL)
                        Text(
                            text = num.marks,
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                            color = SlateMuted
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(num.title, style = MaterialTheme.typography.titleLarge, color = NavyPrimary)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = num.statement,
                        style = MaterialTheme.typography.bodyMedium,
                        color = SlateDark
                    )

                    Spacer(modifier = Modifier.height(8.dp))
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .background(SlateSurface)
                            .border(1.dp, SlateBorder, RoundedCornerShape(8.dp))
                            .padding(10.dp)
                    ) {
                        Text("Given Data", style = MaterialTheme.typography.labelLarge, color = NavyPrimary)
                        num.givenData.forEach {
                            Text(
                                text = "• $it",
                                fontFamily = FormulaMonoFont,
                                fontSize = 12.sp,
                                color = SlateDark
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    num.solutionSteps.forEach { (stepTitle, stepBody) ->
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .border(1.dp, SlateBorder, RoundedCornerShape(8.dp))
                                .padding(10.dp)
                        ) {
                            Text(stepTitle, style = MaterialTheme.typography.labelLarge, color = NavyPrimary)
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = stepBody,
                                fontFamily = FormulaMonoFont,
                                fontSize = 12.sp,
                                lineHeight = 18.sp,
                                color = SlateDark
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .background(BadgeNumericalBg)
                            .border(1.dp, BadgeNumericalFg.copy(alpha = 0.25f), RoundedCornerShape(8.dp))
                            .padding(10.dp)
                    ) {
                        Text("ANSWER", style = MaterialTheme.typography.labelSmall, color = BadgeNumericalFg)
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = num.finalAnswer,
                            fontFamily = FormulaMonoFont,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 12.5.sp,
                            color = BadgeNumericalFg
                        )
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(24.dp)) }
    }
}
