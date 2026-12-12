package com.isimathforge.app.data

import com.isimathforge.app.model.MathBook
import com.isimathforge.app.model.MathChapter
import com.isimathforge.app.model.MathTrack
import com.isimathforge.app.model.PracticeQuestion
import com.isimathforge.app.model.PriorityTag

object IsiCurriculumData {

    val books: List<MathBook> = listOf(
        MathBook(101, "Phase 1: Logical Foundation & Proof Tools", "Phase 1 • Logic", "Ch. 01–05 • Sets, Real Numbers, Induction, Functions & Logs (~12%)", 0xFF6366F1, (101..105).toList(), MathTrack.ISI),
        MathBook(102, "Phase 2: Core Algebra & Counting", "Phase 2 • Algebra", "Ch. 06–13 • Quadratics, Inequalities, Binomial, P&C & Prob (~28%)", 0xFF8B5CF6, (106..113).toList(), MathTrack.ISI),
        MathBook(103, "Phase 3: Number Theory", "Phase 3 • NumTheory", "Ch. 14 • Divisibility, Bézout, Modular Arithmetic, FLT & CRT (~12%)", 0xFF0EA5E9, listOf(114), MathTrack.ISI),
        MathBook(104, "Phase 4: Trigonometry & Complex Numbers", "Phase 4 • Trig/Complex", "Ch. 15–19 • Identities, Equations, Inverse Trig & Argand Plane (~12%)", 0xFFF59E0B, (115..119).toList(), MathTrack.ISI),
        MathBook(105, "Phase 5: Geometry & Matrices", "Phase 5 • Geo/Matrices", "Ch. 20–29 • Plane Geo, Conics, Determinants & Matrices (~16%)", 0xFF10B981, (120..129).toList(), MathTrack.ISI),
        MathBook(106, "Phase 6: Complete Calculus", "Phase 6 • Calculus", "Ch. 30–37 • Sequences, Limits, MVT, Integration & ODEs (~20%)", 0xFFEC4899, (130..137).toList(), MathTrack.ISI)
    )

    private fun isiChapter(
        num: Int,
        phaseId: Int,
        title: String,
        prereq: String,
        role: String,
        priority: PriorityTag,
        hours: Int,
        summary: String,
        formulas: List<String>,
        example: String,
        mistake: String,
        tip: String,
        questions: List<PracticeQuestion>
    ): MathChapter = MathChapter(
        id = 100 + num,
        bookId = phaseId,
        title = title,
        prerequisites = prereq,
        higherMathRole = role,
        priority = priority,
        hours = hours,
        conceptSummary = summary,
        keyFormulas = formulas,
        workedExample = example,
        commonMistake = mistake,
        isiTip = tip,
        curatedQuestions = questions,
        track = MathTrack.ISI,
        displayNumber = num
    )

    val chapters: List<MathChapter> = listOf(
        // ==================== PHASE 1 ====================
        isiChapter(
            1, 101, "Sets & Set Operations",
            "Basic arithmetic & algebra", "PIE counting, double-inclusion proofs & relations",
            PriorityTag.ESSENTIAL, 10,
            "Sets form the axiomatic language of ISI math. Master power sets |P(A)| = 2^n, subset-pair encoding (3^n / 4^n), De Morgan's Laws, Principle of Inclusion-Exclusion (PIE), symmetric difference A Δ B, and equivalence relations.",
            listOf("|P(A)| = 2^n", "|A ∪ B| = |A| + |B| - |A ∩ B|", "De Morgan: (A ∪ B)' = A' ∩ B'", "Pairs (A, B) with A ⊆ B ⊆ S: 3^|S|"),
            "How many ordered pairs (A, B) of subsets of {1,2,3,4} satisfy A ⊆ B?\nEach element has 3 choices: in A&B, only in B, or in neither. Total = 3^4 = 81.",
            "Submitting a Venn diagram as a formal UGB proof — always prove A = B by element-chasing A ⊆ B and B ⊆ A.",
            "On UGA, encode subset conditions element-by-element to count in 5 seconds.",
            listOf(
                PracticeQuestion("i1_1", 101, "Number of ordered pairs (A, B) of subsets of a 4-element set with A ∩ B = ∅ is:", listOf("64", "81", "256", "16"), 1, "Each element has 3 choices: in A only, B only, or neither => 3^4 = 81."),
                PracticeQuestion("i1_2", 101, "If |A| = 5, how many proper non-empty subsets does A have?", listOf("32", "31", "30", "25"), 2, "2^5 - 2 = 30 (excluding ∅ and A)."),
                PracticeQuestion("i1_3", 101, "Number of reflexive relations on a set of 3 elements is:", listOf("64", "512", "8", "128"), 0, "3 diagonal pairs are forced; remaining 9-3=6 pairs have 2 choices => 2^6 = 64.")
            )
        ),
        isiChapter(
            2, 101, "Real Number System",
            "Ch. 01 Sets", "Completeness, supremum/infimum, floor/ceiling & absolute value",
            PriorityTag.ESSENTIAL, 9,
            "Real numbers R are an ordered complete field. Key ISI weapons: Triangle Inequality |x+y| ≤ |x|+|y|, Archimedean Property, density of Q and R\\Q in R, floor ⌊x⌋ & fractional part {x} = x - ⌊x⌋, and Hermite's identity.",
            listOf("|x + y| ≤ |x| + |y|,  ||x| - |y|| ≤ |x - y|", "x = ⌊x⌋ + {x},  0 ≤ {x} < 1", "⌊x⌋ + ⌊-x⌋ = 0 if x ∈ Z else -1", "Hermite: ⌊x⌋ + ⌊x + 1/2⌋ = ⌊2x⌋"),
            "Solve |x - 2| + |x - 5| = 3.\nSince |(x-2) - (x-5)| = 3, equality holds for every x ∈ [2, 5].",
            "Assuming sup(S) must belong to S. For S = (0, 1), sup(S) = 1 ∉ S.",
            "For |x - a| + |x - b| expressions, interpret geometrically as sum of distances on the number line.",
            listOf(
                PracticeQuestion("i2_1", 102, "Minimum value of |x - 1| + |x - 4| + |x - 9| for real x is:", listOf("7", "8", "9", "10"), 1, "Minimum occurs at the median x = 4: |4-1| + 0 + |4-9| = 3 + 5 = 8."),
                PracticeQuestion("i2_2", 102, "Value of ⌊-2.3⌋ + {-2.3} is:", listOf("-2.3", "-3.7", "-1.7", "-2"), 0, "By definition x = ⌊x⌋ + {x} always equals x = -2.3 (here -3 + 0.7)."),
                PracticeQuestion("i2_3", 102, "For x = 3.6, what is ⌊x⌋ + ⌊x + 1/2⌋?", listOf("6", "7", "8", "9"), 1, "By Hermite's identity, ⌊2×3.6⌋ = ⌊7.2⌋ = 7 (or 3 + 4 = 7).")
            )
        ),
        isiChapter(
            3, 101, "Mathematical Induction",
            "Ch. 01–02", "Weak, Strong & Reverse Induction for UGB proofs",
            PriorityTag.ESSENTIAL, 8,
            "Mathematical Induction proves statements P(n) for all n ≥ n0. Strong Induction assumes P(k) holds for all n0 ≤ k ≤ m. Crucial for divisibility, inequalities, recurrences, and tiling proofs in ISI UGB.",
            listOf("Weak Induction: P(n0) ∧ [P(k) ⇒ P(k+1)]", "Strong Induction: P(n0) ∧ [(∀j ≤ k, P(j)) ⇒ P(k+1)]", "Σk = n(n+1)/2,  Σk² = n(n+1)(2n+1)/6", "Σk³ = [n(n+1)/2]²"),
            "Prove 3^(2n) - 1 is divisible by 8 for n ≥ 1.\nBase n=1: 8|8. Step: 3^(2k+2) - 1 = 9(3^(2k)-1) + 8, both terms divisible by 8.",
            "Forgetting to check enough base cases in Strong Induction (e.g., Fibonacci needs BOTH n=1 and n=2).",
            "When an inequality won't induct directly, strengthen the inductive hypothesis!",
            listOf(
                PracticeQuestion("i3_1", 103, "For all integers n ≥ 1, 7^n - 2^n is always divisible by:", listOf("3", "5", "7", "9"), 1, "a^n - b^n is divisible by a - b = 7 - 2 = 5."),
                PracticeQuestion("i3_2", 103, "The sum 1³ + 2³ + 3³ + 4³ + 5³ equals:", listOf("125", "225", "150", "256"), 1, "[5×6/2]² = 15² = 225."),
                PracticeQuestion("i3_3", 103, "Smallest integer n ≥ 1 such that 2^n > n² holds for all integers ≥ n is:", listOf("3", "4", "5", "6"), 2, "At n=4: 16 = 16 (fails strict >); at n=5: 32 > 25 and holds for all n ≥ 5.")
            )
        ),
        isiChapter(
            4, 101, "Functions",
            "Ch. 01–03", "Injective/Surjective/Bijective, functional equations & counting maps",
            PriorityTag.ESSENTIAL, 10,
            "Functions map each domain element to a unique codomain element. Master domain/range, parity (even/odd), periodicity, composition, inverses, counting onto functions via PIE, and Cauchy-style functional equations.",
            listOf("Total maps A→B: |B|^|A|", "Injections (|A|=m ≤ n=|B|): nPm", "Surjections (m→n): Σ (-1)^k C(n,k)(n-k)^m", "Every f(x) = [f(x)+f(-x)]/2 + [f(x)-f(-x)]/2"),
            "If f(x) + 2f(1-x) = x² for all x, find f(x).\nReplace x by 1-x: f(1-x) + 2f(x) = (1-x)². Eliminate f(1-x) => 3f(x) = 2(1-x)² - x².",
            "Writing f⁻¹(x) without checking that f is bijective on the given domain and codomain.",
            "For functional equations like f(x) + af(1/x) = g(x), substitute x → 1/x to form a 2×2 linear system.",
            listOf(
                PracticeQuestion("i4_1", 104, "Number of onto (surjective) functions from a 4-element set to a 2-element set is:", listOf("16", "14", "12", "8"), 1, "2^4 - 2(1^4) = 16 - 2 = 14."),
                PracticeQuestion("i4_2", 104, "If f(x) = (x+1)/(x-1) for x ≠ 1, then f(f(x)) equals:", listOf("1/x", "x", "-x", "x+1"), 1, "f is an involution: ((x+1)/(x-1)+1)/((x+1)/(x-1)-1) = 2x/2 = x."),
                PracticeQuestion("i4_3", 104, "Number of bijections from {1,2,3,4,5} to itself is:", listOf("25", "60", "120", "3125"), 2, "5! = 120.")
            )
        ),
        isiChapter(
            5, 101, "Logarithms",
            "Ch. 02, 04", "Log equations, inequalities, change of base & digit counting",
            PriorityTag.ESSENTIAL, 8,
            "log_a(x) = y ⇔ a^y = x (a > 0, a ≠ 1, x > 0). Crucial in ISI: base-change telescoping, log inequalities flipping when 0 < base < 1, and finding number of digits via ⌊log10(N)⌋ + 1.",
            listOf("log_a(xy) = log_a x + log_a y", "log_a(b) = log_c(b) / log_c(a) = 1 / log_b(a)", "a^(log_b c) = c^(log_b a)", "0 < a < 1 ⇒ log_a(x) > log_a(y) ⇔ 0 < x < y"),
            "Evaluate log_2(3) · log_3(4) · ... · log_31(32).\nBy base change it telescopes to log_2(32) = 5.",
            "Dropping domain constraints (argument > 0, base > 0, base ≠ 1) when squaring or exponentiating.",
            "Always write domain conditions FIRST before solving any log inequality.",
            listOf(
                PracticeQuestion("i5_1", 105, "Value of log_2(3) · log_3(5) · log_5(8) is:", listOf("2", "3", "4", "8"), 1, "Telescopes to log_2(8) = 3."),
                PracticeQuestion("i5_2", 105, "If log_(1/2)(x - 3) > -2, then x lies in:", listOf("(3, 7)", "(7, ∞)", "(-∞, 7)", "(3, 5)"), 0, "Base 1/2 < 1 flips sign: 0 < x - 3 < (1/2)^(-2) = 4 => x ∈ (3, 7)."),
                PracticeQuestion("i5_3", 105, "Value of 2^(log_3 5) - 5^(log_3 2) is:", listOf("1", "0", "3", "-1"), 1, "By identity a^(log_b c) = c^(log_b a), both terms are equal => difference = 0.")
            )
        ),

        // ==================== PHASE 2 ====================
        isiChapter(
            6, 102, "Quadratic Equations & Expressions",
            "Phase 1", "Location of roots, common roots, range of rationals & Vieta",
            PriorityTag.ESSENTIAL, 10,
            "Beyond the quadratic formula, ISI tests Location of Roots (using D ≥ 0, vertex -b/2a, and sign of a·f(k)), Common Roots, and finding the range of (ax²+bx+c)/(px²+qx+r) via discriminant D ≥ 0.",
            listOf("α + β = -b/a,  αβ = c/a", "ax²+bx+c > 0 ∀x∈R ⇔ a > 0 and D < 0", "Both roots > k ⇔ D ≥ 0, -b/(2a) > k, a·f(k) > 0", "One root between k1, k2 ⇔ f(k1)·f(k2) < 0"),
            "Find max/min of y = (x²+x+1)/(x²-x+1).\nRearrange: (y-1)x² - (y+1)x + (y-1) = 0. Real x ⇒ D ≥ 0 ⇒ (y+1)² - 4(y-1)² ≥ 0 ⇒ y ∈ [1/3, 3].",
            "Checking only f(k) > 0 for 'both roots > k' without checking D ≥ 0 and vertex > k.",
            "Remember: if f(k1)·f(k2) < 0, a root strictly between k1 and k2 is guaranteed automatically!",
            listOf(
                PracticeQuestion("i6_1", 106, "If x² - 2kx + k² - 1 = 0 has both roots in (-2, 4), then k lies in:", listOf("(-1, 3)", "(-2, 4)", "(0, 3)", "(-1, 4)"), 0, "Roots are k-1 and k+1. Need k-1 > -2 (k > -1) and k+1 < 4 (k < 3) => (-1, 3)."),
                PracticeQuestion("i6_2", 106, "Maximum value of (x² + 1) / (x² + x + 1) for real x is:", listOf("1", "2", "3/2", "4/3"), 1, "Set y = (x²+1)/(x²+x+1) => (y-1)x² + yx + (y-1) = 0. D = y² - 4(y-1)² ≥ 0 => y ∈ [2/3, 2]."),
                PracticeQuestion("i6_3", 106, "If a, b, c ∈ R and ax² + bx + c = 0 has no real roots, then c(a + b + c) is:", listOf("< 0", "= 0", "> 0", "≥ 0"), 2, "f(x) never changes sign, so f(0)=c and f(1)=a+b+c have the SAME sign => product > 0.")
            )
        ),
        isiChapter(
            7, 102, "Polynomials",
            "Ch. 06", "Vieta's formulas, Rational Root Theorem, Newton's Sums & irreducibility",
            PriorityTag.ESSENTIAL, 10,
            "ISI loves degree-n polynomials: Factor/Remainder Theorems, Vieta's symmetric sums, Newton's Power Sums, Rational Root Theorem, Descartes' Rule of Signs, and integer-valued polynomials (P(a)-P(b) divisible by a-b).",
            listOf("a - b | P(a) - P(b) for all P ∈ Z[x]", "Vieta: Σr_i = -a_{n-1}/a_n,  Πr_i = (-1)^n a_0/a_n", "Root transformations: y = 1/x reverses coefficients", "P(x) = Q(x)(x-r) + P(r)"),
            "If P ∈ Z[x] has P(1) = 2 and P(3) = 5, can such P exist?\nNo! 3 - 1 = 2 must divide P(3) - P(1) = 3, impossible.",
            "Assuming non-real roots of ANY polynomial come in conjugate pairs — that requires REAL coefficients!",
            "Use P(a) - P(b) ≡ 0 (mod a - b) as your #1 tool for integer polynomial UGB proofs.",
            listOf(
                PracticeQuestion("i7_1", 107, "If r, s, t are roots of x³ - 6x² + 11x - 6 = 0, then r² + s² + t² equals:", listOf("14", "36", "22", "18"), 0, "(r+s+t)² - 2(rs+st+tr) = 36 - 2(11) = 14."),
                PracticeQuestion("i7_2", 107, "Remainder when x^100 - 2x^51 + 1 is divided by x² - 1 is:", listOf("2 - 2x", "2x - 2", "0", "2"), 0, "Put x=1: R(1)=0. Put x=-1: R(-1)=1+2+1=4. Linear ax+b => a+b=0, -a+b=4 => b=2, a=-2 => 2-2x."),
                PracticeQuestion("i7_3", 107, "For any integer-coefficient polynomial P(x), P(10) - P(3) is always divisible by:", listOf("5", "7", "10", "13"), 1, "a - b = 10 - 3 = 7 always divides P(10) - P(3).")
            )
        ),
        isiChapter(
            8, 102, "Arithmetic & Geometric Progressions",
            "Ch. 03, 06", "AP, GP, HP, AGP, method of differences & telescoping sums",
            PriorityTag.ESSENTIAL, 8,
            "Master AP, GP, HP, Arithmetico-Geometric Progressions (AGP), telescoping sums (1/(k(k+1))), and V_n method for higher-order series.",
            listOf("S_n(AP) = n/2 [2a + (n-1)d]", "S_∞(GP) = a / (1 - r)  for |r| < 1", "AGP: S - rS telescopes to GP", "Σ_{k=1}^n 1/(k(k+1)) = n/(n+1)"),
            "Find Σ_{k=1}^∞ k / 2^k.\nS = 1/2 + 2/4 + 3/8 + ...; S/2 = 1/4 + 2/8 + ...; Subtract: S/2 = 1/2 + 1/4 + ... = 1 => S = 2.",
            "Applying S_∞ = a/(1-r) when |r| ≥ 1.",
            "Spot telescoping denominators k(k+1) or √(k+1) - √k immediately in ISI UGA.",
            listOf(
                PracticeQuestion("i8_1", 108, "Sum of the infinite series 1 + 2/3 + 3/9 + 4/27 + ... is:", listOf("9/4", "3/2", "3", "4/3"), 0, "AGP with a=1, d=1, r=1/3: S = 1/(1-r) + r/(1-r)² = 3/2 + 3/4 = 9/4."),
                PracticeQuestion("i8_2", 108, "Value of Σ_{k=1}^{99} 1 / (√(k+1) + √k) is:", listOf("9", "10", "99", "√99"), 0, "Rationalize to √(k+1) - √k; telescopes to √100 - √1 = 10 - 1 = 9."),
                PracticeQuestion("i8_3", 108, "If a, b, c are in GP with a,b,c > 0, then log a, log b, log c are in:", listOf("GP", "AP", "HP", "AGP"), 1, "b² = ac => 2 log b = log a + log c => AP.")
            )
        ),
        isiChapter(
            9, 102, "Inequalities — AM–GM–HM & Cauchy–Schwarz",
            "Ch. 02, 06", "Optimization without calculus & UGB proof powerhouse",
            PriorityTag.ESSENTIAL, 11,
            "Inequalities are the soul of ISI UGB! Master QM ≥ AM ≥ GM ≥ HM, Weighted AM-GM, Cauchy-Schwarz (and Titu's Lemma / Engel Form), Rearrangement Inequality, and Jensen's Inequality.",
            listOf("AM ≥ GM ≥ HM: (Σa_i)/n ≥ (Πa_i)^(1/n) ≥ n / Σ(1/a_i)", "Cauchy-Schwarz: (Σa_i²)(Σb_i²) ≥ (Σa_i b_i)²", "Titu's Lemma: Σ (x_i² / y_i) ≥ (Σx_i)² / (Σy_i)", "Equality holds iff all variables (or ratios) are equal"),
            "Minimize x² + 16/x for x > 0.\nSplit 16/x = 8/x + 8/x. By AM-GM on (x², 8/x, 8/x): sum ≥ 3(64)^(1/3) = 12 (at x=2).",
            "Applying AM-GM when variables can be negative, or forgetting to verify that the equality condition is actually achievable!",
            "Always check if splitting terms makes the product constant in AM-GM.",
            listOf(
                PracticeQuestion("i9_1", 109, "Minimum value of (x + y + z)(1/x + 1/y + 1/z) for x, y, z > 0 is:", listOf("3", "6", "9", "27"), 2, "By AM ≥ HM (or Cauchy-Schwarz), product ≥ 3² = 9."),
                PracticeQuestion("i9_2", 109, "Minimum value of x² + 16/x for x > 0 is:", listOf("8", "12", "16", "6"), 1, "Split 16/x = 8/x + 8/x. By AM-GM on (x², 8/x, 8/x): sum ≥ 3(64)^(1/3) = 12 (equality at x = 2)."),
                PracticeQuestion("i9_3", 109, "If a² + b² + c² = 12, maximum value of a + b + c is:", listOf("6", "12", "4√3", "3√2"), 0, "By Cauchy-Schwarz: (a+b+c)² ≤ 3(a²+b²+c²) = 36 => max = 6.")
            )
        ),
        isiChapter(
            10, 102, "Binomial Theorem",
            "Ch. 03, 08", "Binomial identities, Vandermonde, multinomial & roots of unity filter",
            PriorityTag.ESSENTIAL, 10,
            "Master (a+b)^n, middle/greatest terms, differentiation/integration of (1+x)^n, Vandermonde's Identity, Hockey-Stick Identity, Multinomial Theorem, and Multisection using cube/nth roots of unity.",
            listOf("Σ C(n,k) = 2^n,  Σ (-1)^k C(n,k) = 0", "Σ k·C(n,k) = n·2^(n-1)", "Vandermonde: Σ C(m,k)C(n,r-k) = C(m+n,r)", "Σ C(n,k)² = C(2n,n)"),
            "Evaluate Σ_{k=0}^n C(n,k)².\nCoefficient of x^n in (1+x)^n (x+1)^n = (1+x)^(2n) is C(2n, n).",
            "Forgetting the binomial coefficient sign (-1)^k in alternating sums.",
            "Whenever you see a sum of products of two binomial coefficients, think Vandermonde or comparing coefficients!",
            listOf(
                PracticeQuestion("i10_1", 110, "Value of C(n,0)² + C(n,1)² + ... + C(n,n)² for n = 4 is:", listOf("70", "56", "256", "35"), 0, "C(2n, n) = C(8, 4) = 70."),
                PracticeQuestion("i10_2", 110, "Sum Σ_{k=0}^{6} k · C(6, k) equals:", listOf("64", "192", "384", "96"), 1, "n·2^(n-1) = 6 × 2^5 = 6 × 32 = 192."),
                PracticeQuestion("i10_3", 110, "Number of distinct terms in the expansion of (x + y + z)^10 is:", listOf("55", "66", "121", "100"), 1, "C(10 + 3 - 1, 3 - 1) = C(12, 2) = 66.")
            )
        ),
        isiChapter(
            11, 102, "Permutations & Combinations",
            "Ch. 01, 10", "Stars & Bars, Derangements, Pigeonhole Principle & Bijections",
            PriorityTag.ESSENTIAL, 12,
            "Combinatorics is ISI's signature weapon. Master Addition/Multiplication rules, circular permutations, Stars & Bars, Derangements D_n, Pigeonhole Principle (PHP), and Double Counting.",
            listOf("Non-negative solutions x1+...+xk = n: C(n+k-1, k-1)", "Derangements: D_n = n! Σ_{j=0}^n (-1)^j / j!", "Circular permutations of n distinct items: (n-1)!", "PHP: kn+1 pigeons in n holes ⇒ one hole has ≥ k+1"),
            "Number of derangements of 4 letters D_4 = 4!(1 - 1 + 1/2 - 1/6 + 1/24) = 12 - 4 + 1 = 9.",
            "Overcounting when distributing identical objects vs distinct objects — always identify whether boxes & balls are distinguishable.",
            "Remember D_1=0, D_2=1, D_3=2, D_4=9, D_5=44 by heart for UGA speed!",
            listOf(
                PracticeQuestion("i11_1", 111, "Number of derangements of 5 distinct objects (D_5) is:", listOf("44", "45", "40", "120"), 0, "D_5 = 5!(1/2 - 1/6 + 1/24 - 1/120) = 60 - 20 + 5 - 1 = 44."),
                PracticeQuestion("i11_2", 111, "Number of positive integer solutions to x + y + z = 10 is:", listOf("36", "45", "66", "55"), 0, "C(10-1, 3-1) = C(9, 2) = 36."),
                PracticeQuestion("i11_3", 111, "Minimum people needed to guarantee 3 share the same birth month:", listOf("24", "25", "36", "13"), 1, "By PHP: 2×12 + 1 = 25.")
            )
        ),
        isiChapter(
            12, 102, "Recurrence Relations",
            "Ch. 03, 08, 11", "Characteristic equations, combinatorial recurrences & Catalan numbers",
            PriorityTag.ESSENTIAL, 9,
            "Model counting problems recursively (staircase climbing, non-consecutive 1s, derangements D_n = (n-1)(D_{n-1}+D_{n-2})) and solve linear recurrences via characteristic polynomials.",
            listOf("a_n = c1 a_{n-1} + c2 a_{n-2} ⇒ r² - c1 r - c2 = 0", "Repeated root r: a_n = (A + Bn) r^n", "Catalan: C_n = C(2n,n) / (n+1)", "Binary strings of length n with no '11': F_{n+2}"),
            "How many binary strings of length 5 have no two consecutive 1s?\na_1=2, a_2=3, a_n=a_{n-1}+a_{n-2} => a_3=5, a_4=8, a_5=13.",
            "Forgetting the repeated-root factor n when the characteristic polynomial has a double root.",
            "In UGA, computing the first 5 terms directly from the recurrence is often faster than solving the closed form!",
            listOf(
                PracticeQuestion("i12_1", 112, "Number of 5-bit binary strings with no two adjacent 1s is:", listOf("8", "13", "21", "16"), 1, "a_1=2, a_2=3, a_3=5, a_4=8, a_5=13."),
                PracticeQuestion("i12_2", 112, "The 4th Catalan number C_4 = C(8,4)/5 equals:", listOf("5", "14", "42", "10"), 1, "C(8,4)/5 = 70/5 = 14."),
                PracticeQuestion("i12_3", 112, "If a_n = 2a_{n-1} + 1 with a_0 = 0, then a_5 equals:", listOf("15", "31", "32", "63"), 1, "a_n = 2^n - 1 => a_5 = 31.")
            )
        ),
        isiChapter(
            13, 102, "Basic Probability",
            "Ch. 01, 11", "Conditional probability, Bayes' Theorem, symmetry & expectation",
            PriorityTag.ESSENTIAL, 11,
            "Probability is the crown jewel of ISI B.Stat. Master conditional probability, Law of Total Probability, Bayes' Theorem, pairwise vs mutual independence, Geometric Probability, and Linearity of Expectation E[X+Y] = E[X]+E[Y].",
            listOf("P(A|B) = P(A∩B) / P(B)", "Bayes: P(A_i|B) = P(B|A_i)P(A_i) / Σ P(B|A_j)P(A_j)", "Linearity: E[Σ X_i] = Σ E[X_i] (even if dependent!)", "Expected fixed points in random permutation: 1"),
            "n letters are placed randomly into n addressed envelopes. Expected number of correctly placed letters?\nLet I_k = 1 if letter k is right. E[I_k] = 1/n. By linearity, E[Σ I_k] = n(1/n) = 1!",
            "Thinking Linearity of Expectation requires independence — it NEVER does!",
            "Use indicator random variables + Linearity of Expectation to crush complex ISI counting expectations in 2 lines.",
            listOf(
                PracticeQuestion("i13_1", 113, "Expected number of fixed points in a uniformly random permutation of 100 elements is:", listOf("1", "10", "50", "1/100"), 0, "Sum of 100 indicators each with probability 1/100 equals 1."),
                PracticeQuestion("i13_2", 113, "A & B toss a fair coin alternately (A first). First to get Head wins. P(A wins) is:", listOf("1/2", "2/3", "3/4", "3/5"), 1, "p = 1/2 + (1/4)p => (3/4)p = 1/2 => p = 2/3."),
                PracticeQuestion("i13_3", 113, "Probability that a random 3-element permutation is a derangement is:", listOf("1/6", "1/3", "1/2", "2/3"), 1, "D_3 / 3! = 2/6 = 1/3.")
            )
        ),

        // ==================== PHASE 3 ====================
        isiChapter(
            14, 103, "Number Theory",
            "Phase 1 & 2", "Divisibility, Bézout, FTA, Modular Arithmetic, FLT, Euler, Wilson, CRT & Diophantine",
            PriorityTag.ESSENTIAL, 16,
            "ISI's highest-ROI single chapter! Covers Division Algorithm, Euclidean Algorithm & Bézout's Identity, Primes & FTA, Legendre's Formula v_p(n!), Congruences, Fermat's Little Theorem, Euler's Totient φ(n), Wilson's Theorem, Chinese Remainder Theorem, and Linear/Pell Diophantine Equations.",
            listOf("Bézout: ∃x,y∈Z with ax + by = gcd(a,b)", "FLT: a^(p-1) ≡ 1 (mod p) for p ∤ a", "Euler: a^φ(n) ≡ 1 (mod n) for gcd(a,n)=1", "Wilson: (p-1)! ≡ -1 (mod p) ⇔ p is prime", "Legendre: v_p(n!) = Σ ⌊n / p^k⌋"),
            "Find the last digit of 7^2025.\nφ(10) = 4 and gcd(7,10)=1, so 7^4 ≡ 1 (mod 10). 2025 = 4(506)+1 ⇒ 7^2025 ≡ 7^1 = 7 (mod 10).",
            "Applying Fermat's Little Theorem when gcd(a, p) ≠ 1, or dividing a congruence ac ≡ bc (mod m) by c without dividing m by gcd(c, m).",
            "For powers mod composite m, split m into prime powers using CRT!",
            listOf(
                PracticeQuestion("i14_1", 114, "Remainder when 2^100 is divided by 11 is:", listOf("1", "2", "4", "9"), 0, "By FLT, 2^10 ≡ 1 (mod 11) => 2^100 = (2^10)^10 ≡ 1 (mod 11)."),
                PracticeQuestion("i14_2", 114, "Euler's totient value φ(36) equals:", listOf("12", "18", "24", "6"), 0, "36 = 2²·3² => φ(36) = 36(1-1/2)(1-1/3) = 12."),
                PracticeQuestion("i14_3", 114, "Number of trailing zeros in 100! is:", listOf("20", "24", "25", "22"), 1, "v_5(100!) = ⌊100/5⌋ + ⌊100/25⌋ = 20 + 4 = 24.")
            )
        ),

        // ==================== PHASE 4 ====================
        isiChapter(
            15, 104, "Trigonometric Functions & Identities",
            "Basic Trig", "Compound/multiple angles, product-to-sum, conditional & telescoping trig sums",
            PriorityTag.ESSENTIAL, 9,
            "Master compound angles, double/triple angles, product-to-sum transformations, extreme values of a cos x + b sin x (range [-√(a²+b²), √(a²+b²)]), and sin(d/2) telescoping series.",
            listOf("a cos θ + b sin θ ∈ [-√(a²+b²), √(a²+b²)]", "sin 3θ = 3 sin θ - 4 sin³θ", "cos θ · cos 2θ · ... · cos 2^(n-1)θ = sin(2^n θ) / (2^n sin θ)", "A+B+C = π ⇒ tan A + tan B + tan C = tan A tan B tan C"),
            "Evaluate cos 20° cos 40° cos 80°.\nMultiply & divide by 2 sin 20°: sin 160° / (8 sin 20°) = sin 20° / (8 sin 20°) = 1/8.",
            "Forgetting that tan(A+B) fails when A+B = π/2 + kπ.",
            "Multiply cosine-doubling products by 2 sin(smallest angle) to trigger instant domino collapse!",
            listOf(
                PracticeQuestion("i15_1", 115, "Maximum value of 3 sin x + 4 cos x + 7 is:", listOf("12", "14", "10", "5"), 0, "Max of 3sin x + 4cos x is √(3²+4²) = 5 => 5 + 7 = 12."),
                PracticeQuestion("i15_2", 115, "Value of cos 20° · cos 40° · cos 80° is:", listOf("1/4", "1/8", "1/16", "√3/8"), 1, "sin(160°)/(8 sin 20°) = 1/8."),
                PracticeQuestion("i15_3", 115, "In a triangle ABC, if tan A = 2 and tan B = 3, then tan C equals:", listOf("1", "-1", "5", "1/5"), 0, "tan A + tan B + tan C = tan A tan B tan C => 5 + t = 6t => t = 1.")
            )
        ),
        isiChapter(
            16, 104, "Trigonometric Equations",
            "Ch. 15", "General solutions, bounding method & counting roots in intervals",
            PriorityTag.ESSENTIAL, 8,
            "Solve trig equations systematically without losing roots (never divide by sin x without checking sin x = 0!) and without adding extraneous roots when squaring. Master bounding (e.g., sin x + cos y = 2).",
            listOf("sin x = sin α ⇒ x = nπ + (-1)^n α", "cos x = cos α ⇒ x = 2nπ ± α", "tan x = tan α ⇒ x = nπ + α", "Check domain & extraneous roots after squaring"),
            "Solve sin x + sin 5x = 2.\nSince sin ≤ 1, we MUST have sin x = 1 AND sin 5x = 1 simultaneously.",
            "Canceling cos x from both sides of sin x cos x = cos x and losing all solutions of cos x = 0!",
            "Count solutions in [0, 2π] by sketching curves or using the unit circle.",
            listOf(
                PracticeQuestion("i16_1", 116, "Number of solutions of sin x = x/10 for x ∈ R is:", listOf("3", "5", "7", "9"), 2, "x=0 plus 3 positive crossings (near π, 2π, 3π since 3π ≈ 9.42 < 10) and 3 negative => 7."),
                PracticeQuestion("i16_2", 116, "Number of solutions of 2 cos²x - 3 cos x + 1 = 0 in [0, 2π] is:", listOf("2", "3", "4", "5"), 2, "cos x = 1 (0, 2π) or cos x = 1/2 (π/3, 5π/3) => 4 solutions."),
                PracticeQuestion("i16_3", 116, "General solution of sin x = 0 is:", listOf("2nπ", "nπ", "(2n+1)π/2", "nπ/2"), 1, "sin x = 0 at all integer multiples of π.")
            )
        ),
        isiChapter(
            17, 104, "Inverse Trigonometric Functions",
            "Ch. 04, 15", "Principal branches, piecewise identities & telescoping arctan sums",
            PriorityTag.IMPORTANT, 8,
            "Master principal ranges: arcsin ∈ [-π/2, π/2], arccos ∈ [0, π], arctan ∈ (-π/2, π/2). Watch out for arctan x + arctan y when xy > 1 (add π!), and telescoping Σ arctan(1/(1+k+k²)).",
            listOf("arcsin x + arccos x = π/2  (|x| ≤ 1)", "arctan x + arccot x = π/2  (x ∈ R)", "arctan x + arctan y = arctan((x+y)/(1-xy))  [if xy < 1]", "arctan(1/(1+k(k+1))) = arctan(k+1) - arctan(k)"),
            "Evaluate sin⁻¹(sin 5).\n5 rad is near 2π ≈ 6.28, so 5 - 2π ∈ [-π/2, π/2]. Thus sin⁻¹(sin 5) = 5 - 2π.",
            "Writing sin⁻¹(sin x) = x for ALL x — it only equals x when x ∈ [-π/2, π/2]!",
            "Rewrite arctan((b-a)/(1+ab)) = arctan(b) - arctan(a) for instant telescoping sums.",
            listOf(
                PracticeQuestion("i17_1", 117, "Value of cos⁻¹(cos(7π/6)) is:", listOf("7π/6", "5π/6", "π/6", "-π/6"), 1, "cos(7π/6) = cos(5π/6) and 5π/6 ∈ [0, π]."),
                PracticeQuestion("i17_2", 117, "Value of tan⁻¹(1/2) + tan⁻¹(1/3) is:", listOf("π/6", "π/4", "π/3", "π/2"), 1, "xy = 1/6 < 1 => tan⁻¹((5/6)/(5/6)) = tan⁻¹(1) = π/4."),
                PracticeQuestion("i17_3", 117, "Sum Σ_{k=1}^{∞} tan⁻¹(1 / (1 + k + k²)) equals:", listOf("π/4", "π/2", "π/3", "π"), 0, "Telescopes to lim tan⁻¹(n+1) - tan⁻¹(1) = π/2 - π/4 = π/4.")
            )
        ),
        isiChapter(
            18, 104, "Properties of Triangles & Heights–Distances",
            "Ch. 15", "Sine/Cosine rules, R, r, exradii, Heron's formula & Stewart's Theorem",
            PriorityTag.IMPORTANT, 8,
            "Connect geometry and trigonometry via Sine Rule (a/sin A = 2R), Cosine Rule, Area Δ = (1/2)ab sin C = rs = abc/(4R), and Stewart's Theorem for cevians.",
            listOf("Sine Rule: a/sin A = b/sin B = c/sin C = 2R", "Cosine Rule: c² = a² + b² - 2ab cos C", "Δ = rs = abc / (4R) = √(s(s-a)(s-b)(s-c))", "r = 4R sin(A/2) sin(B/2) sin(C/2)"),
            "For a 3-4-5 right triangle, R = 5/2 = 2.5 and r = Δ/s = 6/6 = 1.",
            "Using ambiguous case of Sine Rule without checking whether angle B could be obtuse.",
            "In a right triangle with legs a, b and hypotenuse c: R = c/2 and r = (a + b - c)/2.",
            listOf(
                PracticeQuestion("i18_1", 118, "In a right triangle with sides 5, 12, 13, the inradius r is:", listOf("1", "2", "2.5", "3"), 1, "r = (5 + 12 - 13)/2 = 2."),
                PracticeQuestion("i18_2", 118, "If a = 2, b = 3, C = 60°, then side c equals:", listOf("√7", "√13", "√5", "2√2"), 0, "c² = 4 + 9 - 2(2)(3)(1/2) = 7 => c = √7."),
                PracticeQuestion("i18_3", 118, "For an equilateral triangle of side a, the ratio R / r equals:", listOf("1", "2", "3", "√3"), 1, "R = a/√3, r = a/(2√3) => R/r = 2.")
            )
        ),
        isiChapter(
            19, 104, "Complex Numbers",
            "Ch. 06, 15", "Argand plane, Euler's formula, De Moivre, cube & nth roots of unity",
            PriorityTag.ESSENTIAL, 11,
            "Complex numbers unify algebra and 2D geometry! Master |z|, arg(z), Euler's form re^(iθ), De Moivre's Theorem, cube roots of unity (1 + ω + ω² = 0), nth roots of unity, and rotation theorem.",
            listOf("e^(iθ) = cos θ + i sin θ,  |z|² = z z̄", "1 + ω + ω² = 0,  ω³ = 1", "z^n - 1 = Π_{k=0}^{n-1} (z - e^(2πik/n))", "|z - z1| = |z - z2| ⇒ perpendicular bisector"),
            "Evaluate (1 + ω - ω²)⁶.\nSince 1 + ω = -ω², expression = (-2ω²)⁶ = 64 ω¹² = 64.",
            "Writing arg(z1 z2) = arg(z1) + arg(z2) without adjusting by ±2π for principal argument.",
            "Use rotation (z3 - z1)/(z2 - z1) = (|z3-z1|/|z2-z1|) e^(iθ) to solve Argand geometry in 2 lines!",
            listOf(
                PracticeQuestion("i19_1", 119, "If ω is a non-real cube root of unity, then (1 - ω + ω²)³ equals:", listOf("-8", "8", "-1", "1"), 0, "1 + ω² = -ω => (-2ω)³ = -8ω³ = -8."),
                PracticeQuestion("i19_2", 119, "Modulus of (3 + 4i) / (1 - i) is:", listOf("5/√2", "5/2", "5√2", "25/2"), 0, "|3+4i| / |1-i| = 5 / √2."),
                PracticeQuestion("i19_3", 119, "Sum of all 10th roots of unity is:", listOf("1", "10", "0", "-1"), 2, "Coefficient of z^9 in z^10 - 1 = 0 is 0.")
            )
        ),

        // ==================== PHASE 5 ====================
        isiChapter(
            20, 105, "Plane Geometry",
            "Basic Geometry", "Menelaus, Ceva, Power of a Point, Ptolemy & Simson Line",
            PriorityTag.ESSENTIAL, 11,
            "Olympiad-grade Euclidean geometry for ISI: Similarity, Angle Bisector Theorem, Ceva & Menelaus, Cyclic Quadrilaterals & Ptolemy's Theorem, Power of a Point, Radical Axis, and Euler Line.",
            listOf("Ceva: (AF/FB)(BD/DC)(CE/EA) = 1", "Ptolemy (cyclic): AC · BD = AB·CD + BC·AD", "Power of Point: PA·PB = PC·PD = PT²", "Euler Line: H, G, O collinear with HG : GO = 2 : 1"),
            "In cyclic quad ABCD with AB=3, BC=4, CD=5, DA=6 and AC=7, find BD.\nPtolemy: 7·BD = 3·5 + 4·6 = 39 => BD = 39/7.",
            "Assuming a quadrilateral is cyclic without proving opposite angles sum to 180° or subtended angles are equal.",
            "Chase angles + Power of a Point first — 70% of ISI UGB geometry proofs crack right there.",
            listOf(
                PracticeQuestion("i20_1", 120, "On the Euler line of a non-equilateral triangle, the ratio HG : GO equals:", listOf("1 : 1", "2 : 1", "3 : 1", "1 : 2"), 1, "Centroid G divides orthocenter H and circumcenter O in ratio 2 : 1."),
                PracticeQuestion("i20_2", 120, "In a cyclic quadrilateral, AB=2, BC=3, CD=4, DA=5 and diagonal AC=5. Diagonal BD is:", listOf("23/5", "22/5", "4", "24/5"), 0, "Ptolemy: 5·BD = 2·4 + 3·5 = 23 => BD = 23/5."),
                PracticeQuestion("i20_3", 120, "Secant PAB cuts circle at A, B with PA=4, AB=5. Tangent PT length is:", listOf("6", "√20", "3", "9"), 0, "PT² = PA·PB = 4 × (4+5) = 36 => PT = 6.")
            )
        ),
        isiChapter(
            21, 105, "Mensuration",
            "Ch. 20", "3D solids, frustums, Euler's polyhedron formula & Cavalieri's Principle",
            PriorityTag.IMPORTANT, 7,
            "Beyond basic area/volume: Euler's polyhedron formula V - E + F = 2, Cavalieri's Principle, inscribed spheres/cones/cylinders, and scaling laws (Area ∝ k², Volume ∝ k³).",
            listOf("Euler's Polyhedron: V - E + F = 2", "Frustum Vol = (πh/3)(R² + Rr + r²)", "Cone Vol = (1/3)πr²h,  Sphere Vol = (4/3)πr³", "Similar solids ratio k ⇒ Area k², Volume k³"),
            "A cone is cut parallel to base at half its height. Ratio of top cone volume to frustum?\nTop/Whole = (1/2)³ = 1/8 => Top : Frustum = 1 : 7.",
            "Using ratio 1:2 for volume when linear dimensions scale by 1:2 — volume scales by (1/2)³ = 1/8!",
            "Always look for scaling ratios k² and k³ to avoid messy algebra.",
            listOf(
                PracticeQuestion("i21_1", 121, "A convex polyhedron has 8 faces and 12 edges. Number of vertices V is:", listOf("4", "6", "8", "10"), 1, "V - E + F = 2 => V - 12 + 8 = 2 => V = 6."),
                PracticeQuestion("i21_2", 121, "A cone is sliced parallel to base at 1/3 height from apex. Ratio of top volume to total volume:", listOf("1/3", "1/9", "1/27", "8/27"), 2, "Volume scales as (1/3)³ = 1/27."),
                PracticeQuestion("i21_3", 121, "Largest sphere inscribed in a cube of side 6 has volume:", listOf("36π", "72π", "288π", "18π"), 0, "r = 3 => (4/3)π(27) = 36π.")
            )
        ),
        isiChapter(
            22, 105, "Coordinate Basics, Locus & Polar Coordinates",
            "Basic Coord Geo", "Shoelace area, triangle centers, locus elimination & polar r, θ",
            PriorityTag.ESSENTIAL, 8,
            "Master section formula, Shoelace area formula, centroid/incenter/orthocenter coordinates, shifting/rotation of axes, locus derivation, and polar coordinates (x = r cos θ, y = r sin θ).",
            listOf("Centroid: ((x1+x2+x3)/3, (y1+y2+y3)/3)", "Incenter: ((ax1+bx2+cx3)/(a+b+c), ...)", "Area = (1/2)|Σ (x_i y_{i+1} - x_{i+1} y_i)|", "Polar: x = r cos θ, y = r sin θ, r² = x² + y²"),
            "Find locus of point equidistant from (2,0) and (-2,0).\n(x-2)² + y² = (x+2)² + y² => x = 0 (the y-axis).",
            "Forgetting to eliminate the parameter completely when writing a locus equation.",
            "In a right triangle with legs along axes (0,0), (a,0), (0,b): Orthocenter is (0,0) and Circumcenter is (a/2, b/2)!",
            listOf(
                PracticeQuestion("i22_1", 122, "Circumcenter of the triangle with vertices (0,0), (6,0), (0,8) is:", listOf("(3, 4)", "(2, 8/3)", "(0, 0)", "(4, 3)"), 0, "Right triangle: circumcenter is midpoint of hypotenuse = (3, 4)."),
                PracticeQuestion("i22_2", 122, "Polar equation r = 4 cos θ represents a:", listOf("Line", "Circle of radius 2", "Parabola", "Circle of radius 4"), 1, "r² = 4r cos θ => x² + y² - 4x = 0 => circle centered at (2,0), radius 2."),
                PracticeQuestion("i22_3", 122, "Area of triangle with vertices (0,0), (4,1), (2,5) is:", listOf("9", "18", "10", "8"), 0, "(1/2)|4(5) - 1(2)| = (1/2)(18) = 9.")
            )
        ),
        isiChapter(
            23, 105, "Straight Lines",
            "Ch. 22", "Family of lines, angle bisectors, reflection & pair of straight lines",
            PriorityTag.ESSENTIAL, 9,
            "Master all line forms, perpendicular distance, family of lines L1 + λL2 = 0, acute/obtuse angle bisectors, image/foot of perpendicular, and homogeneous pair of lines ax² + 2hxy + by² = 0.",
            listOf("Dist from (x0,y0) to ax+by+c=0: |ax0+by0+c|/√(a²+b²)", "Parallel dist: |c1 - c2| / √(a²+b²)", "Family through L1∩L2: L1 + λL2 = 0", "Pair ax²+2hxy+by²=0: tan θ = 2√(h²-ab)/|a+b|"),
            "Foot of perpendicular from (x1,y1) to ax+by+c=0 satisfies (x-x1)/a = (y-y1)/b = -(ax1+by1+c)/(a²+b²).",
            "Forgetting the factor of 2 in the image (reflection) formula vs foot of perpendicular.",
            "Whenever a family of lines ax+by+c=0 satisfies a linear relation like 2a+3b-c=0, all lines pass through fixed point (-2, -3)!",
            listOf(
                PracticeQuestion("i23_1", 123, "All lines ax + by + c = 0 with a + 2b + c = 0 pass through the fixed point:", listOf("(1, 2)", "(-1, -2)", "(2, 1)", "(1, -2)"), 0, "Substitute x=1, y=2 => a + 2b + c = 0 always holds!"),
                PracticeQuestion("i23_2", 123, "Lines represented by 3x² + 5xy - 3y² = 0 are:", listOf("Parallel", "Perpendicular", "Coincident", "At 45°"), 1, "a + b = 3 + (-3) = 0 => perpendicular!"),
                PracticeQuestion("i23_3", 123, "Distance between 3x + 4y = 5 and 3x + 4y = 20 is:", listOf("3", "5", "15", "4"), 0, "|20 - 5| / √(3²+4²) = 15/5 = 3.")
            )
        ),
        isiChapter(
            24, 105, "Circle",
            "Ch. 23", "Tangents, chord of contact, radical axis & orthogonality",
            PriorityTag.ESSENTIAL, 9,
            "Master S = x²+y²+2gx+2fy+c = 0, tangent T = 0, length of tangent √S1, chord of contact T = 0, radical axis S1 - S2 = 0, and orthogonal circles condition 2g1g2 + 2f1f2 = c1 + c2.",
            listOf("Tangent at (x1,y1): xx1 + yy1 + g(x+x1) + f(y+y1) + c = 0", "Length of tangent: √S1", "Orthogonality: 2g1g2 + 2f1f2 = c1 + c2", "Radical axis: S1 - S2 = 0"),
            "Circles x²+y²+2x-4y+1=0 and x²+y²-4x+2y+k=0 are orthogonal. Find k.\n2(1)(-2) + 2(-2)(1) = 1 + k => -8 = 1 + k => k = -9.",
            "Applying S1 - S2 = 0 before making the coefficients of x² and y² equal to 1 in BOTH circles!",
            "Use T = S1 for chord with given midpoint (x1, y1) — works for ALL conics too!",
            listOf(
                PracticeQuestion("i24_1", 124, "Length of tangent from (5, 1) to x² + y² = 9 is:", listOf("√17", "√26", "4", "√35"), 0, "√(5² + 1² - 9) = √17."),
                PracticeQuestion("i24_2", 124, "Condition for x²+y²+2g1x+2f1y+c1=0 and x²+y²+2g2x+2f2y+c2=0 to be orthogonal:", listOf("g1g2+f1f2 = c1+c2", "2g1g2+2f1f2 = c1+c2", "g1g2+f1f2 = 0", "c1 = c2"), 1, "r1² + r2² = d² simplifies to 2g1g2 + 2f1f2 = c1 + c2."),
                PracticeQuestion("i24_3", 124, "Number of common tangents to two circles touching externally is:", listOf("1", "2", "3", "4"), 2, "2 direct + 1 transverse = 3 common tangents.")
            )
        ),
        isiChapter(
            25, 105, "Parabola",
            "Ch. 23–24", "Parametric (at², 2at), focal chords, tangents, normals & reflection property",
            PriorityTag.ESSENTIAL, 9,
            "Standard parabola y² = 4ax has focus (a,0), directrix x = -a, latus rectum 4a, and parametric point (at², 2at). Focal chord endpoints satisfy t1·t2 = -1, and tangents at focal chord ends meet orthogonally on the directrix!",
            listOf("y² = 4ax: Focus (a,0), Directrix x = -a, LR = 4a", "Tangent: ty = x + at²  (slope 1/t)  or  y = mx + a/m", "Focal chord: t1 · t2 = -1", "Normal at t: y + tx = 2at + at³"),
            "If one end of a focal chord of y² = 8x is (2, 4), find the other end.\na=2, t1 = 4/(2·2) = 1 => t2 = -1 => other end is (2, -4).",
            "Forgetting that the reflection property sends any ray parallel to the axis directly through the focus.",
            "Parameter t makes 90% of parabola proofs trivial algebra!",
            listOf(
                PracticeQuestion("i25_1", 125, "Length of latus rectum of y² = 12x is:", listOf("3", "6", "12", "24"), 2, "4a = 12."),
                PracticeQuestion("i25_2", 125, "Tangents at the ends of a focal chord of a parabola intersect at:", listOf("Focus", "Vertex", "Directrix at 90°", "Axis"), 2, "t1·t2 = -1 ⇒ slopes (1/t1)(1/t2) = -1 and x = a t1 t2 = -a (directrix)."),
                PracticeQuestion("i25_3", 125, "Line y = 2x + c is tangent to y² = 16x when c equals:", listOf("2", "4", "8", "1"), 0, "a = 4, m = 2 => c = a/m = 4/2 = 2.")
            )
        ),
        isiChapter(
            26, 105, "Ellipse",
            "Ch. 24–25", "Eccentricity, auxiliary circle, focal distances & director circle",
            PriorityTag.IMPORTANT, 9,
            "x²/a² + y²/b² = 1 (a > b): b² = a²(1-e²), foci (±ae, 0), sum of focal distances PF1 + PF2 = 2a, parametric (a cos θ, b sin θ), director circle x² + y² = a² + b².",
            listOf("b² = a²(1 - e²),  0 < e < 1", "PF1 + PF2 = 2a,  LR = 2b²/a", "Tangent: y = mx ± √(a²m² + b²)", "Director circle: x² + y² = a² + b²"),
            "For x²/25 + y²/16 = 1: a=5, b=4 => e = √(1 - 16/25) = 3/5, foci = (±3, 0), PF1+PF2 = 10.",
            "Confusing eccentric angle θ with polar angle of point P — θ is the angle on the auxiliary circle x²+y²=a²!",
            "Area of ellipse = πab (scaling a circle of radius a by b/a along y-axis).",
            listOf(
                PracticeQuestion("i26_1", 126, "Eccentricity of the ellipse 9x² + 25y² = 225 is:", listOf("3/5", "4/5", "2/5", "1/2"), 1, "a²=25, b²=9 => e = √(1 - 9/25) = 4/5."),
                PracticeQuestion("i26_2", 126, "Radius of the director circle of x²/16 + y²/9 = 1 is:", listOf("5", "7", "25", "√7"), 0, "R = √(a² + b²) = √(16 + 9) = 5."),
                PracticeQuestion("i26_3", 126, "Sum of focal distances of any point on x²/36 + y²/20 = 1 is:", listOf("6", "12", "8", "16"), 1, "2a = 2(6) = 12.")
            )
        ),
        isiChapter(
            27, 105, "Hyperbola",
            "Ch. 26", "Eccentricity e > 1, asymptotes, conjugate & rectangular hyperbola",
            PriorityTag.IMPORTANT, 9,
            "x²/a² - y²/b² = 1: b² = a²(e²-1), |PF1 - PF2| = 2a, asymptotes y = ±(b/a)x, rectangular hyperbola xy = c² has e = √2.",
            listOf("b² = a²(e² - 1),  e > 1", "|PF1 - PF2| = 2a,  LR = 2b²/a", "Asymptotes: x²/a² - y²/b² = 0", "1/e1² + 1/e2² = 1 (conjugate pair)"),
            "If a hyperbola has e1 = 2, its conjugate hyperbola has 1/e2² = 1 - 1/4 = 3/4 => e2 = 2/√3.",
            "Forgetting that the director circle x² + y² = a² - b² exists ONLY when a > b.",
            "Remember 1/e1² + 1/e2² = 1 — it's an instant UGA shortcut!",
            listOf(
                PracticeQuestion("i27_1", 127, "Eccentricity of the rectangular hyperbola xy = 16 is:", listOf("1", "√2", "2", "√3"), 1, "Every rectangular hyperbola has e = √2."),
                PracticeQuestion("i27_2", 127, "Asymptotes of x²/9 - y²/16 = 1 are:", listOf("y = ±(3/4)x", "y = ±(4/3)x", "y = ±(9/16)x", "y = ±x"), 1, "y = ±(b/a)x = ±(4/3)x."),
                PracticeQuestion("i27_3", 127, "If e1 = 5/4 for a hyperbola, eccentricity e2 of its conjugate is:", listOf("5/3", "4/3", "3/5", "√2"), 0, "1/e2² = 1 - 16/25 = 9/25 => e2 = 5/3.")
            )
        ),
        isiChapter(
            28, 105, "Determinants",
            "Ch. 07, 23", "Row ops, Vandermonde, skew-symmetric, Cramer's Rule & differentiation",
            PriorityTag.ESSENTIAL, 9,
            "Master determinant properties, row/column operations, Vandermonde determinant Π(x_j - x_i), odd-order skew-symmetric det = 0, |kA| = k^n |A|, |adj(A)| = |A|^(n-1), and Cramer's Rule.",
            listOf("|AB| = |A||B|,  |A^T| = |A|,  |kA| = k^n |A|", "|adj(A)| = |A|^(n-1)", "Odd-order skew-symmetric matrix ⇒ |A| = 0", "Vandermonde 3×3: (b-a)(c-a)(c-b)"),
            "If A is 3×3 with |A| = 4, find |2 adj(A)|.\n|2 adj(A)| = 2³ |adj(A)| = 8 · |A|² = 8 × 16 = 128.",
            "Writing |kA| = k|A| instead of k^n |A| for an n×n matrix!",
            "Check if R1+R2+R3 gives a common factor before expanding any 3×3 determinant.",
            listOf(
                PracticeQuestion("i28_1", 128, "If A is a 3×3 matrix with |A| = 3, then |2A| equals:", listOf("6", "12", "24", "18"), 2, "|2A| = 2³ |A| = 8 × 3 = 24."),
                PracticeQuestion("i28_2", 128, "Determinant of any 5×5 skew-symmetric real matrix is:", listOf("1", "-1", "0", "5"), 2, "|-A| = (-1)^5 |A| = -|A| => |A| = 0."),
                PracticeQuestion("i28_3", 128, "If A is 3×3 with |A| = 5, then |adj(A)| equals:", listOf("5", "25", "125", "15"), 1, "|adj(A)| = |A|^(3-1) = 5² = 25.")
            )
        ),
        isiChapter(
            29, 105, "Matrices",
            "Ch. 28", "Algebra of matrices, inverses, rank, Cayley-Hamilton & eigenvalues",
            PriorityTag.ESSENTIAL, 10,
            "Master matrix multiplication (non-commutative!), transpose (AB)^T = B^T A^T, inverse (AB)⁻¹ = B⁻¹A⁻¹, symmetric/orthogonal/idempotent/nilpotent matrices, trace tr(AB) = tr(BA), and Cayley-Hamilton Theorem.",
            listOf("(AB)^T = B^T A^T,  (AB)⁻¹ = B⁻¹ A⁻¹", "A · adj(A) = |A| I", "tr(A) = Σ λ_i,  det(A) = Π λ_i", "Cayley-Hamilton: A² - tr(A)A + det(A)I = 0 (2×2)"),
            "If A = [[2,1],[1,2]], tr(A)=4, det(A)=3, so eigenvalues are 1 and 3 and A² - 4A + 3I = 0.",
            "Assuming AB = 0 implies A = 0 or B = 0, or assuming (A+B)² = A² + 2AB + B² (only true when AB = BA!).",
            "For A^n of a 2×2 matrix, use Cayley-Hamilton or diagonalization to crush high powers in seconds.",
            listOf(
                PracticeQuestion("i29_1", 129, "If A is an orthogonal matrix (A^T A = I), then det(A) must be:", listOf("0", "1 only", "±1", "Any real"), 2, "|A^T||A| = |A|² = 1 => |A| = ±1."),
                PracticeQuestion("i29_2", 129, "If A² = A (idempotent), then (I + A)³ - 7A simplifies to:", listOf("I", "I + A", "I - A", "2I"), 0, "(I+A)³ = I + 3A + 3A² + A³ = I + 7A => I + 7A - 7A = I."),
                PracticeQuestion("i29_3", 129, "Sum of eigenvalues of [[3, 4], [1, 5]] is:", listOf("11", "8", "15", "2"), 1, "Sum of eigenvalues = trace = 3 + 5 = 8.")
            )
        ),

        // ==================== PHASE 6 ====================
        isiChapter(
            30, 106, "Sequences",
            "Phase 1 & 2", "Convergence, Monotone Convergence Theorem, Squeeze & Stolz-Cesàro",
            PriorityTag.ESSENTIAL, 10,
            "Real analysis begins here! Master ε-N convergence, Monotone Convergence Theorem (bounded + monotone ⇒ convergent), Squeeze Theorem, Cauchy sequences, (1+1/n)^n → e, and Cesàro means.",
            listOf("lim (1 + x/n)^n = e^x", "lim n^(1/n) = 1", "MCT: Bounded & Monotone ⇒ Convergent", "If a_n → L then (a_1+...+a_n)/n → L"),
            "Let a_1 = √2, a_{n+1} = √(2 + a_n). Increasing and bounded above by 2, so L = √(2 + L) ⇒ L = 2.",
            "Taking L = f(L) BEFORE proving that the limit L actually exists (always prove bounded + monotone first in UGB!).",
            "Remember the hierarchy: ln n << n^a << b^n << n! << n^n.",
            listOf(
                PracticeQuestion("i30_1", 130, "Limit as n → ∞ of (1 + 3/n)^n is:", listOf("e", "e³", "3e", "1"), 1, "Standard limit (1 + x/n)^n → e^x = e³."),
                PracticeQuestion("i30_2", 130, "If a_1 = 1 and a_{n+1} = √(6 + a_n), then lim a_n equals:", listOf("2", "3", "6", "√6"), 1, "Bounded & increasing; L² - L - 6 = 0 with L > 0 => L = 3."),
                PracticeQuestion("i30_3", 130, "Limit as n → ∞ of (n!)^(1/n) / n is:", listOf("0", "1", "1/e", "e"), 2, "By Stirling / Riemann sum of ln x, limit = 1/e.")
            )
        ),
        isiChapter(
            31, 106, "Limits & Continuity",
            "Ch. 04, 30", "Standard limits, Taylor expansions, IVT & uniform continuity",
            PriorityTag.ESSENTIAL, 11,
            "Master indeterminate forms, Taylor series expansions (sin x ≈ x - x³/6, e^x ≈ 1+x+x²/2), 1^∞ form exp(lim g(f-1)), continuity classification, and Intermediate Value Theorem (IVT) for fixed-point UGB proofs!",
            listOf("lim_{x→0} sin(x)/x = 1,  (e^x - 1)/x = 1,  (1-cos x)/x² = 1/2", "1^∞ form: lim f^g = exp(lim g(f - 1))", "IVT: Continuous on [a,b] takes every value between f(a) and f(b)", "Continuous f:[0,1]→[0,1] always has a fixed point f(c)=c"),
            "Evaluate lim_{x→0} (tan x - sin x) / x³.\nUse Taylor: (x + x³/3) - (x - x³/6) = x³/2 => limit = 1/2.",
            "Applying L'Hôpital's rule when the limit is NOT 0/0 or ∞/∞, or using it recursively when Taylor expansion gives the answer in 1 line.",
            "For UGB 'prove there exists c such that f(c) = g(c)', define h(x) = f(x) - g(x) and apply IVT!",
            listOf(
                PracticeQuestion("i31_1", 131, "Value of lim_{x→0} (tan x - sin x) / x³ is:", listOf("0", "1/2", "1/3", "1"), 1, "tan x - sin x = sin x(1 - cos x)/cos x ~ x · (x²/2) => 1/2."),
                PracticeQuestion("i31_2", 131, "Value of lim_{x→0} (1 + 2x)^(3/x) is:", listOf("e²", "e³", "e⁵", "e⁶"), 3, "exp(lim (3/x)(2x)) = e⁶."),
                PracticeQuestion("i31_3", 131, "Every odd-degree real polynomial has at least one real root because of:", listOf("Rolle's Theorem", "Intermediate Value Theorem", "Cauchy's Theorem", "L'Hôpital"), 1, "Opposite signs as x → ±∞ + continuity ⇒ IVT guarantees a root.")
            )
        ),
        isiChapter(
            32, 106, "Differentiation & Mean Value Theorems",
            "Ch. 31", "Differentiability, Rolle's, Lagrange MVT, Cauchy MVT & Leibniz rule",
            PriorityTag.ESSENTIAL, 11,
            "Master first-principles differentiability, implicit/parametric/logarithmic differentiation, Rolle's Theorem (counting roots!), Lagrange's MVT (proving inequalities!), and Cauchy's MVT.",
            listOf("Rolle: f(a)=f(b) ⇒ ∃c∈(a,b), f'(c)=0", "LMVT: ∃c∈(a,b), f'(c) = (f(b)-f(a))/(b-a)", "At most k+1 real roots if f^(k)(x) ≠ 0", "Leibniz: (uv)^(n) = Σ C(n,k) u^(k) v^(n-k)"),
            "Prove |sin a - sin b| ≤ |a - b|.\nBy LMVT on sin x: (sin a - sin b)/(a - b) = cos c, and |cos c| ≤ 1.",
            "Assuming continuity implies differentiability (counterexample: |x| at x = 0).",
            "To prove an equation has AT MOST k roots, apply Rolle's Theorem repeatedly to its derivatives!",
            listOf(
                PracticeQuestion("i32_1", 132, "At x = 0, the function f(x) = x|x| is:", listOf("Not continuous", "Continuous but not differentiable", "Differentiable with f'(0) = 0", "Differentiable with f'(0) = 1"), 2, "lim (x|x| - 0)/x = lim |x| = 0, so f'(0) = 0."),
                PracticeQuestion("i32_2", 132, "If f'(x) > 0 for all x ∈ R, the maximum number of real roots of f(x) = 0 is:", listOf("0", "1", "2", "Infinite"), 1, "Strictly increasing function can cross the x-axis at most once (Rolle)."),
                PracticeQuestion("i32_3", 132, "Derivative of x^x with respect to x (for x > 0) is:", listOf("x·x^(x-1)", "x^x ln x", "x^x (1 + ln x)", "x^x / x"), 2, "d/dx (e^(x ln x)) = x^x (1 + ln x).")
            )
        ),
        isiChapter(
            33, 106, "Tangents, Normals & Maxima–Minima",
            "Ch. 32", "Monotonicity, convexity, Jensen's inequality & optimization",
            PriorityTag.ESSENTIAL, 10,
            "Use f'(x) for monotonicity and extrema, f''(x) for concavity/inflection points, and calculus-based inequality proofs (like e^x ≥ 1 + x and ln x ≤ x - 1).",
            listOf("e^x ≥ 1 + x ∀x ∈ R", "ln x ≤ x - 1 ∀x > 0", "f'' > 0 ⇒ convex (min at f'=0)", "Compare π^e vs e^π using f(x) = (ln x)/x"),
            "Which is larger: e^π or π^e?\nConsider f(x) = (ln x)/x. f'(x) = (1 - ln x)/x² < 0 for x > e. Since π > e, (ln e)/e > (ln π)/π ⇒ e^π > π^e!",
            "Assuming f'(c) = 0 guarantees a local extremum (counterexample: x³ at x = 0 is an inflection point).",
            "For comparing a^b vs b^a, ALWAYS test monotonicity of f(x) = (ln x)/x (peaks at x = e)!",
            listOf(
                PracticeQuestion("i33_1", 133, "Maximum value of f(x) = (ln x) / x for x > 0 occurs at x =", listOf("1", "e", "1/e", "e²"), 1, "f'(x) = (1 - ln x)/x² = 0 at x = e."),
                PracticeQuestion("i33_2", 133, "Between e^π and π^e, which is strictly larger?", listOf("e^π", "π^e", "Both are equal", "Cannot be compared"), 0, "Since (ln x)/x peaks at e, (ln e)/e > (ln π)/π => e^π > π^e."),
                PracticeQuestion("i33_3", 133, "Minimum value of x² - 4x + 7 for x ∈ R is:", listOf("3", "7", "2", "4"), 0, "f'(x) = 2x - 4 = 0 at x = 2 => 4 - 8 + 7 = 3.")
            )
        ),
        isiChapter(
            34, 106, "Curve Sketching",
            "Ch. 31–33", "Asymptotes, symmetries, cusps & counting roots graphically",
            PriorityTag.IMPORTANT, 8,
            "A systematic 7-step sketcher: Domain, Symmetry, Intercepts, Asymptotes (vertical/horizontal/oblique), Monotonicity (f'), Concavity (f''), and Critical Limits. Essential for ISI root-counting questions!",
            listOf("Horizontal asymptote: lim_{x→±∞} f(x) = L", "Oblique asymptote y = mx + c: m = lim f(x)/x, c = lim(f(x)-mx)", "Even: f(-x)=f(x) (y-axis sym); Odd: f(-x)=-f(x) (origin sym)", "Inflection point: f'' changes sign"),
            "Sketch y = x e^(-x): 0 at x=0, max 1/e at x=1, inflection at x=2, y→0⁺ as x→+∞, y→-∞ as x→-∞.",
            "Forgetting to check left/right limits near vertical asymptotes or endpoints of the domain.",
            "In ISI UGA, counting solutions of f(x) = k is just sliding a horizontal line y = k across the sketch of f(x)!",
            listOf(
                PracticeQuestion("i34_1", 134, "Number of real solutions of x · e^(-x) = 1/4 is:", listOf("0", "1", "2", "3"), 2, "Max of x e^(-x) is 1/e ≈ 0.368 > 0.25, and it goes 0→1/e→0 on (0,∞) => 2 roots."),
                PracticeQuestion("i34_2", 134, "Point of inflection of y = x · e^(-x) occurs at x =", listOf("0", "1", "2", "e"), 2, "y'' = (x - 2)e^(-x) changes sign at x = 2."),
                PracticeQuestion("i34_3", 134, "Oblique asymptote of y = (x² + 2x + 3) / (x + 1) is:", listOf("y = x", "y = x + 1", "y = x + 2", "y = 2x + 1"), 1, "(x²+2x+3)/(x+1) = x + 1 + 2/(x+1) => y = x + 1.")
            )
        ),
        isiChapter(
            35, 106, "Indefinite Integration",
            "Ch. 32", "Substitution, by parts, partial fractions, e^x(f+f') & reduction formulas",
            PriorityTag.ESSENTIAL, 10,
            "Master all integration techniques: clever algebraic substitutions, Integration by Parts (ILATE), ∫ e^x [f(x) + f'(x)] dx = e^x f(x) + C, partial fractions, Weierstrass t = tan(x/2), and reduction formulas.",
            listOf("∫ u dv = uv - ∫ v du", "∫ e^x [f(x) + f'(x)] dx = e^x f(x) + C", "∫ dx/(x² + a²) = (1/a) tan⁻¹(x/a) + C", "∫ dx/√(a² - x²) = sin⁻¹(x/a) + C"),
            "Evaluate ∫ e^x (sin x + cos x) dx.\nHere f(x) = sin x, f'(x) = cos x ⇒ e^x sin x + C.",
            "Forgetting the constant +C or absolute value in ∫ dx/x = ln|x| + C.",
            "Whenever you see e^x multiplied by a messy sum, try splitting into f(x) + f'(x)!",
            listOf(
                PracticeQuestion("i35_1", 135, "∫ e^x (1/x - 1/x²) dx equals:", listOf("e^x / x + C", "-e^x / x + C", "e^x ln x + C", "e^x / x² + C"), 0, "f(x) = 1/x, f'(x) = -1/x² => e^x / x + C."),
                PracticeQuestion("i35_2", 135, "∫ ln(x) dx equals:", listOf("1/x + C", "x ln x - x + C", "x ln x + x + C", "(ln x)²/2 + C"), 1, "By parts with u = ln x, dv = dx => x ln x - x + C."),
                PracticeQuestion("i35_3", 135, "∫ dx / (x² + 4) equals:", listOf("tan⁻¹(x/2) + C", "(1/2) tan⁻¹(x/2) + C", "(1/4) tan⁻¹(x/4) + C", "2 tan⁻¹(x/2) + C"), 1, "(1/a) tan⁻¹(x/a) with a = 2.")
            )
        ),
        isiChapter(
            36, 106, "Definite Integration & Area Under Curves",
            "Ch. 35", "King's Property, Wallis, Leibniz Integral Rule & Riemann Sums",
            PriorityTag.ESSENTIAL, 12,
            "ISI's favorite calculus chapter! Master King's Property ∫_a^b f(x) = ∫_a^b f(a+b-x), even/odd symmetry, Leibniz differentiation under the integral sign, Limit of Riemann Sums (1/n Σ f(k/n) → ∫_0^1 f(x)dx), and integral inequalities.",
            listOf("King's Property: ∫_a^b f(x)dx = ∫_a^b f(a+b-x)dx", "Leibniz: d/dx ∫_{g(x)}^{h(x)} f(t)dt = f(h)h' - f(g)g'", "Riemann Sum: lim (1/n) Σ_{k=1}^n f(k/n) = ∫_0^1 f(x)dx", "Wallis: ∫_0^(π/2) sin^n x dx"),
            "Evaluate I = ∫_0^(π/2) sin^5 x / (sin^5 x + cos^5 x) dx.\nBy King's Property (x → π/2 - x): 2I = ∫_0^(π/2) 1 dx = π/2 ⇒ I = π/4!",
            "Applying King's Property without checking that the integral actually converges (no infinite discontinuities inside).",
            "Spot f(x)/(f(x)+f(a+b-x)) immediately — its definite integral is ALWAYS (b - a)/2!",
            listOf(
                PracticeQuestion("i36_1", 136, "Value of ∫_0^(π/2) √(sin x) / (√(sin x) + √(cos x)) dx is:", listOf("π/2", "π/4", "1", "π/8"), 1, "By King's Property, I = (π/2 - 0)/2 = π/4."),
                PracticeQuestion("i36_2", 136, "Limit as n → ∞ of (1/n) Σ_{k=1}^n (k/n)² equals:", listOf("1/2", "1/3", "1/4", "1"), 1, "Riemann sum for ∫_0^1 x² dx = 1/3."),
                PracticeQuestion("i36_3", 136, "Value of ∫_{-1}^{1} x³ cos(x) dx is:", listOf("0", "2", "1", "sin 1"), 0, "Integrand is an odd function on symmetric interval [-1, 1] => 0.")
            )
        ),
        isiChapter(
            37, 106, "Differential Equations",
            "Ch. 35–36", "Separable, homogeneous, exact, linear IF & Bernoulli ODEs",
            PriorityTag.ESSENTIAL, 9,
            "Master order vs degree, variable separable, homogeneous (y = vx), first-order linear ODE dy/dx + P(x)y = Q(x) with Integrating Factor IF = e^(∫P dx), Bernoulli equations, and orthogonal trajectories.",
            listOf("Linear ODE: y' + P(x)y = Q(x) ⇒ IF = e^(∫ P(x) dx)", "Solution: y · IF = ∫ Q(x) · IF dx + C", "Homogeneous: put y = vx ⇒ dy/dx = v + x dv/dx", "Orthogonal trajectories: replace dy/dx by -dx/dy"),
            "Solve dy/dx + y/x = x² (x > 0).\nIF = e^(∫ dx/x) = x. Then d(xy)/dx = x³ ⇒ xy = x⁴/4 + C.",
            "Finding the degree of a differential equation before clearing fractional powers or transcendental functions of y'.",
            "Look for exact differentials like x dy + y dx = d(xy) and (x dy - y dx)/x² = d(y/x)!",
            listOf(
                PracticeQuestion("i37_1", 137, "Integrating factor of dy/dx + (2/x)y = x³ (x > 0) is:", listOf("x", "x²", "e^(2x)", "2 ln x"), 1, "IF = e^(∫ 2/x dx) = e^(2 ln x) = x²."),
                PracticeQuestion("i37_2", 137, "Orthogonal trajectories of the family of circles x² + y² = c² are:", listOf("Parabolas", "Lines through origin y = kx", "Hyperbolas", "Circles"), 1, "ODE is dy/dx = -x/y; replace by -dx/dy => dy/dx = y/x => y = kx."),
                PracticeQuestion("i37_3", 137, "Order and degree of (d²y/dx²)³ + (dy/dx)⁴ + y = 0 are:", listOf("Order 2, Degree 3", "Order 2, Degree 4", "Order 3, Degree 2", "Order 4, Degree 2"), 0, "Highest derivative is d²y/dx² (order 2), raised to power 3 (degree 3).")
            )
        )
    )
}
