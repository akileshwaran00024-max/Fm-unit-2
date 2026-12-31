package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.Architecture
import androidx.compose.material.icons.outlined.Calculate
import androidx.compose.material.icons.outlined.Code
import androidx.compose.material.icons.outlined.Functions
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Print
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.outlined.Science
import androidx.compose.material.icons.outlined.Speed
import androidx.compose.material.icons.outlined.Timeline
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.StudyTab
import com.example.ui.screens.CalculatorsScreen
import com.example.ui.screens.CheatSheetScreen
import com.example.ui.screens.ConceptsScreen
import com.example.ui.screens.DerivationsScreen
import com.example.ui.screens.DiagramsScreen
import com.example.ui.screens.ExamBankScreen
import com.example.ui.screens.HtmlGuideScreen
import com.example.ui.screens.PracticalScreen
import com.example.ui.screens.SimulatorScreen
import com.example.ui.theme.FluidMechTheme
import com.example.ui.theme.HydroAccent
import com.example.ui.theme.NavyContainer
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SlateBorder
import com.example.ui.theme.SlateMuted
import com.example.ui.theme.SlateSurface
import com.example.ui.viewmodel.StudyViewModel
import com.example.util.PrintHelper

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FluidMechTheme {
                FluidMechStudyApp()
            }
        }
    }
}

private fun StudyTab.icon(): ImageVector = when (this) {
    StudyTab.CHEAT_SHEET -> Icons.Outlined.Functions
    StudyTab.CONCEPTS -> Icons.Outlined.MenuBook
    StudyTab.DIAGRAMS -> Icons.Outlined.Architecture
    StudyTab.SIMULATOR -> Icons.Outlined.Speed
    StudyTab.DERIVATIONS -> Icons.Outlined.Timeline
    StudyTab.CALCULATORS -> Icons.Outlined.Calculate
    StudyTab.PRACTICAL -> Icons.Outlined.Science
    StudyTab.EXAM_BANK -> Icons.Outlined.Quiz
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FluidMechStudyApp(viewModel: StudyViewModel = viewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = PureWhite,
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = NavyPrimary,
                    titleContentColor = PureWhite,
                    actionIconContentColor = PureWhite,
                    navigationIconContentColor = PureWhite
                ),
                navigationIcon = {
                    if (state.showHtmlGuide) {
                        IconButton(
                            onClick = { viewModel.setShowHtmlGuide(false) },
                            modifier = Modifier.testTag("html_back_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = stringResource(R.string.action_back)
                            )
                        }
                    }
                },
                title = {
                    Column {
                        Text(
                            text = if (state.showHtmlGuide) "Standalone HTML5 Guide"
                            else "${stringResource(R.string.course_code)} • Unit 2",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = stringResource(R.string.unit_subtitle),
                            style = MaterialTheme.typography.labelSmall,
                            color = PureWhite.copy(alpha = 0.78f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = { viewModel.setShowHtmlGuide(!state.showHtmlGuide) },
                        modifier = Modifier.testTag("toggle_html_view_button")
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Code,
                            contentDescription = stringResource(R.string.action_view_html)
                        )
                    }
                    IconButton(
                        onClick = { PrintHelper.printStudyGuide(context) },
                        modifier = Modifier.testTag("print_pdf_button")
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Print,
                            contentDescription = stringResource(R.string.action_print_pdf)
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(PureWhite)
        ) {
            if (state.showHtmlGuide) {
                HtmlGuideScreen(onBack = { viewModel.setShowHtmlGuide(false) })
            } else {
                BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                    val isWideScreen = maxWidth >= 840.dp
                    val tabs = StudyTab.entries

                    if (isWideScreen) {
                        Row(modifier = Modifier.fillMaxSize()) {
                            NavigationRail(
                                containerColor = SlateSurface,
                                modifier = Modifier.fillMaxHeight()
                            ) {
                                Spacer(modifier = Modifier.width(4.dp))
                                tabs.forEach { tab ->
                                    NavigationRailItem(
                                        selected = state.selectedTab == tab,
                                        onClick = { viewModel.selectTab(tab) },
                                        icon = {
                                            Icon(
                                                imageVector = tab.icon(),
                                                contentDescription = tab.fullTitle
                                            )
                                        },
                                        label = { Text(tab.shortTitle, maxLines = 1) },
                                        colors = NavigationRailItemDefaults.colors(
                                            selectedIconColor = NavyPrimary,
                                            selectedTextColor = NavyPrimary,
                                            indicatorColor = NavyContainer,
                                            unselectedIconColor = SlateMuted,
                                            unselectedTextColor = SlateMuted
                                        ),
                                        modifier = Modifier.testTag("rail_tab_${tab.name.lowercase()}")
                                    )
                                }
                            }
                            Box(modifier = Modifier.weight(1f).fillMaxHeight()) {
                                ActiveTabContent(state = state, viewModel = viewModel)
                            }
                        }
                    } else {
                        Column(modifier = Modifier.fillMaxSize()) {
                            ScrollableTabRow(
                                selectedTabIndex = tabs.indexOf(state.selectedTab),
                                containerColor = SlateSurface,
                                contentColor = NavyPrimary,
                                edgePadding = 8.dp,
                                indicator = { tabPositions ->
                                    val idx = tabs.indexOf(state.selectedTab)
                                    TabRowDefaults.SecondaryIndicator(
                                        modifier = Modifier.tabIndicatorOffset(tabPositions[idx]),
                                        height = 3.dp,
                                        color = HydroAccent
                                    )
                                },
                                divider = { HorizontalDivider(color = SlateBorder, thickness = 1.dp) }
                            ) {
                                tabs.forEach { tab ->
                                    val selected = state.selectedTab == tab
                                    Tab(
                                        selected = selected,
                                        onClick = { viewModel.selectTab(tab) },
                                        text = {
                                            Text(
                                                text = tab.shortTitle,
                                                style = MaterialTheme.typography.labelLarge.copy(
                                                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                                                ),
                                                color = if (selected) NavyPrimary else SlateMuted,
                                                maxLines = 1
                                            )
                                        },
                                        icon = {
                                            Icon(
                                                imageVector = tab.icon(),
                                                contentDescription = tab.fullTitle,
                                                tint = if (selected) HydroAccent else SlateMuted
                                            )
                                        },
                                        modifier = Modifier.testTag("tab_${tab.name.lowercase()}")
                                    )
                                }
                            }
                            Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
                                ActiveTabContent(state = state, viewModel = viewModel)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ActiveTabContent(
    state: com.example.ui.viewmodel.StudyUiState,
    viewModel: StudyViewModel
) {
    when (state.selectedTab) {
        StudyTab.CHEAT_SHEET -> CheatSheetScreen(
            selectedFilter = state.formulaCategoryFilter,
            onSelectFilter = viewModel::setFormulaFilter
        )
        StudyTab.CONCEPTS -> ConceptsScreen()
        StudyTab.DIAGRAMS -> DiagramsScreen()
        StudyTab.SIMULATOR -> SimulatorScreen(
            state = state.simulator,
            onVelocityChange = viewModel::updateInletVelocity,
            onRatioChange = viewModel::updateDiameterRatio,
            onTogglePlay = viewModel::toggleSimulatorPlaying
        )
        StudyTab.DERIVATIONS -> DerivationsScreen(
            subTab = state.derivationsSubTab,
            onSelectSubTab = viewModel::setDerivationsSubTab
        )
        StudyTab.CALCULATORS -> CalculatorsScreen(
            flowInputs = state.flowMeterInputs,
            flowResult = state.flowMeterResult,
            onFlowInputChange = viewModel::updateFlowMeterInputs,
            onMeterTypeChange = viewModel::setMeterType,
            bendInputs = state.pipeBendInputs,
            bendResult = state.pipeBendResult,
            onBendInputChange = viewModel::updatePipeBendInputs
        )
        StudyTab.PRACTICAL -> PracticalScreen()
        StudyTab.EXAM_BANK -> ExamBankScreen(
            subTab = state.examSubTab,
            onSelectSubTab = viewModel::setExamSubTab,
            selections = state.mcqSelections,
            revealed = state.mcqRevealed,
            onSelectOption = viewModel::selectMcqOption,
            onResetMcqs = viewModel::resetMcqs
        )
    }
}
