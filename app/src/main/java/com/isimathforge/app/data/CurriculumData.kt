package com.isimathforge.app.data

import com.isimathforge.app.model.MathBook
import com.isimathforge.app.model.MathTrack
import com.isimathforge.app.model.MathChapter
import com.isimathforge.app.model.PracticeQuestion
import com.isimathforge.app.model.PriorityTag

object CurriculumData {

    val basicBooks: List<MathBook> = listOf(
        MathBook(1, "Book 1: Arithmetic & Number Systems", "Arithmetic", "Ch. 1-5 • Core Number Theory Foundation", 0xFF6366F1, listOf(1, 2, 3, 4, 5)),
        MathBook(2, "Book 2: Algebra", "Algebra", "Ch. 6-11 • Polynomials, Roots & Proofs", 0xFF8B5CF6, listOf(6, 7, 8, 9, 10, 11)),
        MathBook(3, "Book 3: Geometry", "Geometry", "Ch. 12-15 • Euclidean Proofs & Circles", 0xFF06B6D4, listOf(12, 13, 14, 15)),
        MathBook(4, "Book 4: Coordinate Geometry", "Coordinate", "Ch. 16-18 • Lines, Circles & Graphs", 0xFF10B981, listOf(16, 17, 18)),
        MathBook(5, "Book 5: Trigonometry", "Trigonometry", "Ch. 19-20 • Radians, Identities & Unit Circle", 0xFFF59E0B, listOf(19, 20)),
        MathBook(6, "Book 6: Mensuration", "Mensuration", "Ch. 21-22 • 2D Areas & 3D Volumes", 0xFFEC4899, listOf(21, 22)),
        MathBook(7, "Book 7: Statistics & Probability", "Stats & Prob", "Ch. 23-25 • Counting, Dispersion & B.Stat Core", 0xFFEF4444, listOf(23, 24, 25))
    )

    val basicChapters: List<MathChapter> = listOf(
        // BOOK 1: ARITHMETIC & NUMBER SYSTEMS
        MathChapter(
            id = 1, bookId = 1,
            title = "Numbers, Operations & BODMAS",
            prerequisites = "None",
            higherMathRole = "Algebraic fluency, sign accuracy",
            priority = PriorityTag.ESSENTIAL, hours = 6,
            conceptSummary = "Every higher math proof fails if sign rules or operator precedence slip. Natural (N), Whole (W), Integer (Z), Rational (Q), and Real (R) numbers form a nested hierarchy. Strict BODMAS/PEMDAS evaluates Brackets -> Orders (powers/roots) -> Division & Multiplication (left-to-right) -> Addition & Subtraction (left-to-right).",
            keyFormulas = listOf(
                "N ⊂ W ⊂ Z ⊂ Q ⊂ R",
                "(-a) × (-b) = +ab,  (-a) × (+b) = -ab",
                "a(b + c) = ab + ac  (Distributive Law)",
                "Division & Multiplication have EQUAL priority: evaluate Left to Right"
            ),
            workedExample = "Evaluate: 24 ÷ 6 × 2 + (-3)² - 4.\nStep 1 (Order): (-3)² = 9.\nStep 2 (Left-to-Right ÷ and ×): 24 ÷ 6 = 4, then 4 × 2 = 8.\nStep 3 (+ and -): 8 + 9 - 4 = 13.",
            commonMistake = "Doing 6 × 2 = 12 before 24 ÷ 6. Division and multiplication share equal precedence and MUST be evaluated left-to-right.",
            isiTip = "In ISI UGA MCQs, test boundary signs (0, -1, 1) and check parentheses carefully before expanding.",
            curatedQuestions = listOf(
                PracticeQuestion("c1_1", 1, "Evaluate: 36 ÷ 6 × 3 - (-2)³", listOf("26", "10", "14", "2"), 0, "36 ÷ 6 = 6; 6 × 3 = 18; (-2)³ = -8; 18 - (-8) = 26."),
                PracticeQuestion("c1_2", 1, "Which number set inclusion is strictly correct?", listOf("Z ⊂ W", "Q ⊂ Z", "W ⊂ Z ⊂ Q", "R ⊂ Q"), 2, "Whole numbers (0,1,2..) are inside Integers Z, which are inside Rationals Q."),
                PracticeQuestion("c1_3", 1, "Compute: 5 - [3 - (2 - 6)]", listOf("-2", "0", "-4", "2"), 0, "2 - 6 = -4; 3 - (-4) = 7; 5 - 7 = -2.")
            )
        ),
        MathChapter(
            id = 2, bookId = 1,
            title = "Factors, Primes, Divisibility, HCF/LCM",
            prerequisites = "Ch. 1",
            higherMathRole = "Elementary Number Theory (ISI core)",
            priority = PriorityTag.ESSENTIAL, hours = 8,
            conceptSummary = "By the Fundamental Theorem of Arithmetic, every integer n > 1 factors uniquely into primes: n = p1^a1 · p2^a2 ... pk^ak. From this single factorization you instantly get the count of divisors τ(n), HCF (minimum powers), and LCM (maximum powers). Euclid's division lemma a = bq + r drives gcd computation and modular reasoning.",
            keyFormulas = listOf(
                "HCF(a, b) × LCM(a, b) = a × b",
                "Number of divisors: τ(n) = (a₁ + 1)(a₂ + 1)...(aₖ + 1)",
                "Divisibility by 9: sum of digits divisible by 9",
                "Divisibility by 11: |(sum odd pos) - (sum even pos)| divisible by 11"
            ),
            workedExample = "How many positive divisors does 72 have?\n72 = 2³ × 3².\nτ(72) = (3 + 1)(2 + 1) = 4 × 3 = 12 divisors.",
            commonMistake = "Thinking 1 is a prime number. 1 is NEITHER prime nor composite; 2 is the smallest and only even prime.",
            isiTip = "Perfect squares ALWAYS have an ODD number of positive divisors because every prime exponent a_i is even.",
            curatedQuestions = listOf(
                PracticeQuestion("c2_1", 2, "How many positive divisors does 120 have?", listOf("12", "16", "14", "18"), 1, "120 = 2³ × 3¹ × 5¹ -> τ(120) = (3+1)(1+1)(1+1) = 16."),
                PracticeQuestion("c2_2", 2, "If HCF(a, b) = 12 and LCM(a, b) = 180, with a = 36, find b.", listOf("48", "60", "72", "54"), 1, "b = (HCF × LCM) / a = (12 × 180) / 36 = 60."),
                PracticeQuestion("c2_3", 2, "Which integer has an ODD number of positive divisors?", listOf("48", "72", "144", "180"), 2, "Only perfect squares have an odd number of divisors; 144 = 12².")
            )
        ),
        MathChapter(
            id = 3, bookId = 1,
            title = "Fractions, Decimals, Ratios & Averages",
            prerequisites = "Ch. 1-2",
            higherMathRole = "Rational expressions, probability",
            priority = PriorityTag.ESSENTIAL, hours = 8,
            conceptSummary = "A rational number p/q (in lowest terms) terminates as a decimal if and only if q has only 2 and 5 as prime factors. Ratios compare quantities multiplicatively. Weighted averages and harmonic mean (for equal-distance speeds) are classic traps in entrance exams.",
            keyFormulas = listOf(
                "Average Speed (equal distances u, v): v_avg = 2uv / (u + v)",
                "Weighted Mean: x̄ = (w₁x₁ + w₂x₂ + ...) / (w₁ + w₂ + ...)",
                "Percentage Change: ((New - Old) / Old) × 100%",
                "Successive % changes a% and b%: net = a + b + (ab / 100)%"
            ),
            workedExample = "A car travels A to B at 40 km/h and returns at 60 km/h. Find average speed.\nEqual distance => Harmonic mean: 2(40)(60)/(40+60) = 4800/100 = 48 km/h (NOT 50!).",
            commonMistake = "Averaging speeds as (u + v)/2 when distances are equal instead of using 2uv/(u + v).",
            isiTip = "Use Componendo & Dividendo: if a/b = c/d then (a+b)/(a-b) = (c+d)/(c-d) to simplify ugly rational equations fast.",
            curatedQuestions = listOf(
                PracticeQuestion("c3_1", 3, "A train goes at 30 km/h and returns the same route at 60 km/h. Average speed?", listOf("45 km/h", "40 km/h", "42 km/h", "48 km/h"), 1, "Equal distance -> 2×30×60 / (30+60) = 3600 / 90 = 40 km/h."),
                PracticeQuestion("c3_2", 3, "A price rises 20% then drops 20%. Net change is:", listOf("0%", "-4%", "+4%", "-2%"), 1, "Net = 20 - 20 + (20)(-20)/100 = -4%."),
                PracticeQuestion("c3_3", 3, "Which fraction has a TERMINATING decimal expansion?", listOf("7/30", "11/24", "13/40", "5/14"), 2, "40 = 2³ × 5¹ has only prime factors 2 and 5.")
            )
        ),
        MathChapter(
            id = 4, bookId = 1,
            title = "Powers, Exponents, Roots & Estimation",
            prerequisites = "Ch. 1-3",
            higherMathRole = "Calculus, indices, binomial theorem",
            priority = PriorityTag.ESSENTIAL, hours = 8,
            conceptSummary = "Exponents compress repeated multiplication and obey strict laws when bases match. Fractional exponents bridge powers and roots: a^(m/n) = (ⁿ√a)^m. Scientific notation and bounding roots (e.g., √50 lies just above 7) let you estimate without a calculator.",
            keyFormulas = listOf(
                "aᵐ · aⁿ = aᵐ⁺ⁿ,   aᵐ / aⁿ = aᵐ⁻ⁿ",
                "(aᵐ)ⁿ = aᵐⁿ,   a⁻ⁿ = 1 / aⁿ,   a⁰ = 1 (a ≠ 0)",
                "a^(m/n) = (ⁿ√a)ᵐ",
                "Principal root √(x²) = |x| ≥ 0"
            ),
            workedExample = "Simplify (27)^(-2/3).\n27 = 3³, so (3³)^(-2/3) = 3^(-2) = 1/9.",
            commonMistake = "Confusing (2³)² = 2⁶ = 64 with 2^(3²) = 2⁹ = 512. Power towers evaluate TOP-DOWN.",
            isiTip = "To compare huge powers like 2^300 vs 3^200, rewrite with a common outer exponent: (2³)^100 = 8^100 vs (3²)^100 = 9^100.",
            curatedQuestions = listOf(
                PracticeQuestion("c4_1", 4, "Evaluate (16)^(3/4):", listOf("4", "8", "12", "64"), 1, "16 = 2⁴ -> (2⁴)^(3/4) = 2³ = 8."),
                PracticeQuestion("c4_2", 4, "Which is larger: 2^300 or 3^200?", listOf("2^300", "3^200", "They are equal", "Cannot determine"), 1, "2^300 = (2³)^100 = 8^100 < 9^100 = (3²)^100 = 3^200."),
                PracticeQuestion("c4_3", 4, "Evaluate 2^(3²) ÷ (2³)²:", listOf("1", "4", "8", "16"), 2, "2^9 ÷ 2^6 = 2^3 = 8.")
            )
        ),
        MathChapter(
            id = 5, bookId = 1,
            title = "Real Numbers, |x|, Surds & Logarithms",
            prerequisites = "Ch. 3-4",
            higherMathRole = "Functions, inequalities, limits",
            priority = PriorityTag.ESSENTIAL, hours = 10,
            conceptSummary = "Absolute value |x| measures distance from 0 on the real line. Surds are irrational roots simplified by rationalizing denominators using conjugates. Logarithms are the inverse of exponentials: log_b(x) = y <=> b^y = x (with b > 0, b ≠ 1, x > 0).",
            keyFormulas = listOf(
                "√(a²) = |a|;   |x - a| < r <=> a - r < x < a + r",
                "Triangle Inequality: |a + b| ≤ |a| + |b|",
                "log_b(xy) = log_b(x) + log_b(y),   log_b(xᵏ) = k·log_b(x)",
                "Change of Base: log_b(a) = ln(a) / ln(b) = 1 / log_a(b)"
            ),
            workedExample = "Solve log₂(x - 1) = 3.\nDomain: x - 1 > 0 => x > 1.\nExponentiate: x - 1 = 2³ = 8 => x = 9 (valid).",
            commonMistake = "Writing √(x²) = x (wrong when x < 0!) or forgetting domain checks (argument > 0, base > 0 and ≠ 1) in log equations.",
            isiTip = "For surd simplification √(a ± 2√b), find two numbers p, q with p + q = a and pq = b; then result is √p ± √q.",
            curatedQuestions = listOf(
                PracticeQuestion("c5_1", 5, "Find the value of log₂(32) + log₃(1/9):", listOf("3", "7", "5", "2"), 0, "log₂(32) = 5 and log₃(3⁻²) = -2, so 5 + (-2) = 3."),
                PracticeQuestion("c5_2", 5, "Simplify √(7 + 4√3):", listOf("2 + √3", "3 + √2", "1 + 2√3", "√5 + √2"), 0, "7 + 4√3 = 7 + 2√12 = (2 + √3)² since 4 + 3 = 7 and 4×3 = 12."),
                PracticeQuestion("c5_3", 5, "How many integers x satisfy |x - 3| ≤ 2?", listOf("3", "4", "5", "6"), 2, "1 ≤ x ≤ 5 gives integers {1, 2, 3, 4, 5} -> 5 integers.")
            )
        ),

        // BOOK 2: ALGEBRA
        MathChapter(
            id = 6, bookId = 2,
            title = "Expressions, Operations & Identities",
            prerequisites = "Ch. 1, 4",
            higherMathRole = "Universal language of higher math",
            priority = PriorityTag.ESSENTIAL, hours = 8,
            conceptSummary = "Algebraic identities are equations true for ALL variable values. Mastering squares, cubes, symmetric sums (x + 1/x), and the AM-GM inequality turns brutal competition expressions into 2-line solutions.",
            keyFormulas = listOf(
                "(a ± b)² = a² ± 2ab + b²;   a² - b² = (a - b)(a + b)",
                "a³ ± b³ = (a ± b)(a² ∓ ab + b²)",
                "a³ + b³ + c³ - 3abc = (a+b+c)(a²+b²+c²-ab-bc-ca)",
                "AM-GM (a, b > 0): (a + b)/2 ≥ √(ab), equality iff a = b"
            ),
            workedExample = "If x + 1/x = 5, find x² + 1/x².\nSquare both sides: (x + 1/x)² = x² + 2 + 1/x² = 25 => x² + 1/x² = 23.",
            commonMistake = "Writing (a + b)² = a² + b² (missing the 2ab middle term!).",
            isiTip = "Whenever a + b + c = 0, immediately trigger a³ + b³ + c³ = 3abc. ISI loves this identity!",
            curatedQuestions = listOf(
                PracticeQuestion("c6_1", 6, "If x + 1/x = 4, find x² + 1/x²:", listOf("16", "14", "18", "12"), 1, "(x + 1/x)² - 2 = 16 - 2 = 14."),
                PracticeQuestion("c6_2", 6, "For x > 0, the minimum value of x + 9/x is:", listOf("3", "6", "9", "18"), 1, "By AM-GM: x + 9/x ≥ 2√(x · 9/x) = 2(3) = 6, achieved at x = 3."),
                PracticeQuestion("c6_3", 6, "If a + b + c = 0, then (a³ + b³ + c³) / (abc) equals:", listOf("0", "1", "3", "-3"), 2, "Since a+b+c = 0, a³ + b³ + c³ = 3abc, so the ratio is 3.")
            )
        ),
        MathChapter(
            id = 7, bookId = 2,
            title = "Factorization & Algebraic Fractions",
            prerequisites = "Ch. 2, 3, 6",
            higherMathRole = "Limits, rational functions",
            priority = PriorityTag.ESSENTIAL, hours = 10,
            conceptSummary = "Factorization reverses expansion: pull out common factors first, then check difference of squares, splitting the middle term, grouping, Sophie Germain (a⁴ + 4b⁴), and cyclic symmetry. Always track excluded domain values where denominators vanish.",
            keyFormulas = listOf(
                "x² + (a+b)x + ab = (x + a)(x + b)",
                "Sophie Germain: a⁴ + 4b⁴ = (a² + 2b² - 2ab)(a² + 2b² + 2ab)",
                "Partial Fractions: 1/(x(x+1)) = 1/x - 1/(x+1)  (Telescoping)",
                "Cancel factors ONLY when denominator ≠ 0"
            ),
            workedExample = "Simplify (x² - 9) / (x² - 5x + 6) for x ≠ 2, 3.\nNumerator = (x - 3)(x + 3); Denominator = (x - 3)(x - 2).\nResult = (x + 3)/(x - 2).",
            commonMistake = "Cancelling additive terms like (x + 2)/x -> 2 (ILLEGAL! Only common multiplicative factors cancel).",
            isiTip = "Use telescoping partial fractions 1/(k(k+1)) = 1/k - 1/(k+1) to collapse long rational series instantly.",
            curatedQuestions = listOf(
                PracticeQuestion("c7_1", 7, "Factorize completely: x² - 7x + 12", listOf("(x-3)(x-4)", "(x+3)(x+4)", "(x-2)(x-6)", "(x-1)(x-12)"), 0, "Sum = -7, Product = 12 => -3 and -4 => (x-3)(x-4)."),
                PracticeQuestion("c7_2", 7, "Evaluate 1/(1·2) + 1/(2·3) + ... + 1/(9·10):", listOf("8/9", "9/10", "10/11", "1"), 1, "Telescopes to (1 - 1/2) + (1/2 - 1/3) + ... + (1/9 - 1/10) = 1 - 1/10 = 9/10."),
                PracticeQuestion("c7_3", 7, "Factorize 4x² - 25y²:", listOf("(2x-5y)²", "(2x-5y)(2x+5y)", "(4x-5y)(x+5y)", "4(x-5y)(x+5y)"), 1, "Difference of squares: (2x)² - (5y)² = (2x-5y)(2x+5y).")
            )
        ),
        MathChapter(
            id = 8, bookId = 2,
            title = "Linear Equations & Inequalities",
            prerequisites = "Ch. 5-7",
            higherMathRole = "Systems, linear programming, domains",
            priority = PriorityTag.ESSENTIAL, hours = 10,
            conceptSummary = "A 2×2 linear system a₁x + b₁y = c₁ and a₂x + b₂y = c₂ has a unique solution iff a₁/a₂ ≠ b₁/b₂ (determinant a₁b₂ - a₂b₁ ≠ 0). For inequalities, multiplying or dividing by a NEGATIVE number FLIPS the inequality sign. Use the Wavy Curve (sign chart) method for rational/polynomial inequalities.",
            keyFormulas = listOf(
                "Unique solution: a₁/a₂ ≠ b₁/b₂",
                "No solution (parallel): a₁/a₂ = b₁/b₂ ≠ c₁/c₂",
                "Infinite solutions (coincident): a₁/a₂ = b₁/b₂ = c₁/c₂",
                "If c < 0 and a < b, then ac > bc (sign flips!)"
            ),
            workedExample = "Solve -3x + 5 ≤ 14.\nSubtract 5: -3x ≤ 9.\nDivide by -3 (flip sign!): x ≥ -3.",
            commonMistake = "Cross-multiplying an inequality (x+1)/(x-2) > 0 by (x-2) without knowing the sign of (x-2). Always bring to one side and use a sign chart!",
            isiTip = "For Wavy Curve: move everything to LHS, factor numerator & denominator, mark critical points, and flip signs only across odd-multiplicity roots.",
            curatedQuestions = listOf(
                PracticeQuestion("c8_1", 8, "Solve for x: 5 - 2x > 11", listOf("x > -3", "x < -3", "x > 3", "x < 3"), 1, "-2x > 6 => divide by -2 and flip => x < -3."),
                PracticeQuestion("c8_2", 8, "For what k do 2x + 3y = 7 and 4x + ky = 10 have NO solution?", listOf("k = 3", "k = 6", "k = 5", "k = -6"), 1, "Parallel condition: 2/4 = 3/k ≠ 7/10 => k = 6."),
                PracticeQuestion("c8_3", 8, "Solve (x - 1)(x - 4) < 0:", listOf("x < 1 or x > 4", "1 < x < 4", "x ≤ 4", "1 ≤ x ≤ 4"), 1, "Quadratic opens upward, so it is negative strictly between its roots: 1 < x < 4.")
            )
        ),
        MathChapter(
            id = 9, bookId = 2,
            title = "Quadratics & Nature of Roots",
            prerequisites = "Ch. 6-8",
            higherMathRole = "Theory of equations, calculus",
            priority = PriorityTag.ESSENTIAL, hours = 10,
            conceptSummary = "For ax² + bx + c = 0 (a ≠ 0), the discriminant Δ = b² - 4ac governs the roots: Δ > 0 gives two distinct real roots, Δ = 0 one repeated real root, Δ < 0 complex conjugate roots. Vieta's formulas connect roots directly to coefficients without ever solving for the roots.",
            keyFormulas = listOf(
                "Quadratic Formula: x = (-b ± √(b² - 4ac)) / (2a)",
                "Discriminant: Δ = b² - 4ac",
                "Vieta's Formulas: α + β = -b/a,   αβ = c/a",
                "Vertex of y = ax²+bx+c: (-b/(2a), -Δ/(4a))"
            ),
            workedExample = "If α, β are roots of x² - 5x + 6 = 0, find α² + β².\nα + β = 5, αβ = 6.\nα² + β² = (α+β)² - 2αβ = 25 - 12 = 13.",
            commonMistake = "Assuming ax² + bx + c > 0 for all real x needs only Δ < 0. You MUST ALSO require a > 0!",
            isiTip = "A quadratic with rational coefficients and irrational root p + √q automatically has p - √q as its conjugate root.",
            curatedQuestions = listOf(
                PracticeQuestion("c9_1", 9, "For x² - 6x + k = 0 to have equal real roots, k must be:", listOf("3", "6", "9", "12"), 2, "Δ = (-6)² - 4(1)(k) = 0 => 36 = 4k => k = 9."),
                PracticeQuestion("c9_2", 9, "If α, β are roots of 2x² - 8x + 3 = 0, find α + β and αβ:", listOf("4 and 3/2", "-4 and 3/2", "8 and 3", "4 and 3"), 0, "α + β = -(-8)/2 = 4; αβ = 3/2."),
                PracticeQuestion("c9_3", 9, "Minimum value of f(x) = x² - 4x + 7 for real x is:", listOf("7", "3", "2", "1"), 1, "Complete the square: (x - 2)² + 3 ≥ 3.")
            )
        ),
        MathChapter(
            id = 10, bookId = 2,
            title = "Polynomials, Remainder & Factor Thms",
            prerequisites = "Ch. 6-9",
            higherMathRole = "ISI core polynomial algebra",
            priority = PriorityTag.ESSENTIAL, hours = 10,
            conceptSummary = "Division algorithm for polynomials: P(x) = D(x)Q(x) + R(x) with deg(R) < deg(D). By the Remainder Theorem, dividing P(x) by (x - a) leaves remainder P(a). By the Factor Theorem, (x - a) divides P(x) iff P(a) = 0. Rational Root Theorem narrows integer/rational roots to factors of constant term over leading coefficient.",
            keyFormulas = listOf(
                "Remainder Theorem: P(x) mod (x - a) = P(a)",
                "Factor Theorem: (x - a) | P(x) <=> P(a) = 0",
                "Cubic Vieta (ax³+bx²+cx+d=0): Σr = -b/a, Σr₁r₂ = c/a, r₁r₂r₃ = -d/a",
                "Sum of coefficients = P(1);  Constant term = P(0)"
            ),
            workedExample = "Find remainder when P(x) = x³ - 4x + 5 is divided by (x - 2).\nBy Remainder Theorem: P(2) = 8 - 8 + 5 = 5.",
            commonMistake = "When dividing by (x - a)(x - b), assuming the remainder is a constant. A quadratic divisor allows a LINEAR remainder Ax + B!",
            isiTip = "For any polynomial P(x), the sum of even-power coefficients is (P(1) + P(-1))/2.",
            curatedQuestions = listOf(
                PracticeQuestion("c10_1", 10, "Remainder when P(x) = x⁴ - 3x² + 2x - 1 is divided by (x - 1):", listOf("-1", "0", "1", "2"), 0, "P(1) = 1 - 3 + 2 - 1 = -1."),
                PracticeQuestion("c10_2", 10, "If (x + 2) is a factor of x³ + kx + 6, find k:", listOf("1", "-1", "2", "-2"), 1, "P(-2) = -8 - 2k + 6 = 0 => -2k = 2 => k = -1."),
                PracticeQuestion("c10_3", 10, "Sum of all coefficients of (2x - 1)⁵ is:", listOf("1", "32", "-1", "0"), 0, "Plug x = 1: (2(1) - 1)⁵ = 1⁵ = 1.")
            )
        ),
        MathChapter(
            id = 11, bookId = 2,
            title = "Functions, AP/GP, Induction & Proofs",
            prerequisites = "Ch. 5-10",
            higherMathRole = "Calculus, sequences, UGB proofs",
            priority = PriorityTag.ESSENTIAL, hours = 12,
            conceptSummary = "A function f: A -> B assigns each input exactly one output (injective = 1-1, surjective = onto, bijective = invertible). Arithmetic Progressions add a constant d; Geometric Progressions multiply by r. Mathematical Induction proves P(n) for all n ≥ 1 via Base Case + Inductive Step.",
            keyFormulas = listOf(
                "AP: aₙ = a + (n-1)d,   Sₙ = (n/2)[2a + (n-1)d]",
                "GP: aₙ = arⁿ⁻¹,   Sₙ = a(rⁿ - 1)/(r - 1),   S_∞ = a/(1 - r) for |r| < 1",
                "Σk = n(n+1)/2,   Σk² = n(n+1)(2n+1)/6,   Σk³ = [n(n+1)/2]²",
                "Induction: Verify P(1), then prove P(k) => P(k+1)"
            ),
            workedExample = "Find the infinite sum 6 + 3 + 3/2 + 3/4 + ...\nHere a = 6, r = 1/2 (|r| < 1). S_∞ = 6 / (1 - 1/2) = 12.",
            commonMistake = "Using S_∞ = a/(1-r) when |r| ≥ 1 (series diverges!).",
            isiTip = "In ISI UGB proofs, never skip the Base Case in Induction—and for strong induction, assume P(1)...P(k) all hold.",
            curatedQuestions = listOf(
                PracticeQuestion("c11_1", 11, "Sum of first 20 natural numbers (1 + 2 + ... + 20):", listOf("200", "210", "220", "190"), 1, "n(n+1)/2 = 20 × 21 / 2 = 210."),
                PracticeQuestion("c11_2", 11, "Find the infinite GP sum: 4 + 2 + 1 + 1/2 + ...", listOf("6", "8", "10", "12"), 1, "a = 4, r = 1/2 => S_∞ = 4 / (1 - 1/2) = 8."),
                PracticeQuestion("c11_3", 11, "If f(x) = 2x + 3 and g(x) = x², find f(g(2)):", listOf("11", "49", "14", "19"), 0, "g(2) = 4, then f(4) = 2(4) + 3 = 11.")
            )
        ),

        // BOOK 3: GEOMETRY
        MathChapter(
            id = 12, bookId = 3,
            title = "Points, Lines, Angles & Transversals",
            prerequisites = "Ch. 1, 8",
            higherMathRole = "Logical deduction, coordinate geometry",
            priority = PriorityTag.ESSENTIAL, hours = 6,
            conceptSummary = "Euclidean geometry builds from axioms: linear pairs sum to 180°, vertically opposite angles are equal, and a transversal cutting parallel lines creates equal corresponding and alternate interior angles, while co-interior angles are supplementary (180°).",
            keyFormulas = listOf(
                "Complementary: α + β = 90°;   Supplementary: α + β = 180°",
                "Parallel lines + transversal: Alternate Interior angles are EQUAL",
                "Co-interior (same-side) angles sum to 180°",
                "Angles around a point sum to 360°"
            ),
            workedExample = "Two supplementary angles are in ratio 2:3. Find the larger angle.\n2x + 3x = 180° => x = 36° => larger angle = 3(36°) = 108°.",
            commonMistake = "Assuming lines are parallel just because they look parallel in a diagram—always verify via angle equality.",
            isiTip = "Draw an auxiliary parallel line through any 'bend' (zig-zag) between two parallel lines to split angles instantly.",
            curatedQuestions = listOf(
                PracticeQuestion("c12_1", 12, "An angle is 20° more than its complement. Find the angle:", listOf("35°", "55°", "65°", "45°"), 1, "x + (x - 20) = 90 => 2x = 110 => x = 55°."),
                PracticeQuestion("c12_2", 12, "Two co-interior angles between parallel lines are 3x and 2x + 30°. Find x:", listOf("25°", "30°", "35°", "40°"), 1, "3x + 2x + 30 = 180 => 5x = 150 => x = 30°."),
                PracticeQuestion("c12_3", 12, "Exterior angle of a triangle equals:", listOf("Sum of all 3 interior angles", "Sum of two opposite interior angles", "180° minus adjacent angle only", "90°"), 1, "Exterior angle theorem: Ext = sum of the two remote interior angles.")
            )
        ),
        MathChapter(
            id = 13, bookId = 3,
            title = "Triangles, Congruence, Similarity & Pyth.",
            prerequisites = "Ch. 3, 8, 12",
            higherMathRole = "Trigonometry, Olympiad geometry",
            priority = PriorityTag.ESSENTIAL, hours = 10,
            conceptSummary = "Triangles are the building blocks of geometry. Congruence criteria (SSS, SAS, ASA, AAS, RHS) prove identical shapes; Similarity (AA, SAS, SSS) preserves angles and scales sides by k (and areas by k²). Pythagoras, Angle Bisector Theorem, and Stewart/Apollonius govern metric relations.",
            keyFormulas = listOf(
                "Triangle Inequality: a + b > c for all sides",
                "Pythagoras: a² + b² = c² (Right triangle)",
                "Similar Triangles: Area₁ / Area₂ = (side₁ / side₂)²",
                "Angle Bisector Theorem: BD / DC = AB / AC"
            ),
            workedExample = "Two similar triangles have sides in ratio 3:5. If the smaller area is 27 cm², find the larger area.\nArea ratio = (3/5)² = 9/25 => Larger area = 27 × 25/9 = 75 cm².",
            commonMistake = "Using SSA (Side-Side-Angle) to claim congruence—SSA is NOT a valid congruence test!",
            isiTip = "Memorize key Pythagorean triples: (3,4,5), (5,12,13), (7,24,25), (8,15,17) to spot right angles immediately.",
            curatedQuestions = listOf(
                PracticeQuestion("c13_1", 13, "In ΔABC, AD bisects ∠A with AB=6, AC=9, BC=10. Find BD:", listOf("3", "4", "5", "6"), 1, "BD/DC = AB/AC = 6/9 = 2/3. Total 5 parts = 10 => BD = 4."),
                PracticeQuestion("c13_2", 13, "Two similar triangles have perimeters 12 and 18. Ratio of their areas:", listOf("2:3", "4:9", "3:4", "8:27"), 1, "Side ratio = 12:18 = 2:3 => Area ratio = 2²:3² = 4:9."),
                PracticeQuestion("c13_3", 13, "Which side triple CANNOT form a triangle?", listOf("5, 7, 11", "6, 8, 10", "4, 5, 9", "7, 7, 13"), 2, "4 + 5 = 9 is NOT strictly greater than 9 (degenerate line).")
            )
        ),
        MathChapter(
            id = 14, bookId = 3,
            title = "Quadrilaterals & Polygons",
            prerequisites = "Ch. 12-13",
            higherMathRole = "Mensuration, vector geometry",
            priority = PriorityTag.IMPORTANT, hours = 6,
            conceptSummary = "Every n-sided simple polygon splits into (n - 2) triangles, so interior angles sum to (n - 2)180° while exterior angles of ANY convex polygon always sum to 360°. Know the exact hierarchy: Trapezium -> Parallelogram -> Rectangle / Rhombus -> Square.",
            keyFormulas = listOf(
                "Sum of Interior Angles = (n - 2) × 180°",
                "Each Exterior Angle (regular n-gon) = 360° / n",
                "Number of Diagonals = n(n - 3) / 2",
                "Rhombus Area = ½ × d₁ × d₂  (diagonals bisect at 90°)"
            ),
            workedExample = "How many diagonals does a regular octagon (n = 8) have?\nDiagonals = 8(8 - 3)/2 = 8 × 5 / 2 = 20.",
            commonMistake = "Thinking diagonals of a parallelogram always bisect angles—that holds only for a Rhombus/Square.",
            isiTip = "To find the number of sides of a regular polygon given its interior angle θ, compute exterior = 180° - θ, then n = 360°/(180° - θ).",
            curatedQuestions = listOf(
                PracticeQuestion("c14_1", 14, "How many diagonals does a decagon (10 sides) have?", listOf("30", "35", "40", "45"), 1, "n(n-3)/2 = 10 × 7 / 2 = 35."),
                PracticeQuestion("c14_2", 14, "Each interior angle of a regular polygon is 150°. Number of sides n:", listOf("10", "12", "15", "18"), 1, "Exterior angle = 180° - 150° = 30° => n = 360°/30° = 12."),
                PracticeQuestion("c14_3", 14, "A rhombus has diagonals 10 cm and 24 cm. Its perimeter is:", listOf("52 cm", "48 cm", "60 cm", "40 cm"), 0, "Half-diagonals are 5 and 12 => side = √(5²+12²) = 13 => Perimeter = 52 cm.")
            )
        ),
        MathChapter(
            id = 15, bookId = 3,
            title = "Circles, Theorems & Euclidean Proofs",
            prerequisites = "Ch. 12-14",
            higherMathRole = "ISI geometry, analytical geometry",
            priority = PriorityTag.ESSENTIAL, hours = 10,
            conceptSummary = "Circle theorems power Olympiad and ISI geometry: the central angle is twice the inscribed angle on the same arc; angle in a semicircle is 90°; opposite angles of a cyclic quadrilateral sum to 180°; tangents from an external point are equal; and Power of a Point unifies intersecting chords and secants.",
            keyFormulas = listOf(
                "Central Angle = 2 × Inscribed Angle (same arc)",
                "Cyclic Quadrilateral: ∠A + ∠C = 180°",
                "Power of a Point (Chords): PA · PB = PC · PD",
                "Tangent-Secant Theorem: PT² = PA · PB"
            ),
            workedExample = "A tangent PT from external point P has length 6, and secant PAB has PA = 4. Find AB.\nPT² = PA · PB => 36 = 4 · PB => PB = 9 => AB = 9 - 4 = 5.",
            commonMistake = "Confusing PB (the whole secant) with AB (the internal chord) in PT² = PA · PB.",
            isiTip = "Whenever you see two right angles subtending the same segment, immediately draw the circumcircle—those 4 points are concyclic!",
            curatedQuestions = listOf(
                PracticeQuestion("c15_1", 15, "Chords AB and CD intersect at P with PA=3, PB=8, PC=4. Find PD:", listOf("5", "6", "7", "8"), 1, "PA·PB = PC·PD => 3×8 = 4×PD => PD = 6."),
                PracticeQuestion("c15_2", 15, "In cyclic quadrilateral ABCD, ∠A = 72°. Find ∠C:", listOf("72°", "108°", "118°", "98°"), 1, "Opposite angles of a cyclic quad sum to 180° => ∠C = 180° - 72° = 108°."),
                PracticeQuestion("c15_3", 15, "Tangent from P to a circle of radius 5 has length 12. Distance from P to center:", listOf("13", "17", "11", "15"), 0, "Tangent ⊥ radius => d = √(5² + 12²) = 13.")
            )
        ),

        // BOOK 4: COORDINATE GEOMETRY
        MathChapter(
            id = 16, bookId = 4,
            title = "Cartesian Plane, Distance & Section",
            prerequisites = "Ch. 5, 8, 13",
            higherMathRole = "Analytic geometry, vectors",
            priority = PriorityTag.ESSENTIAL, hours = 8,
            conceptSummary = "Descartes turned geometry into algebra via (x, y) coordinates. Distance comes from Pythagoras, Section Formula locates points dividing a segment in ratio m:n, Centroid averages the 3 vertices, and the Shoelace Formula computes any polygon's area.",
            keyFormulas = listOf(
                "Distance: d = √[(x₂ - x₁)² + (y₂ - y₁)²]",
                "Section (m:n internal): ((mx₂ + nx₁)/(m+n), (my₂ + ny₁)/(m+n))",
                "Centroid of ΔABC: ((x₁+x₂+x₃)/3, (y₁+y₂+y₃)/3)",
                "Triangle Area = ½ |x₁(y₂-y₃) + x₂(y₃-y₁) + x₃(y₁-y₂)|"
            ),
            workedExample = "Find the distance between (-2, 1) and (4, 9).\nd = √[(4 - (-2))² + (9 - 1)²] = √(36 + 64) = √100 = 10.",
            commonMistake = "Swapping m and n in the section formula: m multiplies the FAR point (x₂, y₂), and n multiplies (x₁, y₁).",
            isiTip = "Three points are collinear if and only if the Shoelace triangle area equals 0 (or slopes match).",
            curatedQuestions = listOf(
                PracticeQuestion("c16_1", 16, "Distance between (1, -2) and (4, 2):", listOf("4", "5", "6", "7"), 1, "√[(4-1)² + (2-(-2))²] = √(9 + 16) = 5."),
                PracticeQuestion("c16_2", 16, "Centroid of triangle with vertices (0,0), (6,0), (3,9):", listOf("(3, 3)", "(4, 3)", "(3, 4)", "(2, 3)"), 0, "((0+6+3)/3, (0+0+9)/3) = (3, 3)."),
                PracticeQuestion("c16_3", 16, "Midpoint of (-4, 7) and (8, -3):", listOf("(2, 2)", "(4, 2)", "(2, 5)", "(6, 2)"), 0, "((-4+8)/2, (7-3)/2) = (2, 2).")
            )
        ),
        MathChapter(
            id = 17, bookId = 4,
            title = "Straight Lines, Slopes & Intersections",
            prerequisites = "Ch. 8, 16",
            higherMathRole = "Derivatives, tangent lines, 2D loci",
            priority = PriorityTag.ESSENTIAL, hours = 10,
            conceptSummary = "A line's slope m = (y₂ - y₁)/(x₂ - x₁) = tan θ captures its tilt. Parallel lines share equal slopes (m₁ = m₂); perpendicular lines satisfy m₁·m₂ = -1. Master Point-Slope, Intercept, and General forms along with the perpendicular distance from a point to a line.",
            keyFormulas = listOf(
                "Slope-Intercept: y = mx + c;   Point-Slope: y - y₁ = m(x - x₁)",
                "Perpendicular lines: m₁ · m₂ = -1",
                "Angle between lines: tan θ = |(m₁ - m₂) / (1 + m₁m₂)|",
                "Point-to-Line Distance: d = |ax₀ + by₀ + c| / √(a² + b²)"
            ),
            workedExample = "Distance from (2, -1) to line 3x + 4y - 7 = 0:\nd = |3(2) + 4(-1) - 7| / √(3² + 4²) = |6 - 4 - 7| / 5 = 5 / 5 = 1.",
            commonMistake = "Forgetting the absolute value bars in point-to-line distance or forgetting to bring c to the LHS (= 0).",
            isiTip = "For distance between parallel lines ax+by+c₁=0 and ax+by+c₂=0, ensure a and b match before using |c₁ - c₂|/√(a²+b²).",
            curatedQuestions = listOf(
                PracticeQuestion("c17_1", 17, "Slope of a line perpendicular to 2x - 3y + 5 = 0:", listOf("2/3", "-2/3", "-3/2", "3/2"), 2, "Given line has slope 2/3, so perpendicular slope is -3/2."),
                PracticeQuestion("c17_2", 17, "Perpendicular distance from origin (0,0) to 5x + 12y - 26 = 0:", listOf("1", "2", "3", "2.6"), 1, "|-26| / √(5²+12²) = 26 / 13 = 2."),
                PracticeQuestion("c17_3", 17, "x-intercept of the line 4x + 5y = 20 is:", listOf("4", "5", "20", "-5"), 1, "Set y = 0 => 4x = 20 => x = 5.")
            )
        ),
        MathChapter(
            id = 18, bookId = 4,
            title = "Circles & Graphs of Linear/Quadratics",
            prerequisites = "Ch. 9, 15-17",
            higherMathRole = "Conics, curve sketching",
            priority = PriorityTag.ESSENTIAL, hours = 8,
            conceptSummary = "A circle with center (h, k) and radius r has equation (x - h)² + (y - k)² = r². Expanding gives x² + y² + 2gx + 2fy + c = 0 with center (-g, -f) and radius √(g² + f² - c). A line is tangent to a circle iff its perpendicular distance from the center equals r.",
            keyFormulas = listOf(
                "Standard Circle: (x - h)² + (y - k)² = r²",
                "General Circle: x² + y² + 2gx + 2fy + c = 0;  Center (-g, -f), r = √(g²+f²-c)",
                "Diameter Form: (x - x₁)(x - x₂) + (y - y₁)(y - y₂) = 0",
                "Tangency Condition: d(Center, Line) = r"
            ),
            workedExample = "Find center and radius of x² + y² - 6x + 4y - 12 = 0.\nComplete squares: (x - 3)² + (y + 2)² = 12 + 9 + 4 = 25 => Center (3, -2), r = 5.",
            commonMistake = "Reading center of x² + y² - 6x + 4y = 0 as (-6, 4) instead of dividing by -2 to get (3, -2).",
            isiTip = "The parabola y = a(x - h)² + k has vertex (h, k); shifting f(x) to f(x - a) moves the graph RIGHT by a units.",
            curatedQuestions = listOf(
                PracticeQuestion("c18_1", 18, "Radius of circle x² + y² - 4x + 6y - 3 = 0:", listOf("3", "4", "5", "√10"), 1, "g = -2, f = 3, c = -3 => r = √(4 + 9 - (-3)) = √16 = 4."),
                PracticeQuestion("c18_2", 18, "Center of circle (x + 5)² + (y - 2)² = 49:", listOf("(5, -2)", "(-5, 2)", "(-5, -2)", "(5, 2)"), 1, "Match (x - h)² + (y - k)² => h = -5, k = 2."),
                PracticeQuestion("c18_3", 18, "Vertex of parabola y = 2(x - 3)² + 5 is:", listOf("(3, 5)", "(-3, 5)", "(3, -5)", "(6, 5)"), 0, "Minimum occurs at x = 3 where y = 5.")
            )
        ),

        // BOOK 5: TRIGONOMETRY
        MathChapter(
            id = 19, bookId = 5,
            title = "Angles, Radians & Trig Ratios",
            prerequisites = "Ch. 4, 13",
            higherMathRole = "Calculus, complex numbers, physics",
            priority = PriorityTag.ESSENTIAL, hours = 8,
            conceptSummary = "Radians measure angle as arc length divided by radius: π radians = 180°. In a right triangle, sin = Opp/Hyp, cos = Adj/Hyp, tan = Opp/Adj. Exact values at 0°, 30°, 45°, 60°, 90° and ASTC quadrant signs must be instant reflexes.",
            keyFormulas = listOf(
                "π rad = 180°;   Arc Length s = rθ;   Sector Area A = ½ r²θ (θ in rad)",
                "sin²θ + cos²θ = 1,   1 + tan²θ = sec²θ,   1 + cot²θ = csc²θ",
                "ASTC Signs: Q1 All+, Q2 Sin+, Q3 Tan+, Q4 Cos+",
                "sin(30°)=1/2, sin(45°)=√2/2, sin(60°)=√3/2"
            ),
            workedExample = "Convert 135° to radians and find sin(135°).\n135° = 135 × π/180 = 3π/4 rad. In Q2, sin(135°) = +sin(45°) = √2/2.",
            commonMistake = "Plugging degrees into s = rθ or A = ½r²θ—θ MUST be in radians!",
            isiTip = "Remember co-function shifts: sin(90° - θ) = cos θ, and for odd multiples of 90°, the function name flips (sin <-> cos, tan <-> cot).",
            curatedQuestions = listOf(
                PracticeQuestion("c19_1", 19, "Convert 240° to radians:", listOf("2π/3", "4π/3", "5π/6", "3π/4"), 1, "240 × π / 180 = 4π/3."),
                PracticeQuestion("c19_2", 19, "If sin θ = 3/5 and θ is in Q2, find cos θ:", listOf("4/5", "-4/5", "-3/4", "3/4"), 1, "In Q2 cosine is negative: cos θ = -√(1 - 9/25) = -4/5."),
                PracticeQuestion("c19_3", 19, "Arc length of a circle of radius 6 with central angle π/3:", listOf("π", "2π", "3π", "6π"), 1, "s = rθ = 6 × (π/3) = 2π.")
            )
        ),
        MathChapter(
            id = 20, bookId = 5,
            title = "Identities, Equations, Unit Circle & Graphs",
            prerequisites = "Ch. 11, 18-19",
            higherMathRole = "Periodic functions, integrals",
            priority = PriorityTag.ESSENTIAL, hours = 10,
            conceptSummary = "Compound-angle formulas sin(A ± B) and cos(A ± B) generate all double-angle, half-angle, and sum-to-product identities. On the unit circle, cos θ = x and sin θ = y, giving periodicity 2π for sin/cos and π for tan. Maximum/minimum of a sin θ + b cos θ is ±√(a² + b²).",
            keyFormulas = listOf(
                "sin(A ± B) = sinA cosB ± cosA sinB",
                "cos(A ± B) = cosA cosB ∓ sinA sinB",
                "sin(2A) = 2 sinA cosA;   cos(2A) = cos²A - sin²A = 1 - 2sin²A",
                "Range of a·sinθ + b·cosθ is [-√(a²+b²), +√(a²+b²)]"
            ),
            workedExample = "Find the maximum value of 3 sin x + 4 cos x + 2.\nMax of 3 sin x + 4 cos x is √(3² + 4²) = 5 => Overall max = 5 + 2 = 7.",
            commonMistake = "Writing sin(A + B) = sin A + sin B (FALSE!) or forgetting the general solution period when solving trig equations.",
            isiTip = "Use 1 - cos(2θ) = 2sin²θ and 1 + cos(2θ) = 2cos²θ constantly—they are the workhorses of ISI calculus and trig proofs.",
            curatedQuestions = listOf(
                PracticeQuestion("c20_1", 20, "Maximum value of 5 sin x - 12 cos x is:", listOf("12", "13", "17", "7"), 1, "√(5² + (-12)²) = √169 = 13."),
                PracticeQuestion("c20_2", 20, "Evaluate 2 sin(15°) cos(15°):", listOf("1/2", "√3/2", "1/4", "√2/2"), 0, "2 sin(15°) cos(15°) = sin(30°) = 1/2."),
                PracticeQuestion("c20_3", 20, "Fundamental period of f(x) = sin(3x) is:", listOf("2π", "2π/3", "π/3", "6π"), 1, "Period of sin(kx) is 2π/|k| = 2π/3.")
            )
        ),

        // BOOK 6: MENSURATION
        MathChapter(
            id = 21, bookId = 6,
            title = "2D Perimeter, Area & Unit Conversion",
            prerequisites = "Ch. 3, 13-15",
            higherMathRole = "Definite integrals, optimization",
            priority = PriorityTag.IMPORTANT, hours = 6,
            conceptSummary = "2D mensuration measures boundary (perimeter) and enclosed region (area). Heron's formula finds triangle area directly from three sides. When converting units, linear scales by k, area scales by k² (1 m² = 10,000 cm²).",
            keyFormulas = listOf(
                "Heron's Formula: A = √[s(s-a)(s-b)(s-c)],  s = (a+b+c)/2",
                "Equilateral Triangle Area = (√3 / 4) a²",
                "Trapezium Area = ½ (a + b) h",
                "Circle: C = 2πr,   Area = πr²"
            ),
            workedExample = "Find area of triangle with sides 13, 14, 15.\ns = (13+14+15)/2 = 21.\nA = √(21 × 8 × 7 × 6) = √(7056) = 84 sq units.",
            commonMistake = "Converting 1 m² to 100 cm² instead of 100² = 10,000 cm².",
            isiTip = "Among all shapes with the same perimeter, the circle encloses the MAXIMUM area (Isoperimetric Principle).",
            curatedQuestions = listOf(
                PracticeQuestion("c21_1", 21, "Area of an equilateral triangle with side 8 cm:", listOf("16√3", "32√3", "8√3", "64√3"), 0, "(√3/4) × 8² = 16√3 cm²."),
                PracticeQuestion("c21_2", 21, "If a circle's radius increases by 10%, its area increases by:", listOf("10%", "20%", "21%", "11%"), 2, "(1.1)² = 1.21 => 21% increase."),
                PracticeQuestion("c21_3", 21, "Area of triangle with sides 5, 12, 13:", listOf("30", "60", "32.5", "25"), 0, "5²+12²=13² right triangle => ½ × 5 × 12 = 30.")
            )
        ),
        MathChapter(
            id = 22, bookId = 6,
            title = "3D Surface Area, Volume & Frustum",
            prerequisites = "Ch. 4, 21",
            higherMathRole = "Calculus optimization, 3D geometry",
            priority = PriorityTag.SUPPLEMENTARY, hours = 6,
            conceptSummary = "3D solids combine curved surface area (CSA), total surface area (TSA), and Volume. Scaling all linear dimensions by k scales surface area by k² and volume by k³. When a solid melts and recasts into another shape, TOTAL VOLUME is conserved.",
            keyFormulas = listOf(
                "Cylinder: V = πr²h,  CSA = 2πrh;   Cone: V = ⅓πr²h,  CSA = πrl",
                "Sphere: V = (4/3)πr³,  SA = 4πr²;   Hemisphere TSA = 3πr²",
                "Frustum Volume: V = (1/3)πh(R² + r² + Rr)",
                "Cube diagonal = a√3;   Cuboid diagonal = √(l² + b² + h²)"
            ),
            workedExample = "A sphere of radius 3 cm is melted into small spheres of radius 1 cm. How many?\nN = R³/r³ = 3³/1³ = 27 small spheres.",
            commonMistake = "Using 2πr² as the TOTAL surface area of a solid hemisphere—don't forget the flat circular base (+πr² => 3πr²).",
            isiTip = "A cone and cylinder with the same base and height always have volume ratio 1:3; a hemisphere of radius r has volume 2/3 of the circumscribing cylinder.",
            curatedQuestions = listOf(
                PracticeQuestion("c22_1", 22, "If a cube's side doubles, its volume becomes how many times larger?", listOf("2×", "4×", "6×", "8×"), 3, "Volume scales as k³ = 2³ = 8 times."),
                PracticeQuestion("c22_2", 22, "Total surface area of a solid hemisphere of radius r:", listOf("2πr²", "3πr²", "4πr²", "πr²"), 1, "Curved (2πr²) + flat circular base (πr²) = 3πr²."),
                PracticeQuestion("c22_3", 22, "Slant height l of a cone with radius 6 and height 8:", listOf("10", "12", "14", "√48"), 0, "l = √(r² + h²) = √(36 + 64) = 10.")
            )
        ),

        // BOOK 7: STATISTICS & PROBABILITY
        MathChapter(
            id = 23, bookId = 7,
            title = "Data, Graphs, Averages & Dispersion",
            prerequisites = "Ch. 3, 4",
            higherMathRole = "ISI B.Stat core statistical intuition",
            priority = PriorityTag.IMPORTANT, hours = 8,
            conceptSummary = "Measures of central tendency (Mean, Median, Mode) locate the center, while measures of dispersion (Range, Variance σ², Standard Deviation σ) measure spread. Shifting every data point by +c shifts the mean by +c but leaves variance UNCHANGED; scaling by k scales variance by k².",
            keyFormulas = listOf(
                "Variance: σ² = (1/n)Σxᵢ² - x̄²",
                "Linear Transform y = ax + b:  ȳ = a·x̄ + b,   Var(y) = a²·Var(x)",
                "Variance of first n natural numbers {1..n}: (n² - 1) / 12",
                "Empirical Relation: Mode ≈ 3·Median - 2·Mean"
            ),
            workedExample = "If Variance of {x₁, ..., xₙ} is 9, find Variance of {2x₁ + 5, ..., 2xₙ + 5}.\nAdding 5 changes nothing; multiplying by 2 scales variance by 2² = 4 => 4 × 9 = 36.",
            commonMistake = "Multiplying variance by k instead of k² when data is scaled by k (SD scales by |k|, Variance scales by k²!).",
            isiTip = "The shortcut Var(1, 2, ..., n) = (n² - 1)/12 saves minutes on ISI B.Stat objective questions.",
            curatedQuestions = listOf(
                PracticeQuestion("c23_1", 23, "Variance of the first 5 natural numbers {1, 2, 3, 4, 5}:", listOf("2", "2.5", "3", "4"), 0, "Var(1..n) = (n² - 1)/12 = (25 - 1)/12 = 2."),
                PracticeQuestion("c23_2", 23, "If SD of data X is 4, what is the Variance of 3X - 7?", listOf("12", "36", "144", "137"), 2, "Var(X) = 16; Var(3X - 7) = 3² × 16 = 144."),
                PracticeQuestion("c23_3", 23, "Median of {12, 5, 8, 19, 10, 14}:", listOf("10", "11", "12", "11.5"), 1, "Sorted: {5, 8, 10, 12, 14, 19}. Average of middle two: (10+12)/2 = 11.")
            )
        ),
        MathChapter(
            id = 24, bookId = 7,
            title = "Counting Principles, Permutations & Comb.",
            prerequisites = "Ch. 1-2, 11",
            higherMathRole = "ISI Combinatorics (very high weight)",
            priority = PriorityTag.ESSENTIAL, hours = 10,
            conceptSummary = "Combinatorics is the heart of ISI B.Stat/B.Math. Addition Principle applies to mutually exclusive choices; Multiplication Principle to sequential stages. Permutations P(n, r) count ORDERED arrangements; Combinations C(n, r) count UNORDERED selections. Stars-and-Bars counts integer solutions to x₁ + ... + xₖ = n.",
            keyFormulas = listOf(
                "P(n, r) = n! / (n - r)!,   C(n, r) = n! / [r!(n - r)!]",
                "Circular Permutations of n distinct items = (n - 1)!",
                "Non-negative solutions to x₁+...+xₖ = n: C(n + k - 1, k - 1)",
                "Pascal's Identity: C(n, r) + C(n, r-1) = C(n+1, r);  ΣC(n,r) = 2ⁿ"
            ),
            workedExample = "How many non-negative integer solutions does x + y + z = 7 have?\nStars-and-Bars: C(7 + 3 - 1, 3 - 1) = C(9, 2) = 36.",
            commonMistake = "Overcounting when dividing into identical groups or forgetting to divide by k! for repeated letters (e.g., MISSISSIPPI).",
            isiTip = "When 'at least one' appears, almost always use Complementary Counting: Total - (None).",
            curatedQuestions = listOf(
                PracticeQuestion("c24_1", 24, "How many ways can 5 people sit around a circular table?", listOf("120", "24", "60", "12"), 1, "Circular permutations = (n - 1)! = 4! = 24."),
                PracticeQuestion("c24_2", 24, "Number of non-negative integer solutions to a + b + c = 5:", listOf("15", "21", "10", "28"), 1, "C(5 + 3 - 1, 3 - 1) = C(7, 2) = 21."),
                PracticeQuestion("c24_3", 24, "Evaluate C(8, 3):", listOf("56", "336", "28", "64"), 0, "(8 × 7 × 6) / (3 × 2 × 1) = 56.")
            )
        ),
        MathChapter(
            id = 25, bookId = 7,
            title = "Foundations of Probability",
            prerequisites = "Ch. 3, 23-24",
            higherMathRole = "ISI Probability & B.Stat core",
            priority = PriorityTag.ESSENTIAL, hours = 10,
            conceptSummary = "Probability assigns a measure P(A) ∈ [0, 1] to events in sample space S. Master Complement Rule, Inclusion-Exclusion, Conditional Probability P(A|B), Independence P(A∩B) = P(A)P(B), and Bayes' Theorem.",
            keyFormulas = listOf(
                "Complement: P(A') = 1 - P(A)",
                "Addition Rule: P(A ∪ B) = P(A) + P(B) - P(A ∩ B)",
                "Conditional: P(A | B) = P(A ∩ B) / P(B)",
                "Bayes' Theorem: P(A | B) = P(B | A)P(A) / P(B)"
            ),
            workedExample = "Two fair dice are rolled. Find P(sum = 7).\nTotal outcomes = 36. Favorable: (1,6),(2,5),(3,4),(4,3),(5,2),(6,1) -> 6.\nP = 6/36 = 1/6.",
            commonMistake = "Confusing 'Mutually Exclusive' (A∩B = ∅) with 'Independent' (P(A∩B) = P(A)P(B)). Non-empty mutually exclusive events are NEVER independent!",
            isiTip = "For 'at least one success' in n independent trials, compute 1 - P(all fail) immediately.",
            curatedQuestions = listOf(
                PracticeQuestion("c25_1", 25, "Two fair dice are tossed. Probability that the sum is 9:", listOf("1/9", "1/12", "1/6", "5/36"), 0, "Favorable: (3,6),(4,5),(5,4),(6,3) = 4 out of 36 => 1/9."),
                PracticeQuestion("c25_2", 25, "If P(A)=0.5, P(B)=0.4 and A, B are independent, find P(A ∪ B):", listOf("0.9", "0.7", "0.2", "0.8"), 1, "P(A∩B) = 0.5×0.4 = 0.2 => P(A∪B) = 0.5 + 0.4 - 0.2 = 0.7."),
                PracticeQuestion("c25_3", 25, "A fair coin is flipped 3 times. Probability of AT LEAST ONE head:", listOf("3/8", "7/8", "1/2", "5/8"), 1, "1 - P(TTT) = 1 - 1/8 = 7/8.")
            )
        )
    )

    val books: List<MathBook> = basicBooks + IsiCurriculumData.books
    val chapters: List<MathChapter> = basicChapters + IsiCurriculumData.chapters

    fun booksForTrack(track: MathTrack): List<MathBook> = books.filter { it.track == track }
    fun chaptersForTrack(track: MathTrack): List<MathChapter> = chapters.filter { it.track == track }
    fun getBook(bookId: Int): MathBook = books.first { it.id == bookId }
    fun getChaptersForBook(bookId: Int): List<MathChapter> = chapters.filter { it.bookId == bookId }
    fun getChapter(chapterId: Int): MathChapter = chapters.first { it.id == chapterId }
    fun totalStudyHours(): Int = chapters.sumOf { it.hours }
    fun totalStudyHours(track: MathTrack): Int = chaptersForTrack(track).sumOf { it.hours }
}
