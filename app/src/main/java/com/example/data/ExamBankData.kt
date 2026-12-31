package com.example.data

object ExamBankData {

    val labObservations: List<LabObservationRow> = listOf(
        LabObservationRow(1, "4.0", "0.504", "10.0", "9.7", "1.594", "1.546", "0.970"),
        LabObservationRow(2, "8.0", "1.008", "10.0", "6.8", "2.255", "2.206", "0.978"),
        LabObservationRow(3, "12.0", "1.512", "10.0", "5.6", "2.761", "2.679", "0.970"),
        LabObservationRow(4, "16.0", "2.016", "10.0", "4.8", "3.189", "3.125", "0.980"),
        LabObservationRow(5, "20.0", "2.520", "10.0", "4.3", "3.565", "3.488", "0.978")
    )

    val vivaQuestions: List<ShortQA> = listOf(
        ShortQA(1, "Why is the divergent cone longer than the convergent cone in a Venturimeter?", "To allow gradual deceleration (angle 5°–7°), avoiding boundary layer separation, adverse pressure gradient eddies, and energy loss."),
        ShortQA(2, "Why is Cd always less than unity?", "Because real fluids possess viscosity, causing friction losses and slight head drop between inlet and throat, so Qact < Qth."),
        ShortQA(3, "Why is mercury used in the U-tube differential manometer?", "Its high specific gravity (Sm = 13.6) keeps the manometer deflection compact even for large pressure differences and prevents mixing with water."),
        ShortQA(4, "How do you remove trapped air bubbles before taking readings?", "By opening the air-bleed cock/petcock on top of the manometer limbs until a steady stream of water emerges without air pockets."),
        ShortQA(5, "Does Cd change if the Venturimeter is inclined or vertical?", "No! The constant C = a₁a₂√(2g)/√(a₁²−a₂²) and differential head h = x(Sm/S−1) remain unchanged because the gravity head z cancels in manometer readings.")
    )

    val bernoulliApps: List<BernoulliApplication> = listOf(
        BernoulliApplication(
            id = "aerofoil",
            title = "Aircraft Wing (Aerofoil Lift)",
            subtitle = "Curved upper camber accelerates air to create upward lift",
            principleSteps = listOf(
                "Streamlines squeeze closer above the longer, curved upper surface → higher velocity (V_top > V_bottom).",
                "By Bernoulli's principle (p + ½ρV² = const), static pressure drops above the wing (p_top < p_bottom).",
                "Pressure difference Δp × wing area generates net upward Lift Force (L)."
            ),
            realWorldNote = "Also aided by angle of attack deflecting air downward (Newton's 3rd Law)."
        ),
        BernoulliApplication(
            id = "carburetor",
            title = "Automobile Carburetor",
            subtitle = "Venturi throat draws fuel into intake air stream",
            principleSteps = listOf(
                "Incoming engine air rushes through a calibrated Venturi constriction.",
                "Velocity spikes sharply, dropping static pressure below atmospheric pressure in the float chamber.",
                "Atmospheric pressure pushes petrol up through the fuel jet where it vaporizes and mixes with air."
            ),
            realWorldNote = "Throttle butterfly valve controls air mass flow rate and engine power."
        ),
        BernoulliApplication(
            id = "atomizer",
            title = "Atomizer / Perfume Sprayer",
            subtitle = "High-speed air jet siphons and breaks liquid into mist",
            principleSteps = listOf(
                "Squeezing the rubber bulb sends a fast horizontal air jet right across the top of a vertical dip tube.",
                "High velocity reduces static pressure at the nozzle tip below ambient pressure.",
                "Liquid is pushed up the dip tube and sheared into fine aerosol droplets by the fast air stream."
            ),
            realWorldNote = "Same principle operates in paint spray guns, Bunsen burners, and aspirator pumps."
        )
    )

    val twoMarkQuestions: List<ShortQA> = listOf(
        ShortQA(1, "Define steady and unsteady flow.", "Steady: fluid properties (V, p, ρ) do not change with time at a fixed point (∂V/∂t = 0). Unsteady: properties vary with time (∂V/∂t ≠ 0)."),
        ShortQA(2, "Distinguish between uniform and non-uniform flow.", "Uniform: velocity vector is identical in magnitude & direction at every point at a given instant (∂V/∂s = 0). Non-uniform: velocity varies with space (∂V/∂s ≠ 0)."),
        ShortQA(3, "What is local vs. convective acceleration?", "Local (∂V/∂t) arises from unsteadiness in time. Convective ((V·∇)V) arises from spatial velocity changes, e.g., flow through a tapering pipe."),
        ShortQA(4, "Define streamline and state two properties.", "An imaginary curve tangent to velocity vectors at an instant. Two streamlines never intersect; no fluid crosses a streamline."),
        ShortQA(5, "When do streamline, pathline, and streakline coincide?", "In steady flow, because the velocity field remains invariant with time."),
        ShortQA(6, "State the equation of a streamline in 3D Cartesian coordinates.", "dx/u = dy/v = dz/w."),
        ShortQA(7, "What is the physical significance of stream function (ψ)?", "ψ is constant along a streamline; the numerical difference |ψ₂ − ψ₁| gives the volumetric discharge per unit depth between two streamlines."),
        ShortQA(8, "When does velocity potential function (φ) exist?", "Only for irrotational flows where angular velocity ω = 0 (∇ × V = 0). It satisfies Laplace's equation ∇²φ = 0."),
        ShortQA(9, "State the Cauchy-Riemann equations connecting φ and ψ.", "∂φ/∂x = ∂ψ/∂y and ∂φ/∂y = −∂ψ/∂x."),
        ShortQA(10, "Define a flow net and list two uses.", "Orthogonal mesh of streamlines (ψ = C) and equipotential lines (φ = C) forming curvilinear squares. Used for seepage under dams and designing curved ducts/aerofoils."),
        ShortQA(11, "List the key assumptions in Bernoulli's equation.", "Ideal (inviscid), steady, incompressible, irrotational (or along one streamline), and only pressure & gravity forces act."),
        ShortQA(12, "What is a vena contracta in an orifice meter?", "The section of minimum cross-sectional area of the fluid jet occurring about d₀/2 downstream of the sharp-edged orifice plate."),
        ShortQA(13, "Why is Cd of an orifice meter much lower than a Venturimeter?", "Sharp edge causes sudden contraction, eddies, and high head loss at vena contracta (Cd ≈ 0.62 vs. 0.98 for Venturimeter)."),
        ShortQA(14, "What does a Pitot tube measure?", "It measures local point velocity of a flowing fluid by converting kinetic head into stagnation pressure head: V = Cv√(2gh)."),
        ShortQA(15, "State the Impulse-Momentum principle.", "The impulse of a net external force acting on a fluid mass equals the resulting change in its linear momentum: F·dt = d(mV), or F = ρQ(V₂ − V₁).")
    )

    val partBQuestions: List<PartBQuestion> = listOf(
        PartBQuestion(1, "13 Marks", "Derive the 3D continuity equation in Cartesian coordinates for a compressible fluid. Reduce it for steady and incompressible flows.", listOf("Draw differential box dx·dy·dz", "Write net mass flux along x, y, z", "Include rate of mass accumulation ∂ρ/∂t", "Reduce to ∂u/∂x + ∂v/∂y + ∂w/∂z = 0")),
        PartBQuestion(2, "16 Marks", "Derive Euler's equation of motion along a streamline and integrate it to obtain Bernoulli's equation. State all assumptions, limitations, and the modified Bernoulli equation.", listOf("Elemental streamline cylinder (dA, ds, θ)", "Balance pressure + gravity = dm·as", "Integrate dp/ρ + VdV + gdz = 0", "List 5 assumptions & real fluid hL term")),
        PartBQuestion(3, "13 Marks", "Define ψ and φ. Derive their relationship (Cauchy-Riemann equations) and prove that equipotential lines intersect streamlines orthogonally. Solve a given φ or ψ problem.", listOf("Define u, v in terms of ψ and φ", "Show ∇²φ = 0 and ∇²ψ = 0", "Prove slope product m₁·m₂ = −1", "Worked numerical for ψ, V, discharge")),
        PartBQuestion(4, "16 Marks", "With a neat sketch, derive the discharge formula for an inclined Venturimeter connected to a U-tube differential manometer. Compare it with an orifice meter and Pitot tube.", listOf("Label convergent, throat, divergent cones", "Use piezometric head h = x(Sm/S − 1)", "Derive Qact = Cd·[a₁a₂/√(a₁²−a₂²)]·√(2gh)", "Include comparison table")),
        PartBQuestion(5, "13 Marks", "A 3D velocity field is given as V = (ax+by)î + ... Find velocity magnitude, check continuity, verify irrotationality, and compute local, convective & total acceleration.", listOf("Check ∂u/∂x+∂v/∂y+∂w/∂z = 0", "Compute 3 vorticity components", "Apply material derivative DV/Dt", "Compute resultant |V| and |a|")),
        PartBQuestion(6, "16 Marks", "Using the Linear Momentum Equation, derive the expression for resultant force and direction exerted by flowing fluid on a horizontal reducing pipe bend. Solve a 45°/90° numerical.", listOf("Draw CV with inward p₁A₁, p₂A₂", "Use Bernoulli to compute unknown p₂", "Write Fx, Fy on fluid then reverse signs", "Calculate FR and angle α"))
    )

    val mcqItems: List<McqItem> = listOf(
        McqItem(
            1, "GATE ME",
            "In a steady, non-uniform flow through a converging nozzle, a fluid particle experiences:",
            listOf("Only local acceleration", "Only convective acceleration", "Both local and convective acceleration", "Zero acceleration"),
            1,
            "Steady flow means ∂V/∂t = 0 (no local acceleration). Non-uniform converging geometry means ∂V/∂s ≠ 0, so convective acceleration V(∂V/∂s) exists."
        ),
        McqItem(
            2, "ESE",
            "The velocity potential function φ exists for:",
            listOf("Any 2D incompressible flow", "Steady rotational flow only", "Irrotational flow", "Turbulent pipe flow"),
            2,
            "φ requires ∇ × V = 0 (irrotational flow). By contrast, stream function ψ exists for any 2D incompressible flow satisfying continuity."
        ),
        McqItem(
            3, "GATE CE",
            "If ψ = 2xy, the discharge per unit depth passing between streamlines passing through (1, 1) and (2, 3) is:",
            listOf("2 m²/s", "6 m²/s", "10 m²/s", "12 m²/s"),
            2,
            "ψ₁ = 2(1)(1) = 2; ψ₂ = 2(2)(3) = 12. Discharge per unit depth q = |ψ₂ − ψ₁| = |12 − 2| = 10 m²/s."
        ),
        McqItem(
            4, "GATE ME",
            "In a Venturimeter, the included angle of the divergent cone is kept smaller (5°–7°) than the convergent cone (20°–22°) primarily to:",
            listOf("Reduce overall length", "Increase throat velocity", "Avoid flow separation and eddy loss", "Increase manometer deflection"),
            2,
            "Pressure rises along the divergent cone (adverse pressure gradient). A gentle 5°–7° angle prevents boundary layer separation and keeps Cd high."
        ),
        McqItem(
            5, "ESE",
            "Which of the following instruments measures local point velocity rather than total pipe discharge?",
            listOf("Venturimeter", "Orifice meter", "Rotameter", "Pitot tube"),
            3,
            "A Pitot tube converts kinetic head at a point into stagnation pressure rise: V = Cv√(2gh)."
        ),
        McqItem(
            6, "GATE ME",
            "Bernoulli's equation p/(ρg) + V²/(2g) + z = constant represents energy per unit:",
            listOf("Volume (J/m³)", "Mass (J/kg)", "Weight (J/N = m)", "Time (W)"),
            2,
            "Every term has units of meters (N·m/N = J/N), which is energy per unit weight of fluid (head)."
        ),
        McqItem(
            7, "ESE",
            "For an incompressible 2D flow with u = 3x² − y², what must v be to satisfy the continuity equation?",
            listOf("−6xy + f(x)", "6xy + f(y)", "−3x² + f(x)", "−6y + f(x)"),
            0,
            "∂u/∂x = 6x. By continuity ∂v/∂y = −∂u/∂x = −6x. Integrating with respect to y gives v = −6xy + f(x)."
        ),
        McqItem(
            8, "GATE CE",
            "In a U-tube differential manometer filled with an inverted lighter oil (Sm < S) measuring water flow, the differential head h is:",
            listOf("x(Sm/S − 1)", "x(1 − Sm/S)", "x(S/Sm + 1)", "x·Sm/S"),
            1,
            "When the manometer liquid is lighter than the flowing fluid (Sm < S), h = x(1 − Sm/S) so h remains positive."
        )
    )
}
