package com.example.data

object DerivationsNumericalsData {

    val derivations: List<DerivationBlock> = listOf(
        DerivationBlock(
            id = "cont_3d",
            title = "1. 3D Continuity Equation in Cartesian Coordinates",
            marks = "13 Marks",
            objective = "Derive the conservation of mass equation for a compressible fluid flowing through a differential parallelepiped control volume (dx, dy, dz).",
            assumptions = listOf(
                "Fluid is treated as a continuum.",
                "Mass is conserved (no sources or sinks inside the element).",
                "Velocity components are u, v, w along x, y, z with density ρ."
            ),
            steps = listOf(
                "1. Control Volume" to "Consider an elementary box of sides dx, dy, dz with volume d∀ = dx·dy·dz.",
                "2. Mass Flux in x-direction" to "Entering left face = ρ·u·(dy·dz).\nLeaving right face = [ρu + ∂(ρu)/∂x · dx]·(dy·dz).\nNet mass outflow rate (x) = ∂(ρu)/∂x · dx·dy·dz.",
                "3. Mass Flux in y & z directions" to "Similarly:\nNet outflow (y) = ∂(ρv)/∂y · dx·dy·dz\nNet outflow (z) = ∂(ρw)/∂z · dx·dy·dz",
                "4. Total Net Outflow Rate" to "∑(ṁ_out − ṁ_in) = [∂(ρu)/∂x + ∂(ρv)/∂y + ∂(ρw)/∂z] · dx·dy·dz",
                "5. Rate of Mass Accumulation" to "Mass inside CV = ρ·dx·dy·dz.\nRate of increase = (∂ρ/∂t)·dx·dy·dz.",
                "6. Conservation of Mass" to "Rate of accumulation + Net mass outflow = 0.\nDivide throughout by dx·dy·dz:\n∂ρ/∂t + ∂(ρu)/∂x + ∂(ρv)/∂y + ∂(ρw)/∂z = 0",
                "7. Special Cases" to "• Steady flow (∂ρ/∂t = 0): ∇·(ρV) = 0\n• Incompressible flow (ρ = const): ∂u/∂x + ∂v/∂y + ∂w/∂z = 0"
            ),
            finalResult = "General: ∂ρ/∂t + ∇·(ρV) = 0   |   Incompressible: ∂u/∂x + ∂v/∂y + ∂w/∂z = 0"
        ),
        DerivationBlock(
            id = "euler_bernoulli",
            title = "2. Euler's Equation → Bernoulli's Equation",
            marks = "16 Marks",
            objective = "Derive Euler's equation of motion along a streamline and integrate it to obtain Bernoulli's energy equation.",
            assumptions = listOf(
                "Fluid is ideal (non-viscous, μ = 0).",
                "Flow is steady (∂V/∂t = 0).",
                "Fluid is incompressible (ρ = constant).",
                "Motion is along a single streamline; only pressure and gravity forces act."
            ),
            steps = listOf(
                "1. Elemental Fluid Cylinder" to "Take length ds and cross-sectional area dA along a streamline inclined at angle θ to horizontal. Mass dm = ρ·dA·ds.",
                "2. Forces along Streamline (s)" to "• Pressure force on inlet face = +p·dA\n• Pressure force on outlet face = −[p + (∂p/∂s)ds]·dA\n• Gravity component opposing s = −(ρ·g·dA·ds)·cosθ",
                "3. Newton's Second Law" to "∑Fs = dm · as\n−(∂p/∂s)ds·dA − ρ·g·dA·ds·cosθ = (ρ·dA·ds)·as",
                "4. Substitute Geometry & Acceleration" to "Divide by ρ·dA·ds, use cosθ = dz/ds and as = V(∂V/∂s) + ∂V/∂t:\n−(1/ρ)(∂p/∂s) − g(dz/ds) = V(∂V/∂s) + ∂V/∂t",
                "5. Euler's Equation (Steady Flow)" to "Set ∂V/∂t = 0 and multiply by ds:\ndp/ρ + V·dV + g·dz = 0",
                "6. Integration (Incompressible ρ = const)" to "∫(dp/ρ) + ∫V·dV + ∫g·dz = C\np/ρ + V²/2 + gz = Constant  [J/kg]",
                "7. Head Form (Divide by g)" to "p/(ρg) + V²/(2g) + z = Constant  [m of fluid]"
            ),
            finalResult = "p₁/(ρg) + V₁²/(2g) + z₁ = p₂/(ρg) + V₂²/(2g) + z₂ = Constant"
        ),
        DerivationBlock(
            id = "venturi_deriv",
            title = "3. Discharge through a Venturimeter",
            marks = "13 Marks",
            objective = "Derive the expression for theoretical and actual discharge through a horizontal or inclined Venturimeter.",
            assumptions = listOf(
                "Flow is steady and incompressible.",
                "Negligible friction loss between inlet (1) and throat (2) for Qth.",
                "Uniform velocity distribution at sections (1) and (2)."
            ),
            steps = listOf(
                "1. Continuity Equation" to "a₁V₁ = a₂V₂  ⇒  V₁ = (a₂/a₁)·V₂",
                "2. Bernoulli's Equation (1 to 2)" to "(p₁/ρg + z₁) + V₁²/2g = (p₂/ρg + z₂) + V₂²/2g",
                "3. Define Piezometric Head Difference" to "Let h = (p₁/ρg + z₁) − (p₂/ρg + z₂).\nNote: For horizontal Venturimeter, z₁ = z₂ so h = (p₁ − p₂)/ρg.\nThus: h = (V₂² − V₁²)/(2g)",
                "4. Substitute V₁ in terms of V₂" to "h = (V₂² / 2g)·[1 − (a₂/a₁)²] = (V₂² / 2g)·[(a₁² − a₂²) / a₁²]",
                "5. Solve for Throat Velocity V₂" to "V₂ = [a₁ / √(a₁² − a₂²)] · √(2gh)",
                "6. Theoretical Discharge (Qth)" to "Qth = a₂·V₂ = [a₁a₂ / √(a₁² − a₂²)] · √(2gh)",
                "7. Actual Discharge (Qact)" to "Introduce Coefficient of Discharge Cd (0.96–0.98) for friction losses:\nQact = Cd · [a₁a₂ / √(a₁² − a₂²)] · √(2gh)"
            ),
            finalResult = "Qact = Cd · [a₁a₂ / √(a₁² − a₂²)] · √(2gh),   h = x(Sm/S − 1)"
        ),
        DerivationBlock(
            id = "pipe_bend_deriv",
            title = "4. Force Exerted by Flowing Fluid on a Pipe Bend",
            marks = "13 Marks",
            objective = "Derive Fx, Fy, resultant force FR, and line of action angle α for a horizontal reducing bend turning through angle θ.",
            assumptions = listOf(
                "Horizontal plane (z₁ = z₂; neglect self-weight of water & bend).",
                "Steady, incompressible flow with uniform exit/inlet velocity.",
                "Bend deflects flow upward by +θ from the positive x-axis."
            ),
            steps = listOf(
                "1. Control Volume & Forces on Fluid" to "Let Fx' and Fy' be force components exerted BY the bend wall ON the fluid.\nInlet pressure force: +p₁A₁ (along +x).\nOutlet pressure force: −p₂A₂cosθ (x), −p₂A₂sinθ (y) [pointing inward into CV].",
                "2. x-Direction Momentum Equation" to "∑Fx(on fluid) = ρQ(V₂x − V₁x)\np₁A₁ − p₂A₂cosθ + Fx' = ρQ(V₂cosθ − V₁)\n⇒ Fx' = ρQ(V₂cosθ − V₁) + p₂A₂cosθ − p₁A₁",
                "3. y-Direction Momentum Equation" to "∑Fy(on fluid) = ρQ(V₂y − V₁y)\n−p₂A₂sinθ + Fy' = ρQ(V₂sinθ − 0)\n⇒ Fy' = ρQV₂sinθ + p₂A₂sinθ",
                "4. Force Exerted BY Fluid ON Bend" to "By Newton's Third Law (Fx = −Fx', Fy = −Fy'):\nFx = ρQ(V₁ − V₂cosθ) + p₁A₁ − p₂A₂cosθ\nFy = −ρQV₂sinθ − p₂A₂sinθ  (acts downward for +θ bend)",
                "5. Resultant Force & Direction" to "FR = √(Fx² + Fy²)\nDirection with x-axis: tan α = |Fy| / |Fx|  ⇒  α = tan⁻¹(|Fy|/|Fx|)"
            ),
            finalResult = "Fx = ρQ(V₁−V₂cosθ) + p₁A₁−p₂A₂cosθ   |   Fy = −(ρQV₂+p₂A₂)sinθ   |   FR = √(Fx²+Fy²)"
        )
    )

    val solvedNumericals: List<NumericalProblem> = listOf(
        NumericalProblem(
            id = "num_1",
            title = "Numerical 1: 3D Velocity, Local & Convective Acceleration",
            marks = "12 Marks",
            statement = "The velocity vector in a fluid flow is given by V = (2x + 3y)î + (−2y + z)ĵ + (t² + 4x)k̂ (m/s). Determine the velocity magnitude, local acceleration, convective acceleration, and total acceleration at point P(1, 2, 1) m at t = 2 s.",
            givenData = listOf(
                "u = 2x + 3y,  v = −2y + z,  w = t² + 4x",
                "Point P: x = 1 m, y = 2 m, z = 1 m;  Time t = 2 s"
            ),
            solutionSteps = listOf(
                "Step 1: Velocity Components at P(1,2,1), t=2" to "u = 2(1) + 3(2) = 8 m/s\nv = −2(2) + 1 = −3 m/s\nw = 2² + 4(1) = 8 m/s\n|V| = √(8² + (−3)² + 8²) = √137 = 11.705 m/s",
                "Step 2: Local (Temporal) Acceleration" to "∂u/∂t = 0,   ∂v/∂t = 0,   ∂w/∂t = 2t\nAt t = 2 s:  a_local = 0î + 0ĵ + 4k̂ m/s²",
                "Step 3: Spatial Partial Derivatives" to "∂u/∂x = 2,  ∂u/∂y = 3,  ∂u/∂z = 0\n∂v/∂x = 0,  ∂v/∂y = −2, ∂v/∂z = 1\n∂w/∂x = 4,  ∂w/∂y = 0,  ∂w/∂z = 0",
                "Step 4: Convective Acceleration Components" to "a_cx = u(∂u/∂x)+v(∂u/∂y)+w(∂u/∂z) = 8(2)+(−3)(3)+0 = 7 m/s²\na_cy = u(∂v/∂x)+v(∂v/∂y)+w(∂v/∂z) = 0+(−3)(−2)+8(1) = 14 m/s²\na_cz = u(∂w/∂x)+v(∂w/∂y)+w(∂w/∂z) = 8(4)+0+0 = 32 m/s²",
                "Step 5: Total Acceleration" to "aₓ = 7 + 0 = 7 m/s²\naᵧ = 14 + 0 = 14 m/s²\na_z = 32 + 4 = 36 m/s²\n|a| = √(7² + 14² + 36²) = √1541 = 39.256 m/s²"
            ),
            finalAnswer = "|V| = 11.71 m/s   |   a = 7î + 14ĵ + 36k̂ m/s²   |   |a| = 39.26 m/s²"
        ),
        NumericalProblem(
            id = "num_2",
            title = "Numerical 2: Velocity Potential (φ) & Stream Function (ψ)",
            marks = "12 Marks",
            statement = "The velocity potential function for a 2D flow is φ = 3(x² − y²). (a) Verify whether the flow is possible and irrotational. (b) Determine the stream function ψ. (c) Find velocity at point (2, 3) and prove streamlines & equipotential lines are orthogonal.",
            givenData = listOf(
                "φ = 3(x² − y²)",
                "Standard sign convention: u = −∂φ/∂x, v = −∂φ/∂y; u = −∂ψ/∂y, v = ∂ψ/∂x"
            ),
            solutionSteps = listOf(
                "Step 1: Verify Laplace Equation (∇²φ = 0)" to "∂φ/∂x = 6x  ⇒  ∂²φ/∂x² = 6\n∂φ/∂y = −6y ⇒  ∂²φ/∂y² = −6\n∂²φ/∂x² + ∂²φ/∂y² = 6 − 6 = 0\n∴ Flow satisfies continuity & is possible + irrotational.",
                "Step 2: Velocity Components" to "u = −∂φ/∂x = −6x m/s\nv = −∂φ/∂y = 6y m/s\nCheck ωz = ½(∂v/∂x − ∂u/∂y) = ½(0 − 0) = 0 (Irrotational).",
                "Step 3: Derive Stream Function ψ via Cauchy-Riemann" to "∂ψ/∂y = −u = 6x  ⇒  Integrate w.r.t y:  ψ = 6xy + f(x)\nDifferentiate w.r.t x:  ∂ψ/∂x = 6y + f'(x)\nEquate to v = 6y:  f'(x) = 0  ⇒  f(x) = C (take C = 0)\n∴ ψ = 6xy",
                "Step 4: Velocity at Point (2, 3)" to "u = −6(2) = −12 m/s,   v = 6(3) = 18 m/s\n|V| = √((−12)² + 18²) = √468 = 21.63 m/s",
                "Step 5: Orthogonality Check" to "Along φ = C:  dφ = 6x dx − 6y dy = 0 ⇒ Slope m₁ = dy/dx = x/y\nAlong ψ = C:  dψ = 6y dx + 6x dy = 0 ⇒ Slope m₂ = dy/dx = −y/x\nProduct m₁ · m₂ = (x/y)(−y/x) = −1  ⇒  Intersect at 90°!"
            ),
            finalAnswer = "ψ = 6xy   |   |V(2,3)| = 21.63 m/s   |   m₁·m₂ = −1 (Orthogonal)"
        ),
        NumericalProblem(
            id = "num_3",
            title = "Numerical 3: Horizontal Venturimeter Discharge",
            marks = "13 Marks",
            statement = "A horizontal Venturimeter with inlet diameter 200 mm and throat diameter 100 mm measures the flow of water. A U-tube mercury differential manometer reads a deflection of 250 mm. Take Cd = 0.98 and Sm = 13.6. Calculate the discharge in m³/s and L/s.",
            givenData = listOf(
                "d₁ = 0.20 m,  d₂ = 0.10 m",
                "x = 0.25 m (Hg),  Sm = 13.6,  S = 1.0 (water),  Cd = 0.98"
            ),
            solutionSteps = listOf(
                "Step 1: Cross-Sectional Areas" to "a₁ = (π/4)(0.20)² = 0.031416 m²\na₂ = (π/4)(0.10)² = 0.007854 m²",
                "Step 2: Differential Pressure Head (h)" to "h = x(Sm/S − 1) = 0.25 × (13.6/1.0 − 1)\nh = 0.25 × 12.6 = 3.15 m of water",
                "Step 3: Theoretical Discharge (Qth)" to "√(2gh) = √(2 × 9.81 × 3.15) = √61.803 = 7.8615 m/s\n√(a₁² − a₂²) = √(0.031416² − 0.007854²) = 0.030418 m²\nQth = (0.031416 × 0.007854 / 0.030418) × 7.8615\nQth = 0.0081116 × 7.8615 = 0.06377 m³/s",
                "Step 4: Actual Discharge (Qact)" to "Qact = Cd × Qth = 0.98 × 0.06377 = 0.06249 m³/s\nIn Litres/sec: Qact = 62.49 L/s"
            ),
            finalAnswer = "h = 3.15 m   |   Qth = 63.77 L/s   |   Qact = 62.49 L/s (0.0625 m³/s)"
        ),
        NumericalProblem(
            id = "num_4",
            title = "Numerical 4: Resultant Force on a 45° Reducing Pipe Bend",
            marks = "16 Marks",
            statement = "Water flows through a 45° reducing pipe bend placed in a horizontal plane at a rate of 0.10 m³/s. The inlet diameter is 300 mm and outlet diameter is 150 mm. If the inlet gauge pressure is 200 kPa, find the magnitude and direction of the resultant force exerted by the water on the bend.",
            givenData = listOf(
                "Q = 0.10 m³/s,  ρ = 1000 kg/m³,  θ = 45°",
                "d₁ = 0.30 m,  d₂ = 0.15 m,  p₁ = 200 kPa = 200,000 Pa"
            ),
            solutionSteps = listOf(
                "Step 1: Areas & Velocities" to "A₁ = (π/4)(0.30)² = 0.070686 m²  ⇒  V₁ = Q/A₁ = 1.4147 m/s\nA₂ = (π/4)(0.15)² = 0.017671 m²  ⇒  V₂ = Q/A₂ = 5.6588 m/s",
                "Step 2: Outlet Pressure p₂ (Bernoulli, z₁=z₂)" to "p₂ = p₁ + (ρ/2)(V₁² − V₂²)\np₂ = 200,000 + 500(1.4147² − 5.6588²)\np₂ = 200,000 − 15,010.5 = 184,989.5 Pa ≈ 184.99 kPa",
                "Step 3: x-Force Component (by fluid on bend)" to "Fx = ρQ(V₁ − V₂cos45°) + p₁A₁ − p₂A₂cos45°\n= 100(1.4147 − 4.0014) + 14,137.2 − 2,311.5\n= −258.67 + 11,825.7 = 11,567.0 N (11.57 kN →)",
                "Step 4: y-Force Component (by fluid on bend)" to "Fy = −ρQV₂sin45° − p₂A₂sin45°\n= −400.14 − 2,311.5 = −2,711.6 N (2.71 kN ↓)",
                "Step 5: Resultant Force & Direction" to "FR = √(11,567.0² + (−2,711.6)²) = 11,880.6 N ≈ 11.88 kN\nα = tan⁻¹(2711.6 / 11567.0) = 13.19° below +x axis"
            ),
            finalAnswer = "FR = 11.88 kN   at   α = 13.19° below horizontal (+x)"
        )
    )
}
