package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ComparisonTableData
import com.example.data.PriorityBadgeType
import com.example.ui.theme.BadgeDerivationBg
import com.example.ui.theme.BadgeDerivationFg
import com.example.ui.theme.BadgeHighPriorityBg
import com.example.ui.theme.BadgeHighPriorityFg
import com.example.ui.theme.BadgeNumericalBg
import com.example.ui.theme.BadgeNumericalFg
import com.example.ui.theme.FormulaMonoFont
import com.example.ui.theme.HydroContainer
import com.example.ui.theme.NavyContainer
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.OnHydroContainer
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SlateBorder
import com.example.ui.theme.SlateDark
import com.example.ui.theme.SlateMuted
import com.example.ui.theme.SlateSurface
import com.example.ui.theme.SlateSurfaceAlt

@Composable
fun SectionHeader(
    eyebrow: String,
    title: String,
    subtitle: String? = null,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = eyebrow.uppercase(),
            style = MaterialTheme.typography.labelSmall.copy(
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 1.2.sp
            ),
            color = MaterialTheme.colorScheme.secondary
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.headlineMedium,
            color = NavyPrimary
        )
        if (!subtitle.isNullOrBlank()) {
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = SlateMuted
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        HorizontalDivider(color = SlateBorder, thickness = 1.dp)
    }
}

@Composable
fun PriorityBadge(badge: PriorityBadgeType, modifier: Modifier = Modifier) {
    val (bg, fg) = when (badge) {
        PriorityBadgeType.HIGH_PRIORITY -> BadgeHighPriorityBg to BadgeHighPriorityFg
        PriorityBadgeType.DERIVATION -> BadgeDerivationBg to BadgeDerivationFg
        PriorityBadgeType.NUMERICAL -> BadgeNumericalBg to BadgeNumericalFg
        PriorityBadgeType.CONCEPT -> HydroContainer to OnHydroContainer
    }
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(4.dp))
            .background(bg)
            .padding(horizontal = 7.dp, vertical = 3.dp)
    ) {
        Text(
            text = badge.label,
            style = MaterialTheme.typography.labelSmall.copy(
                fontSize = 10.sp,
                fontWeight = FontWeight.SemiBold
            ),
            color = fg
        )
    }
}

@Composable
fun AcademicCard(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        color = PureWhite,
        border = BorderStroke(1.dp, SlateBorder),
        shadowElevation = 0.dp
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            content = content
        )
    }
}

@Composable
fun EquationBox(
    equation: String,
    modifier: Modifier = Modifier,
    label: String? = null
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(NavyContainer)
            .border(1.dp, NavyPrimary.copy(alpha = 0.16f), RoundedCornerShape(8.dp))
            .padding(horizontal = 12.dp, vertical = 10.dp)
    ) {
        if (!label.isNullOrBlank()) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = SlateMuted
            )
            Spacer(modifier = Modifier.height(3.dp))
        }
        Text(
            text = equation,
            fontFamily = FormulaMonoFont,
            fontWeight = FontWeight.Medium,
            fontSize = 12.5.sp,
            lineHeight = 19.sp,
            color = NavyPrimary
        )
    }
}

@Composable
fun BulletRow(text: String, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 3.dp),
        verticalAlignment = Alignment.Top
    ) {
        Box(
            modifier = Modifier
                .padding(top = 7.dp)
                .size(5.dp)
                .clip(RoundedCornerShape(3.dp))
                .background(MaterialTheme.colorScheme.secondary)
        )
        Spacer(modifier = Modifier.width(10.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = SlateDark
        )
    }
}

@Composable
fun ComparisonTableCard(
    table: ComparisonTableData,
    modifier: Modifier = Modifier
) {
    val colCount = table.headers.size
    val colWidth = if (colCount >= 4) 150.dp else 140.dp
    val scrollState = rememberScrollState()

    AcademicCard(modifier = modifier) {
        Text(
            text = table.title,
            style = MaterialTheme.typography.titleMedium,
            color = NavyPrimary
        )
        Spacer(modifier = Modifier.height(10.dp))
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
                .border(1.dp, SlateBorder, RoundedCornerShape(8.dp))
                .horizontalScroll(scrollState)
        ) {
            // Header Row
            Row(
                modifier = Modifier
                    .background(NavyPrimary)
                    .padding(vertical = 8.dp)
            ) {
                table.headers.forEachIndexed { idx, header ->
                    Text(
                        text = header,
                        modifier = Modifier
                            .width(if (idx == 0) 118.dp else colWidth)
                            .padding(horizontal = 10.dp),
                        style = MaterialTheme.typography.labelLarge,
                        color = PureWhite
                    )
                }
            }
            // Data Rows
            table.rows.forEachIndexed { rIdx, row ->
                val bg = if (rIdx % 2 == 0) PureWhite else SlateSurface
                Row(
                    modifier = Modifier
                        .background(bg)
                        .padding(vertical = 8.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    row.forEachIndexed { cIdx, cell ->
                        Text(
                            text = cell,
                            modifier = Modifier
                                .width(if (cIdx == 0) 118.dp else colWidth)
                                .padding(horizontal = 10.dp),
                            style = if (cIdx == 0) {
                                MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold)
                            } else {
                                MaterialTheme.typography.bodySmall
                            },
                            color = if (cIdx == 0) NavyPrimary else SlateDark
                        )
                    }
                }
                if (rIdx < table.rows.lastIndex) {
                    HorizontalDivider(color = SlateBorder, thickness = 0.5.dp)
                }
            }
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Swipe horizontally to view all columns",
            style = MaterialTheme.typography.labelSmall,
            color = SlateMuted
        )
    }
}

@Composable
fun KeyValueMetricPill(
    label: String,
    value: String,
    unit: String,
    modifier: Modifier = Modifier,
    highlight: Boolean = false
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .background(if (highlight) NavyPrimary else SlateSurfaceAlt)
            .border(1.dp, if (highlight) NavyPrimary else SlateBorder, RoundedCornerShape(8.dp))
            .padding(horizontal = 10.dp, vertical = 8.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = if (highlight) PureWhite.copy(alpha = 0.78f) else SlateMuted
        )
        Spacer(modifier = Modifier.height(2.dp))
        Row(verticalAlignment = Alignment.Bottom) {
            Text(
                text = value,
                fontFamily = FormulaMonoFont,
                fontWeight = FontWeight.SemiBold,
                fontSize = 15.sp,
                color = if (highlight) PureWhite else NavyPrimary
            )
            if (unit.isNotEmpty()) {
                Spacer(modifier = Modifier.width(3.dp))
                Text(
                    text = unit,
                    style = MaterialTheme.typography.labelSmall,
                    color = if (highlight) PureWhite.copy(alpha = 0.85f) else SlateMuted,
                    modifier = Modifier.padding(bottom = 1.dp)
                )
            }
        }
    }
}
