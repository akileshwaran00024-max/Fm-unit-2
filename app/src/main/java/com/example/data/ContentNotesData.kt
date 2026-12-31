package com.example.data

object ContentNotesData {

    val formulaCheatSheet: List<FormulaItem> = listOf(
        FormulaItem(
            category = "Kinematics",
            name = "3D Continuity Equation (Incompressible)",
            equation = "∂u/∂x + ∂v/∂y + ∂w/∂z = 0",
            symbols = "u, v, w = velocity components along x, y, z",
            siUnits = "s⁻¹",
            badge = PriorityBadgeType.HIGH_PRIORITY
        ),
        FormulaItem(
            category = "Kinematics",
            name = "3D Continuity (General Compressible)",
            equation = "∂ρ/∂t + ∂(ρu)/∂x + ∂(ρv)/∂y + ∂(ρw)/∂z = 0",
            symbols = "ρ = fluid density, t = time",
            siUnits = "kg/(m³·s)",
            badge = PriorityBadgeType.DERIVATION
        ),
        FormulaItem(
            category = "Kinematics",
            name = "1D Continuity Equation",
            equation = "Q = A₁V₁ = A₂V₂",
            symbols = "Q = discharge, A = cross-section area, V = mean velocity",
            siUnits = "m³/s",
            badge = PriorityBadgeType.NUMERICAL
        ),
        FormulaItem(
            category = "Kinematics",
            name = "Total Acceleration (x-component)",
            equation = "aₓ = u(∂u/∂x) + v(∂u/∂y) + w(∂u/∂z) + ∂u/∂t",
            symbols = "First 3 terms: convective; ∂u/∂t: local/temporal",
            siUnits = "m/s²",
            badge = PriorityBadgeType.NUMERICAL
        ),
        FormulaItem(
            category = "Kinematics",
            name = "Streamline Differential Equation",
            equation = "dx/u = dy/v = dz/w",
            symbols = "dx, dy, dz = path increments along streamline",
            siUnits = "s",
            badge = PriorityBadgeType.CONCEPT
        ),
        FormulaItem(
            category = "Kinematics",
            name = "Velocity Potential (φ) & Laplace",
            equation = "u = −∂φ/∂x,  v = −∂φ/∂y;   ∇²φ = ∂²φ/∂x² + ∂²φ/∂y² = 0",
            symbols = "φ exists only for irrotational flow (ωz = 0)",
            siUnits = "m²/s",
            badge = PriorityBadgeType.NUMERICAL
        ),
        FormulaItem(
            category = "Kinematics",
            name = "Stream Function (ψ) & Continuity",
            equation = "u = −∂ψ/∂y,  v = ∂ψ/∂x;   ∇²ψ = 0 (irrotational)",
            symbols = "dψ = 0 along streamline; Q = |ψ₂ − ψ₁|",
            siUnits = "m²/s",
            badge = PriorityBadgeType.NUMERICAL
        ),
        FormulaItem(
            category = "Kinematics",
            name = "Cauchy-Riemann Relations",
            equation = "∂φ/∂x = ∂ψ/∂y  and  ∂φ/∂y = −∂ψ/∂x",
            symbols = "Connects equipotential (φ) & streamline (ψ) families",
            siUnits = "m/s",
            badge = PriorityBadgeType.HIGH_PRIORITY
        ),
        FormulaItem(
            category = "Kinematics",
            name = "Vorticity & Rotation (2D)",
            equation = "ωz = ½(∂v/∂x − ∂u/∂y);  ζz = 2ωz = ∂v/∂x − ∂u/∂y",
            symbols = "ωz = angular velocity, ζz = vorticity",
            siUnits = "rad/s",
            badge = PriorityBadgeType.CONCEPT
        ),
        FormulaItem(
            category = "Dynamics",
            name = "Euler's Equation along Streamline",
            equation = "dp/ρ + V dV + g dz = 0",
            symbols = "p = static pressure, V = speed, z = elevation",
            siUnits = "J/kg (m²/s²)",
            badge = PriorityBadgeType.DERIVATION
        ),
        FormulaItem(
            category = "Dynamics",
            name = "Bernoulli's Equation (Ideal Fluid)",
            equation = "p/(ρg) + V²/(2g) + z = Constant (H)",
            symbols = "p/ρg: pressure head; V²/2g: velocity head; z: datum head",
            siUnits = "m",
            badge = PriorityBadgeType.HIGH_PRIORITY
        ),
        FormulaItem(
            category = "Dynamics",
            name = "Modified Bernoulli (Real Fluid)",
            equation = "p₁/γ + V₁²/2g + z₁ = p₂/γ + V₂²/2g + z₂ + hL",
            symbols = "γ = ρg (specific weight), hL = head loss between 1 & 2",
            siUnits = "m",
            badge = PriorityBadgeType.HIGH_PRIORITY
        ),
        FormulaItem(
            category = "Flow Meters",
            name = "Venturimeter Discharge (Actual)",
            equation = "Qact = Cd · [a₁a₂ / √(a₁² − a₂²)] · √(2gh)",
            symbols = "a₁, a₂ = inlet/throat areas, h = piezometric head diff, Cd ≈ 0.96–0.98",
            siUnits = "m³/s",
            badge = PriorityBadgeType.NUMERICAL
        ),
        FormulaItem(
            category = "Flow Meters",
            name = "Differential Manometer Head (h)",
            equation = "h = x(Sm/S − 1)  [heavier]   |   h = x(1 − Sm/S)  [lighter]",
            symbols = "x = deflection, Sm = manometer fluid SG, S = flowing fluid SG",
            siUnits = "m of fluid",
            badge = PriorityBadgeType.NUMERICAL
        ),
        FormulaItem(
            category = "Flow Meters",
            name = "Orifice Meter Discharge",
            equation = "Qact = Cd · [a₀a₁ / √(a₁² − a₀²)] · √(2gh)",
            symbols = "a₀ = orifice area, Cd ≈ 0.60–0.65 (due to vena contracta)",
            siUnits = "m³/s",
            badge = PriorityBadgeType.NUMERICAL
        ),
        FormulaItem(
            category = "Flow Meters",
            name = "Pitot Tube Velocity",
            equation = "V = Cv · √(2gh)   (Ideal: Cv = 1.0)",
            symbols = "h = stagnation head rise − static head; Cv ≈ 0.98",
            siUnits = "m/s",
            badge = PriorityBadgeType.NUMERICAL
        ),
        FormulaItem(
            category = "Momentum",
            name = "Linear Momentum Equation",
            equation = "∑F = ρQ(V₂ − V₁) = ṁ(V₂ − V₁)",
            symbols = "F = net force on control volume fluid, ṁ = ρQ mass flow",
            siUnits = "N",
            badge = PriorityBadgeType.DERIVATION
        ),
        FormulaItem(
            category = "Momentum",
            name = "Force on Reducing Pipe Bend (on bend)",
            equation = "Fx = ρQ(V₁ − V₂cosθ) + p₁A₁ − p₂A₂cosθ\nFy = −ρQV₂sinθ − p₂A₂sinθ\nFR = √(Fx² + Fy²),  α = tan⁻¹(|Fy|/|Fx|)",
            symbols = "θ = bend deflection angle (upward from +x); horizontal plane",
            siUnits = "N, deg",
            badge = PriorityBadgeType.NUMERICAL
        ),
        FormulaItem(
            category = "Control Volume",
            name = "Reynolds Transport Theorem (RTT)",
            equation = "(dB/dt)sys = ∂/∂t ∫cv ρb d∀ + ∫cs ρb(V·n̂) dA",
            symbols = "B = extensive property, b = B/m intensive property",
            siUnits = "units of B/s",
            badge = PriorityBadgeType.CONCEPT
        ),
        FormulaItem(
            category = "Flow Nets",
            name = "Discharge through Flow Net",
            equation = "Q = k·H·(Nf / Nd)  or  q = Δψ · Nf",
            symbols = "Nf = flow channels, Nd = equipotential drops",
            siUnits = "m³/s per m",
            badge = PriorityBadgeType.CONCEPT
        )
    )

    val conceptTopics: List<ConceptTopic> = listOf(
        ConceptTopic(
            id = 1,
            title = "1. Classification of Fluid Flows",
            badge = PriorityBadgeType.HIGH_PRIORITY,
            summary = "Fluid flows are classified based on how properties vary with time, space, viscosity, rotation, compressibility, and geometry.",
            bulletPoints = listOf(
                "Steady vs. Unsteady: ∂V/∂t = 0 (properties constant with time at a fixed point) vs. ∂V/∂t ≠ 0.",
                "Uniform vs. Non-Uniform: ∂V/∂s = 0 (velocity constant across space at a given instant) vs. ∂V/∂s ≠ 0 (e.g., tapered pipe, Venturimeter).",
                "Laminar vs. Turbulent: Re < 2000 smooth parallel layers (viscous dominated) vs. Re > 4000 chaotic mixing eddies (inertia dominated). Pipe transition: 2000–4000.",
                "Rotational vs. Irrotational: Fluid particles rotate about their own mass center (ω ≠ 0, curl V ≠ 0) vs. zero spin (ω = 0, curl V = 0).",
                "Compressible vs. Incompressible: Density ρ varies noticeably (high-speed gases, M > 0.3) vs. ρ ≈ constant (liquids & low-speed air).",
                "1D / 2D / 3D Flows: Velocity varies significantly in 1, 2, or all 3 spatial coordinates (x, y, z)."
            ),
            keyEquation = "Re = ρVD / μ   |   Irrotational: ∇ × V = 0"
        ),
        ConceptTopic(
            id = 2,
            title = "2. Eulerian vs. Lagrangian Approaches",
            badge = PriorityBadgeType.CONCEPT,
            summary = "Two classical viewpoints for describing fluid motion and tracking kinematic quantities.",
            bulletPoints = listOf(
                "Lagrangian Method: Focuses on individual fluid particles as they move over time; tracks position r(t) = r(x₀, y₀, z₀, t). Preferred in solid mechanics and particle tracking.",
                "Eulerian Method: Fixes a spatial control volume or coordinate point (x, y, z) and observes velocity V(x, y, z, t) and pressure p(x, y, z, t) of particles passing through. Standard in fluid mechanics & CFD."
            )
        ),
        ConceptTopic(
            id = 3,
            title = "3. System vs. Control Volume & RTT",
            badge = PriorityBadgeType.CONCEPT,
            summary = "The Reynolds Transport Theorem (RTT) bridges the Lagrangian System laws to the Eulerian Control Volume framework.",
            bulletPoints = listOf(
                "System (Closed): Fixed identity/mass of fluid. Mass cannot cross boundaries; energy and work can.",
                "Control Volume (Open): Fixed or moving region in space enclosed by a Control Surface (CS). Both mass and energy cross CS.",
                "RTT Links Conservation Laws: Substitutes B = m (Continuity), B = mV (Linear Momentum), and B = E (First Law Energy Equation)."
            ),
            keyEquation = "(dB/dt)sys = ∂/∂t ∫cv ρb d∀ + ∫cs ρb(V·n̂) dA"
        ),
        ConceptTopic(
            id = 4,
            title = "4. Velocity & Acceleration Fields",
            badge = PriorityBadgeType.NUMERICAL,
            summary = "In Eulerian coordinates, fluid acceleration has both time-dependent (local) and space-dependent (convective) parts via the material derivative D/Dt.",
            bulletPoints = listOf(
                "Velocity Vector: V = uî + vĵ + wk̂, where u = u(x,y,z,t), etc.",
                "Local (Temporal) Acceleration: ∂V/∂t — occurs in unsteady flow (e.g., opening a valve).",
                "Convective Acceleration: (V·∇)V — occurs in non-uniform flow even if steady (e.g., water accelerating in a Venturimeter throat).",
                "Steady non-uniform flow has ZERO local acceleration but NON-ZERO convective acceleration!"
            ),
            keyEquation = "a = DV/Dt = ∂V/∂t + u(∂V/∂x) + v(∂V/∂y) + w(∂V/∂z)"
        ),
        ConceptTopic(
            id = 5,
            title = "5. Flow Lines, ψ, φ & Flow Nets",
            badge = PriorityBadgeType.HIGH_PRIORITY,
            summary = "Mathematical functions simplify 2D incompressible irrotational (potential) flows into orthogonal grids called flow nets.",
            bulletPoints = listOf(
                "Streamline: Instantaneous curve tangent to velocity vector everywhere; no fluid crosses it (dx/u = dy/v = dz/w).",
                "Pathline: Actual trajectory traced by a single fluid particle over time (Lagrangian).",
                "Streakline: Locus of all fluid particles that have previously passed through a fixed point (e.g., dye injection).",
                "In STEADY flow, streamlines, pathlines, and streaklines are identical.",
                "Stream Function (ψ): Exists for ANY 2D incompressible continuous flow (rotational or irrotational). Constant along streamlines; Q = |ψ₂ − ψ₁|.",
                "Velocity Potential (φ): Exists ONLY for irrotational flow. Satisfies Laplace equation ∇²φ = 0.",
                "Flow Net Properties: ψ = C and φ = C intersect at 90° forming curvilinear squares. Closer spacing ⇒ higher velocity & lower pressure. Used for seepage under dams, aerofoils, and curved duct design."
            ),
            keyEquation = "Cauchy-Riemann: ∂φ/∂x = ∂ψ/∂y,   ∂φ/∂y = −∂ψ/∂x"
        ),
        ConceptTopic(
            id = 6,
            title = "6. CV Applications: Continuity, Energy & Momentum",
            badge = PriorityBadgeType.DERIVATION,
            summary = "Applying Reynolds Transport Theorem to conservation of mass, energy, and momentum gives the three pillars of Fluid Dynamics.",
            bulletPoints = listOf(
                "Continuity (Mass): Net mass flow rate out + rate of mass accumulation = 0. Reduces to A₁V₁ = A₂V₂ for steady 1D incompressible flow.",
                "Energy (Bernoulli / SFEE): p₁/γ + V₁²/2g + z₁ + hₚ = p₂/γ + V₂²/2g + z₂ + hₜ + hL.",
                "Linear Momentum: Sum of external forces on CV fluid equals net momentum flux leaving CV minus entering CV plus unsteady accumulation."
            )
        ),
        ConceptTopic(
            id = 7,
            title = "7. Euler's & Bernoulli's Equations",
            badge = PriorityBadgeType.DERIVATION,
            summary = "Bernoulli's equation is the integral of Euler's equation of motion along a streamline, stating constant total mechanical energy per unit weight.",
            bulletPoints = listOf(
                "Assumptions: (1) Ideal/inviscid fluid (μ = 0), (2) Steady flow, (3) Incompressible fluid (ρ = const), (4) Irrotational / along a single streamline, (5) Only pressure & gravity forces act.",
                "Limitations: Fails when viscous friction, turbulence, shaft work (pumps/turbines), compressibility, or heat transfer are significant.",
                "Modified Bernoulli (Real Fluids): Adds head loss term hL on the downstream side and kinetic energy correction factor α (α = 2.0 for laminar pipe, ≈ 1.05 for turbulent)."
            ),
            keyEquation = "p/(ρg) + V²/(2g) + z = Constant"
        ),
        ConceptTopic(
            id = 8,
            title = "8. Bernoulli Flow Measuring Devices",
            badge = PriorityBadgeType.NUMERICAL,
            summary = "By creating a known constriction or stagnation point, Bernoulli's principle converts pressure differences directly into flow velocity or discharge.",
            bulletPoints = listOf(
                "Venturimeter: Convergent cone (20°–22°), short cylindrical throat (d₂ = 0.3–0.6 d₁), long divergent cone (5°–7° to prevent flow separation). High Cd (0.96–0.98), low head loss, works horizontal/inclined/vertical.",
                "Orifice Meter: Thin circular plate with sharp-edged hole. Jet contracts to minimum area at vena contracta downstream. Low cost, compact, high head loss, lower Cd (0.60–0.65).",
                "Pitot Tube: L-shaped tube facing upstream creates a stagnation point (V = 0) converting kinetic head into pressure head rise h. Measures LOCAL point velocity."
            )
        ),
        ConceptTopic(
            id = 9,
            title = "9. Impulse-Momentum & Pipe Bends",
            badge = PriorityBadgeType.NUMERICAL,
            summary = "Used to calculate hydrodynamic forces exerted by flowing fluids on pipe bends, reducers, nozzles, vanes, and jet propulsion systems.",
            bulletPoints = listOf(
                "Impulse-Momentum Principle: F·dt = d(mV) → Force equals rate of change of momentum.",
                "Pipe Bend Sign Convention: Break velocities and pressure forces (p₁A₁, p₂A₂) along x and y axes.",
                "Resultant force exerted BY fluid ON the bend is equal and opposite to the force exerted BY the bend ON the fluid.",
                "Anchor blocks are designed using FR and direction α to prevent pipe joints from bursting."
            )
        ),
        ConceptTopic(
            id = 10,
            title = "10. Practical: Venturimeter Cd Lab",
            badge = PriorityBadgeType.HIGH_PRIORITY,
            summary = "Hands-on laboratory experiment determining the Coefficient of Discharge (Cd = Qact / Qth) using a collecting tank and U-tube mercury manometer.",
            bulletPoints = listOf(
                "Cd accounts for viscous friction losses between inlet and throat.",
                "See the 'Lab & Apps' tab for full aim, apparatus, procedure, observation table, model calculation, and 5 viva questions."
            )
        ),
        ConceptTopic(
            id = 11,
            title = "11. Activity: Bernoulli Applications",
            badge = PriorityBadgeType.CONCEPT,
            summary = "Real-world engineering devices exploiting inverse pressure-velocity trade-off (higher velocity → lower static pressure).",
            bulletPoints = listOf(
                "Aerofoil / Aircraft Wing: Curved upper surface speeds air up → lower pressure on top, higher pressure below → Lift force.",
                "Carburetor: Venturi throat lowers static pressure below atmospheric → draws fuel from float chamber & vaporizes it.",
                "Atomizer / Sprayer: High-speed air jet across nozzle tip drops pressure → siphons liquid up tube and atomizes into fine mist."
            )
        )
    )

    val comparisonTables: List<ComparisonTableData> = listOf(
        ComparisonTableData(
            title = "A. Lagrangian vs. Eulerian Approach",
            headers = listOf("Feature", "Lagrangian", "Eulerian"),
            rows = listOf(
                listOf("Focus", "Individual fluid particle moving with time", "Fixed point / region in space"),
                listOf("Variables", "Initial pos. (x₀, y₀, z₀) & time t", "Space coords (x, y, z) & time t"),
                listOf("Velocity", "V = dr(x₀,y₀,z₀,t)/dt", "V = V(x, y, z, t)"),
                listOf("Complexity", "Hard for complex flows / mixing", "Mathematically simpler & practical"),
                listOf("Use Case", "Particle tracking, solid mechanics", "Pipe flow, aerodynamics, CFD")
            )
        ),
        ComparisonTableData(
            title = "B. System vs. Control Volume",
            headers = listOf("Property", "System (Closed)", "Control Volume (Open)"),
            rows = listOf(
                listOf("Mass Crossing", "No mass crosses boundary", "Mass enters & leaves freely"),
                listOf("Boundary", "Moves & deforms with fluid", "Fixed/moving in space (CS)"),
                listOf("Identity", "Fixed quantity of matter", "Fixed geometric region"),
                listOf("Energy Crossing", "Heat & work can cross", "Heat, work & flow energy cross"),
                listOf("Typical Use", "Piston-cylinder gas expansion", "Pumps, turbines, nozzles, pipes")
            )
        ),
        ComparisonTableData(
            title = "C. Streamline vs. Pathline vs. Streakline",
            headers = listOf("Aspect", "Streamline", "Pathline", "Streakline"),
            rows = listOf(
                listOf("Definition", "Curve tangent to V everywhere at an instant", "Actual path of 1 particle over time", "Locus of particles passing a fixed point"),
                listOf("Frame", "Eulerian (instantaneous)", "Lagrangian (time history)", "Experimental (dye/smoke)"),
                listOf("Steady Flow", "Identical to path & streak", "Identical to stream & streak", "Identical to stream & path"),
                listOf("Unsteady Flow", "Changes shape every instant", "Fixed history of 1 particle", "Instantaneous curve differs from both")
            )
        ),
        ComparisonTableData(
            title = "D. Venturimeter vs. Orifice Meter vs. Pitot Tube",
            headers = listOf("Parameter", "Venturimeter", "Orifice Meter", "Pitot Tube"),
            rows = listOf(
                listOf("Measures", "Pipe Discharge (Q)", "Pipe Discharge (Q)", "Point Velocity (V)"),
                listOf("Coeff. (Cd/Cv)", "Cd = 0.96 – 0.98", "Cd = 0.60 – 0.65", "Cv = 0.97 – 0.99"),
                listOf("Head Loss", "Very low (~10%)", "High (40–60%)", "Negligible"),
                listOf("Cost & Size", "Expensive, bulky", "Cheap, compact plate", "Low cost, small probe"),
                listOf("Orientation", "Horizontal / inclined / vertical", "Any pipe axis", "Facing oncoming flow")
            )
        )
    )

    val diagramSpecs: List<DiagramSpec> = listOf(
        DiagramSpec(
            id = "euler",
            title = "1. Fluid Element along a Streamline (Euler's Equation)",
            caption = "Cylindrical elemental volume of cross-section dA and length ds inclined at angle θ to horizontal, showing pressure forces and weight component.",
            examHighlights = listOf(
                "Inlet pressure force = p·dA; Outlet force = (p + (∂p/∂s)ds)·dA",
                "Weight component opposing motion = ρ·g·dA·ds·cosθ where cosθ = dz/ds",
                "Result: dp/ρ + V·dV + g·dz = 0"
            )
        ),
        DiagramSpec(
            id = "venturi",
            title = "2. Horizontal Venturimeter with U-Tube Manometer",
            caption = "Full assembly showing inlet pipe (section 1), convergent cone (20°–22°), throat (section 2), divergent cone (5°–7°), pressure taps, and mercury differential manometer.",
            examHighlights = listOf(
                "Divergent angle is smaller than convergent angle to prevent boundary-layer separation and eddy loss.",
                "Mercury depression on left? No — higher pressure P₁ pushes Hg DOWN in left limb and UP by x in right limb.",
                "Head difference: h = x(Sm/S − 1) in meters of flowing fluid."
            )
        ),
        DiagramSpec(
            id = "orifice_pitot",
            title = "3. Orifice Meter (Vena Contracta) & Pitot Tube",
            caption = "Side-by-side schematics showing minimum jet contraction (vena contracta) downstream of sharp-edged orifice and stagnation pressure rise in an L-shaped Pitot tube.",
            examHighlights = listOf(
                "Vena contracta occurs ≈ d₀/2 downstream of orifice plate; Cc = Ac/a₀ ≈ 0.62–0.64.",
                "Pitot tube stagnation point S has V = 0; liquid rises by h = V²/2g above static piezometer level."
            )
        ),
        DiagramSpec(
            id = "pipe_bend",
            title = "4. Force Diagram on a Reducing Pipe Bend",
            caption = "Control volume enclosing a horizontal reducing bend deflecting flow through angle θ, with inlet/outlet pressure forces, velocity vectors, and resultant reaction force.",
            examHighlights = listOf(
                "Pressure forces always act INWARD toward the control volume fluid (compressive).",
                "Solve ∑Fx and ∑Fy on fluid first, then reverse signs to get force exerted BY fluid ON the bend."
            )
        ),
        DiagramSpec(
            id = "flow_net",
            title = "5. Orthogonal Flow Net Grid (φ = C & ψ = C)",
            caption = "Curvilinear square grid formed by equipotential lines (φ) intersecting streamlines (ψ) perpendicularly at 90°, showing converging flow acceleration.",
            examHighlights = listOf(
                "Every mesh intersection angle is strictly 90° (Cauchy-Riemann orthogonality).",
                "Tightly spaced streamlines indicate higher velocity (V = Δψ/Δn) and lower static pressure."
            )
        )
    )
}
