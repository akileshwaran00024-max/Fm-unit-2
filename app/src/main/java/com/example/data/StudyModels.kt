package com.example.data

enum class StudyTab(val shortTitle: String, val fullTitle: String) {
    CHEAT_SHEET("Formulas", "One-Page Formula Cheat Sheet"),
    CONCEPTS("Concepts", "Concept Notes & Comparison Tables"),
    DIAGRAMS("Diagrams", "Labeled Engineering Schematics"),
    SIMULATOR("Simulator", "Interactive Venturi Simulator"),
    DERIVATIONS("Derivations", "Derivations & Solved Numericals"),
    CALCULATORS("Calculators", "Interactive Unit 2 Calculators"),
    PRACTICAL("Lab & Apps", "Practical & Bernoulli Activity"),
    EXAM_BANK("Exam Bank", "Exam Question Bank & MCQs")
}

enum class PriorityBadgeType(val label: String) {
    HIGH_PRIORITY("HIGH PRIORITY"),
    DERIVATION("DERIVATION"),
    NUMERICAL("NUMERICAL"),
    CONCEPT("CORE CONCEPT")
}

data class FormulaItem(
    val category: String,
    val name: String,
    val equation: String,
    val symbols: String,
    val siUnits: String,
    val badge: PriorityBadgeType
)

data class ConceptTopic(
    val id: Int,
    val title: String,
    val badge: PriorityBadgeType,
    val summary: String,
    val bulletPoints: List<String>,
    val keyEquation: String? = null
)

data class ComparisonTableData(
    val title: String,
    val headers: List<String>,
    val rows: List<List<String>>
)

data class DerivationBlock(
    val id: String,
    val title: String,
    val marks: String,
    val objective: String,
    val assumptions: List<String>,
    val steps: List<Pair<String, String>>,
    val finalResult: String
)

data class NumericalProblem(
    val id: String,
    val title: String,
    val marks: String,
    val statement: String,
    val givenData: List<String>,
    val solutionSteps: List<Pair<String, String>>,
    val finalAnswer: String
)

data class LabObservationRow(
    val sNo: Int,
    val xCm: String,
    val hM: String,
    val riseCm: String,
    val timeSec: String,
    val qThLps: String,
    val qActLps: String,
    val cd: String
)

data class BernoulliApplication(
    val id: String,
    val title: String,
    val subtitle: String,
    val principleSteps: List<String>,
    val realWorldNote: String
)

data class ShortQA(
    val number: Int,
    val question: String,
    val answer: String
)

data class PartBQuestion(
    val number: Int,
    val marks: String,
    val question: String,
    val keyPoints: List<String>
)

data class McqItem(
    val number: Int,
    val tag: String,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

data class DiagramSpec(
    val id: String,
    val title: String,
    val caption: String,
    val examHighlights: List<String>
)
