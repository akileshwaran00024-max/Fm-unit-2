package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.example.data.StudyTab
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt

data class FlowMeterInputs(
    val d1Mm: String = "200",
    val d2Mm: String = "100",
    val xMm: String = "250",
    val sm: String = "13.6",
    val s: String = "1.0",
    val cd: String = "0.98",
    val isOrifice: Boolean = false
)

data class FlowMeterResult(
    val isValid: Boolean = false,
    val errorMsg: String? = null,
    val headM: Double = 0.0,
    val qThM3s: Double = 0.0,
    val qActM3s: Double = 0.0,
    val qActLps: Double = 0.0,
    val v1: Double = 0.0,
    val v2: Double = 0.0
)

data class PipeBendInputs(
    val qM3s: String = "0.10",
    val d1Mm: String = "300",
    val d2Mm: String = "150",
    val p1Kpa: String = "200",
    val thetaDeg: String = "45",
    val density: String = "1000"
)

data class PipeBendResult(
    val isValid: Boolean = false,
    val errorMsg: String? = null,
    val v1: Double = 0.0,
    val v2: Double = 0.0,
    val p2Kpa: Double = 0.0,
    val fxN: Double = 0.0,
    val fyN: Double = 0.0,
    val frN: Double = 0.0,
    val alphaDeg: Double = 0.0
)

data class SimulatorState(
    val inletVelocity: Float = 2.0f, // m/s (0.5 to 5.0)
    val diameterRatio: Float = 0.50f, // d2/d1 (0.35 to 0.75)
    val isPlaying: Boolean = true
) {
    val inletPressureKpa: Float get() = 180.0f
    val areaRatio: Float get() = 1f / (diameterRatio * diameterRatio)
    val throatVelocity: Float get() = inletVelocity * areaRatio
    // Bernoulli for water (rho = 1000 kg/m^3): P2 = P1 + 0.5 * rho * (V1^2 - V2^2) / 1000 kPa
    val pressureDropKpa: Float get() = 0.5f * 1000f * (throatVelocity * throatVelocity - inletVelocity * inletVelocity) / 1000f
    val throatPressureKpa: Float get() = inletPressureKpa - pressureDropKpa
    val dischargeLps: Float get() {
        val d1 = 0.20f
        val a1 = (PI * d1 * d1 / 4.0).toFloat()
        return a1 * inletVelocity * 1000f
    }
    val cavRisk: Boolean get() = throatPressureKpa < 10f
}

data class StudyUiState(
    val selectedTab: StudyTab = StudyTab.CHEAT_SHEET,
    val showHtmlGuide: Boolean = false,
    val formulaCategoryFilter: String = "All",
    val simulator: SimulatorState = SimulatorState(),
    val flowMeterInputs: FlowMeterInputs = FlowMeterInputs(),
    val flowMeterResult: FlowMeterResult = FlowMeterResult(),
    val pipeBendInputs: PipeBendInputs = PipeBendInputs(),
    val pipeBendResult: PipeBendResult = PipeBendResult(),
    val mcqSelections: Map<Int, Int> = emptyMap(),
    val mcqRevealed: Set<Int> = emptySet(),
    val examSubTab: Int = 0, // 0 = 2-Mark, 1 = Part B, 2 = GATE/ESE MCQs
    val derivationsSubTab: Int = 0 // 0 = Derivations, 1 = Solved Numericals
)

class StudyViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(StudyUiState())
    val uiState: StateFlow<StudyUiState> = _uiState.asStateFlow()

    init {
        recalculateFlowMeter()
        recalculatePipeBend()
    }

    fun selectTab(tab: StudyTab) {
        _uiState.update { it.copy(selectedTab = tab, showHtmlGuide = false) }
    }

    fun setShowHtmlGuide(show: Boolean) {
        _uiState.update { it.copy(showHtmlGuide = show) }
    }

    fun setFormulaFilter(category: String) {
        _uiState.update { it.copy(formulaCategoryFilter = category) }
    }

    fun updateInletVelocity(value: Float) {
        _uiState.update { it.copy(simulator = it.simulator.copy(inletVelocity = value.coerceIn(0.5f, 4.5f))) }
    }

    fun updateDiameterRatio(value: Float) {
        _uiState.update { it.copy(simulator = it.simulator.copy(diameterRatio = value.coerceIn(0.35f, 0.80f))) }
    }

    fun toggleSimulatorPlaying() {
        _uiState.update { it.copy(simulator = it.simulator.copy(isPlaying = !it.simulator.isPlaying)) }
    }

    fun setDerivationsSubTab(index: Int) {
        _uiState.update { it.copy(derivationsSubTab = index) }
    }

    fun setExamSubTab(index: Int) {
        _uiState.update { it.copy(examSubTab = index) }
    }

    fun selectMcqOption(questionNumber: Int, optionIndex: Int) {
        _uiState.update { state ->
            state.copy(
                mcqSelections = state.mcqSelections + (questionNumber to optionIndex),
                mcqRevealed = state.mcqRevealed + questionNumber
            )
        }
    }

    fun revealMcqAnswer(questionNumber: Int) {
        _uiState.update { state ->
            state.copy(mcqRevealed = state.mcqRevealed + questionNumber)
        }
    }

    fun resetMcqs() {
        _uiState.update { it.copy(mcqSelections = emptyMap(), mcqRevealed = emptySet()) }
    }

    fun updateFlowMeterInputs(transform: (FlowMeterInputs) -> FlowMeterInputs) {
        _uiState.update { it.copy(flowMeterInputs = transform(it.flowMeterInputs)) }
        recalculateFlowMeter()
    }

    fun setMeterType(isOrifice: Boolean) {
        val defaultCd = if (isOrifice) "0.62" else "0.98"
        updateFlowMeterInputs { it.copy(isOrifice = isOrifice, cd = defaultCd) }
    }

    private fun recalculateFlowMeter() {
        val inp = _uiState.value.flowMeterInputs
        val d1 = inp.d1Mm.toDoubleOrNull()?.div(1000.0)
        val d2 = inp.d2Mm.toDoubleOrNull()?.div(1000.0)
        val x = inp.xMm.toDoubleOrNull()?.div(1000.0)
        val sm = inp.sm.toDoubleOrNull()
        val s = inp.s.toDoubleOrNull()
        val cd = inp.cd.toDoubleOrNull()

        val result = when {
            d1 == null || d2 == null || x == null || sm == null || s == null || cd == null ->
                FlowMeterResult(false, "Please enter valid numeric values.")
            d1 <= 0 || d2 <= 0 || x <= 0 || sm <= 0 || s <= 0 || cd <= 0 ->
                FlowMeterResult(false, "All inputs must be positive.")
            d2 >= d1 ->
                FlowMeterResult(false, "Throat/orifice diameter (d₂) must be smaller than inlet diameter (d₁).")
            cd > 1.0 ->
                FlowMeterResult(false, "Coefficient of discharge (Cd) cannot exceed 1.0.")
            abs(sm - s) < 1e-6 ->
                FlowMeterResult(false, "Manometer fluid SG (Sm) must differ from flowing fluid SG (S).")
            else -> {
                val g = 9.81
                val h = if (sm > s) x * (sm / s - 1.0) else x * (1.0 - sm / s)
                val a1 = PI * d1 * d1 / 4.0
                val a2 = PI * d2 * d2 / 4.0
                val qTh = (a1 * a2 / sqrt(a1 * a1 - a2 * a2)) * sqrt(2.0 * g * h)
                val qAct = cd * qTh
                FlowMeterResult(
                    isValid = true,
                    headM = h,
                    qThM3s = qTh,
                    qActM3s = qAct,
                    qActLps = qAct * 1000.0,
                    v1 = qAct / a1,
                    v2 = qAct / a2
                )
            }
        }
        _uiState.update { it.copy(flowMeterResult = result) }
    }

    fun updatePipeBendInputs(transform: (PipeBendInputs) -> PipeBendInputs) {
        _uiState.update { it.copy(pipeBendInputs = transform(it.pipeBendInputs)) }
        recalculatePipeBend()
    }

    private fun recalculatePipeBend() {
        val inp = _uiState.value.pipeBendInputs
        val q = inp.qM3s.toDoubleOrNull()
        val d1 = inp.d1Mm.toDoubleOrNull()?.div(1000.0)
        val d2 = inp.d2Mm.toDoubleOrNull()?.div(1000.0)
        val p1 = inp.p1Kpa.toDoubleOrNull()?.times(1000.0)
        val thetaDeg = inp.thetaDeg.toDoubleOrNull()
        val rho = inp.density.toDoubleOrNull()

        val result = when {
            q == null || d1 == null || d2 == null || p1 == null || thetaDeg == null || rho == null ->
                PipeBendResult(false, "Please enter valid numeric values.")
            q <= 0 || d1 <= 0 || d2 <= 0 || rho <= 0 ->
                PipeBendResult(false, "Q, d₁, d₂, and ρ must be positive.")
            thetaDeg !in 0.0..180.0 ->
                PipeBendResult(false, "Bend angle θ should be between 0° and 180°.")
            else -> {
                val a1 = PI * d1 * d1 / 4.0
                val a2 = PI * d2 * d2 / 4.0
                val v1 = q / a1
                val v2 = q / a2
                val p2 = p1 + 0.5 * rho * (v1 * v1 - v2 * v2)
                val thetaRad = Math.toRadians(thetaDeg)
                val cosT = cos(thetaRad)
                val sinT = sin(thetaRad)
                val fx = rho * q * (v1 - v2 * cosT) + p1 * a1 - p2 * a2 * cosT
                val fy = -rho * q * v2 * sinT - p2 * a2 * sinT
                val fr = sqrt(fx * fx + fy * fy)
                val alphaDeg = Math.toDegrees(atan2(abs(fy), abs(fx)))
                PipeBendResult(
                    isValid = true,
                    v1 = v1,
                    v2 = v2,
                    p2Kpa = p2 / 1000.0,
                    fxN = fx,
                    fyN = fy,
                    frN = fr,
                    alphaDeg = alphaDeg
                )
            }
        }
        _uiState.update { it.copy(pipeBendResult = result) }
    }
}
