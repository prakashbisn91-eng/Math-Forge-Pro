package com.isimathforge.app.data

import com.isimathforge.app.model.MathTrack
import com.isimathforge.app.model.PracticeQuestion
import kotlin.math.abs
import kotlin.random.Random

object QuestionEngine {

    private fun gcd(a: Int, b: Int): Int {
        var x = abs(a)
        var y = abs(b)
        while (y != 0) {
            val t = x % y
            x = y
            y = t
        }
        return x
    }

    private fun makeOptions(correct: String, distractors: List<String>, rng: Random): Pair<List<String>, Int> {
        val pool = linkedSetOf(correct)
        for (d in distractors) {
            if (pool.size < 4 && d != correct) pool.add(d)
        }
        var bump = 1
        while (pool.size < 4) {
            pool.add("$correct ($bump)")
            bump++
        }
        val list = pool.toList().shuffled(rng)
        return list to list.indexOf(correct)
    }

    private fun makeIntOptions(correct: Int, offsets: List<Int>, rng: Random): Pair<List<String>, Int> {
        val distractors = offsets.map { (correct + it).toString() }
        return makeOptions(correct.toString(), distractors, rng)
    }

    fun getPracticeSet(chapterId: Int, count: Int = 8, seed: Long = System.currentTimeMillis()): List<PracticeQuestion> {
        val rng = Random(seed)
        val curated = CurriculumData.getChapter(chapterId).curatedQuestions.shuffled(rng)
        val out = mutableListOf<PracticeQuestion>()
        out.addAll(curated)
        var idx = 0
        while (out.size < count) {
            out.add(generateDynamicQuestion(chapterId, rng, idx++))
        }
        return out.take(count)
    }

    fun generateSpeedQuestion(
        bookId: Int?,
        chapterId: Int?,
        rng: Random = Random.Default,
        track: MathTrack? = null
    ): PracticeQuestion {
        val targetChapter = when {
            chapterId != null -> chapterId
            bookId != null -> CurriculumData.getChaptersForBook(bookId).random(rng).id
            track != null -> CurriculumData.chaptersForTrack(track).random(rng).id
            else -> CurriculumData.chapters.random(rng).id
        }
        return generateDynamicQuestion(targetChapter, rng, rng.nextInt(100000))
    }

    fun generateDynamicQuestion(chapterId: Int, rng: Random = Random.Default, seq: Int = 0): PracticeQuestion {
        val qid = "dyn_${chapterId}_${seq}_${rng.nextInt(9999)}"
        return when (chapterId) {
            1 -> { // BODMAS
                val a = rng.nextInt(2, 9)
                val b = rng.nextInt(2, 7)
                val c = rng.nextInt(2, 6)
                val prod = a * b
                val ans = (prod / b) * c - a
                val (opts, ci) = makeIntOptions(ans, listOf(a, -a, b, 2), rng)
                PracticeQuestion(qid, 1, "Compute: $prod ÷ $b × $c - $a", opts, ci, "Left-to-right: $prod ÷ $b = $a; $a × $c = ${a * c}; ${a * c} - $a = $ans.")
            }
            2 -> { // HCF/LCM
                val g = listOf(4, 6, 8, 9, 12).random(rng)
                val m1 = listOf(2, 3, 5).random(rng)
                val m2 = listOf(5, 7, 11).first { gcd(m1, it) == 1 }
                val a = g * m1
                val b = g * m2
                val lcm = g * m1 * m2
                val (opts, ci) = makeIntOptions(lcm, listOf(g, -g, g * 2, a), rng)
                PracticeQuestion(qid, 2, "Find LCM($a, $b):", opts, ci, "HCF($a, $b) = $g, so LCM = ($a × $b) / $g = $lcm.")
            }
            3 -> { // Average / Percentage
                val p = listOf(10, 20, 25, 30).random(rng)
                val net = -(p * p) / 100
                val (opts, ci) = makeOptions("$net%", listOf("0%", "+${-net}%", "-${p}%", "-${-net * 2}%"), rng)
                PracticeQuestion(qid, 3, "A value rises $p% then drops $p%. Net % change:", opts, ci, "Successive formula: +$p - $p - ($p²/100) = $net%.")
            }
            4 -> { // Powers
                val base = listOf(2, 3, 5).random(rng)
                val e1 = rng.nextInt(3, 7)
                val e2 = rng.nextInt(1, e1)
                val diff = e1 - e2
                var ans = 1
                repeat(diff) { ans *= base }
                val (opts, ci) = makeIntOptions(ans, listOf(base, -base, base * 2, 1), rng)
                PracticeQuestion(qid, 4, "Evaluate $base^$e1 ÷ $base^$e2:", opts, ci, "$base^($e1 - $e2) = $base^$diff = $ans.")
            }
            5 -> { // Logs & |x|
                val base = listOf(2, 3, 5).random(rng)
                val p = rng.nextInt(2, 5)
                var value = 1
                repeat(p) { value *= base }
                val (opts, ci) = makeIntOptions(p, listOf(1, -1, 2, 3), rng)
                PracticeQuestion(qid, 5, "Find log_$base($value):", opts, ci, "Since $base^$p = $value, log_$base($value) = $p.")
            }
            6 -> { // Identities
                val k = rng.nextInt(3, 10)
                val ans = k * k - 2
                val (opts, ci) = makeIntOptions(ans, listOf(2, 4, -2, -4), rng)
                PracticeQuestion(qid, 6, "If x + 1/x = $k, find x² + 1/x²:", opts, ci, "(x + 1/x)² - 2 = ${k * k} - 2 = $ans.")
            }
            7 -> { // Factorization
                val r1 = rng.nextInt(1, 7)
                val r2 = rng.nextInt(r1 + 1, 10)
                val sum = r1 + r2
                val prod = r1 * r2
                val (opts, ci) = makeIntOptions(r2, listOf(1, -1, 2, -2), rng)
                PracticeQuestion(qid, 7, "In x² - ${sum}x + $prod = (x - a)(x - b) with a < b, find b:", opts, ci, "Factors are (x - $r1)(x - $r2), so the larger root b = $r2.")
            }
            8 -> { // Linear Equations
                val m = rng.nextInt(2, 7)
                val x = rng.nextInt(2, 10)
                val b = rng.nextInt(1, 12)
                val rhs = m * x + b
                val (opts, ci) = makeIntOptions(x, listOf(1, -1, 2, -2), rng)
                PracticeQuestion(qid, 8, "Solve for x: ${m}x + $b = $rhs", opts, ci, "${m}x = ${rhs - b} => x = $x.")
            }
            9 -> { // Quadratics
                val r1 = rng.nextInt(1, 6)
                val r2 = rng.nextInt(1, 7)
                val b = -(r1 + r2)
                val c = r1 * r2
                val ans = r1 * r1 + r2 * r2
                val (opts, ci) = makeIntOptions(ans, listOf(2, -2, 4, r1 * r2), rng)
                PracticeQuestion(qid, 9, "For x² - ${-b}x + $c = 0, find α² + β²:", opts, ci, "(α+β)² - 2αβ = ${(-b) * (-b)} - ${2 * c} = $ans.")
            }
            10 -> { // Remainder Theorem
                val a = rng.nextInt(1, 4)
                val k = rng.nextInt(1, 6)
                val c = rng.nextInt(1, 9)
                val ans = a * a * a - k * a + c
                val (opts, ci) = makeIntOptions(ans, listOf(2, -2, 3, -1), rng)
                PracticeQuestion(qid, 10, "Remainder when x³ - ${k}x + $c is divided by (x - $a):", opts, ci, "P($a) = ${a * a * a} - ${k * a} + $c = $ans.")
            }
            11 -> { // AP/GP
                val a = rng.nextInt(2, 9)
                val d = rng.nextInt(2, 6)
                val n = rng.nextInt(5, 11)
                val ans = a + (n - 1) * d
                val (opts, ci) = makeIntOptions(ans, listOf(d, -d, 2, -2), rng)
                PracticeQuestion(qid, 11, "In an AP with a = $a and d = $d, find the ${n}th term:", opts, ci, "a_$n = $a + (${n - 1})×$d = $ans.")
            }
            12 -> { // Angles
                val ang = rng.nextInt(20, 75)
                val comp = 90 - ang
                val (opts, ci) = makeOptions("${comp}°", listOf("${180 - ang}°", "${comp + 10}°", "${comp - 10}°"), rng)
                PracticeQuestion(qid, 12, "Find the complement of ${ang}°:", opts, ci, "Complementary angles sum to 90°: 90° - ${ang}° = ${comp}°.")
            }
            13 -> { // Triangles & Pythagoras
                val triples = listOf(Triple(3, 4, 5), Triple(5, 12, 13), Triple(6, 8, 10), Triple(8, 15, 17), Triple(9, 12, 15))
                val (a, b, c) = triples.random(rng)
                val (opts, ci) = makeIntOptions(c, listOf(1, -1, 2, 3), rng)
                PracticeQuestion(qid, 13, "Right triangle has legs $a and $b. Find hypotenuse:", opts, ci, "√($a² + $b²) = √(${a * a + b * b}) = $c.")
            }
            14 -> { // Polygons
                val n = rng.nextInt(5, 12)
                val diag = n * (n - 3) / 2
                val (opts, ci) = makeIntOptions(diag, listOf(n, -n / 2, 3, -2), rng)
                PracticeQuestion(qid, 14, "Number of diagonals in a convex $n-gon:", opts, ci, "n(n - 3)/2 = $n × ${n - 3} / 2 = $diag.")
            }
            15 -> { // Circles
                val ang = rng.nextInt(25, 80)
                val central = 2 * ang
                val (opts, ci) = makeOptions("${central}°", listOf("${ang}°", "${180 - ang}°", "${central + 10}°"), rng)
                PracticeQuestion(qid, 15, "An inscribed angle subtends an arc with angle ${ang}°. Find the central angle:", opts, ci, "Central angle = 2 × Inscribed angle = 2 × ${ang}° = ${central}°.")
            }
            16 -> { // Coordinate Distance / Midpoint
                val x1 = rng.nextInt(-4, 5)
                val y1 = rng.nextInt(-4, 5)
                val triples = listOf(Triple(3, 4, 5), Triple(6, 8, 10), Triple(5, 12, 13))
                val (dx, dy, d) = triples.random(rng)
                val (opts, ci) = makeIntOptions(d, listOf(1, -1, 2, 3), rng)
                PracticeQuestion(qid, 16, "Distance between ($x1, $y1) and (${x1 + dx}, ${y1 + dy}):", opts, ci, "√($dx² + $dy²) = $d.")
            }
            17 -> { // Straight Lines
                val m = rng.nextInt(2, 8)
                val c = rng.nextInt(1, 10)
                val x = rng.nextInt(1, 6)
                val y = m * x + c
                val (opts, ci) = makeIntOptions(y, listOf(m, -m, 2, -2), rng)
                PracticeQuestion(qid, 17, "On line y = ${m}x + $c, find y when x = $x:", opts, ci, "y = $m($x) + $c = $y.")
            }
            18 -> { // Circles Equation
                val h = rng.nextInt(1, 6)
                val k = rng.nextInt(1, 6)
                val r = rng.nextInt(2, 9)
                val (opts, ci) = makeIntOptions(r, listOf(1, -1, r, 2), rng)
                PracticeQuestion(qid, 18, "Radius of circle (x - $h)² + (y + $k)² = ${r * r}:", opts, ci, "r² = ${r * r} => r = $r.")
            }
            19 -> { // Trig Ratios
                val items = listOf(
                    Triple("sin(30°) + cos(60°)", "1", "1/2 + 1/2 = 1"),
                    Triple("tan(45°) + sin(90°)", "2", "1 + 1 = 2"),
                    Triple("cos(0°) + sin(30°)", "3/2", "1 + 1/2 = 3/2"),
                    Triple("sec²(45°) - tan²(45°)", "1", "sec²θ - tan²θ = 1 always")
                )
                val (expr, ans, exp) = items.random(rng)
                val (opts, ci) = makeOptions(ans, listOf("0", "1/2", "2", "√3"), rng)
                PracticeQuestion(qid, 19, "Evaluate $expr:", opts, ci, exp)
            }
            20 -> { // Trig Max Value
                val triples = listOf(Triple(3, 4, 5), Triple(5, 12, 13), Triple(6, 8, 10), Triple(8, 15, 17))
                val (a, b, c) = triples.random(rng)
                val (opts, ci) = makeIntOptions(c, listOf(a + b - c, 1, -1, 2), rng)
                PracticeQuestion(qid, 20, "Maximum value of $a sin(x) + $b cos(x):", opts, ci, "Max = √($a² + $b²) = $c.")
            }
            21 -> { // 2D Mensuration
                val r = rng.nextInt(2, 9)
                val area = r * r
                val (opts, ci) = makeOptions("${area}π", listOf("${2 * r}π", "${area + r}π", "${area * 2}π"), rng)
                PracticeQuestion(qid, 21, "Area of a circle with radius $r:", opts, ci, "Area = πr² = ${area}π.")
            }
            22 -> { // 3D Mensuration
                val a = rng.nextInt(2, 7)
                val vol = a * a * a
                val (opts, ci) = makeIntOptions(vol, listOf(a * a, -a * a, 6 * a * a, 8), rng)
                PracticeQuestion(qid, 22, "Volume of a cube with edge $a cm:", opts, ci, "V = a³ = $a³ = $vol cm³.")
            }
            23 -> { // Statistics
                val n = listOf(5, 7, 11).random(rng)
                val v = (n * n - 1) / 12
                val (opts, ci) = makeIntOptions(v, listOf(1, -1, 2, 3), rng)
                PracticeQuestion(qid, 23, "Variance of {1, 2, ..., $n}:", opts, ci, "Var(1..n) = (n² - 1)/12 = (${n * n - 1})/12 = $v.")
            }
            24 -> { // Combinatorics
                val n = rng.nextInt(5, 9)
                val c2 = n * (n - 1) / 2
                val (opts, ci) = makeIntOptions(c2, listOf(n, -n / 2, 2, -2), rng)
                PracticeQuestion(qid, 24, "Evaluate C($n, 2):", opts, ci, "$n × ${n - 1} / 2 = $c2.")
            }
            101 -> { // ISI Sets
                val n = rng.nextInt(3, 7)
                val ans = 1 shl n
                val (opts, ci) = makeIntOptions(ans, listOf(-2, -1, ans / 2, n * n), rng)
                PracticeQuestion(qid, 101, "If |A| = $n, number of subsets in P(A) is:", opts, ci, "|P(A)| = 2^$n = $ans.")
            }
            102 -> { // ISI Real Numbers (Floor)
                val k = rng.nextInt(2, 9)
                val ans = 2 * k + 1
                val (opts, ci) = makeIntOptions(ans, listOf(-1, 1, 2, -2), rng)
                PracticeQuestion(qid, 102, "For x = $k.6, evaluate ⌊x⌋ + ⌊x + 1/2⌋:", opts, ci, "By Hermite's identity, ⌊2x⌋ = ⌊${2 * k + 1}.2⌋ = $ans.")
            }
            103 -> { // ISI Induction (Sum of cubes)
                val n = rng.nextInt(3, 7)
                val s = n * (n + 1) / 2
                val ans = s * s
                val (opts, ci) = makeIntOptions(ans, listOf(s, -s, 10, -10), rng)
                PracticeQuestion(qid, 103, "Sum of cubes 1³ + 2³ + ... + $n³ equals:", opts, ci, "[$n(${n + 1})/2]² = $s² = $ans.")
            }
            104 -> { // ISI Functions (Total maps)
                val m = rng.nextInt(2, 5)
                val n = rng.nextInt(2, 4)
                var ans = 1
                repeat(m) { ans *= n }
                val (opts, ci) = makeIntOptions(ans, listOf(m * n, -2, 4, n * n), rng)
                PracticeQuestion(qid, 104, "Total functions from a $m-element set to a $n-element set:", opts, ci, "|B|^|A| = $n^$m = $ans.")
            }
            105 -> { // ISI Logarithms
                val k = rng.nextInt(2, 6)
                val v = 1 shl k
                val (opts, ci) = makeIntOptions(k, listOf(1, -1, 2, k), rng)
                PracticeQuestion(qid, 105, "Evaluate log_2(3) · log_3(5) · log_5($v):", opts, ci, "Base-change telescopes to log_2($v) = $k.")
            }
            106 -> { // ISI Quadratics
                val r1 = rng.nextInt(2, 7)
                val r2 = rng.nextInt(2, 7)
                val sumSq = r1 * r1 + r2 * r2
                val (opts, ci) = makeIntOptions(sumSq, listOf(2 * r1 * r2, -2, 4, -4), rng)
                PracticeQuestion(qid, 106, "If roots of x² - ${r1 + r2}x + ${r1 * r2} = 0 are α, β, find α² + β²:", opts, ci, "(α+β)² - 2αβ = ${(r1 + r2) * (r1 + r2)} - ${2 * r1 * r2} = $sumSq.")
            }
            107 -> { // ISI Polynomials
                val a = rng.nextInt(6, 15)
                val b = rng.nextInt(1, 5)
                val diff = a - b
                val (opts, ci) = makeIntOptions(diff, listOf(1, -1, 2, a), rng)
                PracticeQuestion(qid, 107, "For any P ∈ Z[x], P($a) - P($b) is ALWAYS divisible by:", opts, ci, "a - b = $a - $b = $diff always divides P(a) - P(b).")
            }
            108 -> { // ISI Progressions (Telescoping)
                val n = listOf(15, 24, 35, 48, 63, 80, 99).random(rng)
                val root = kotlin.math.sqrt((n + 1).toDouble()).toInt()
                val ans = root - 1
                val (opts, ci) = makeIntOptions(ans, listOf(1, -1, 2, root), rng)
                PracticeQuestion(qid, 108, "Evaluate Σ_{k=1}^{$n} 1 / (√(k+1) + √k):", opts, ci, "Telescopes to √(${n + 1}) - √1 = $root - 1 = $ans.")
            }
            109 -> { // ISI Inequalities (AM-GM)
                val k = rng.nextInt(2, 7)
                val ans = 2 * k
                val (opts, ci) = makeIntOptions(ans, listOf(-2, 2, k, -1), rng)
                PracticeQuestion(qid, 109, "Minimum value of x + ${k * k}/x for x > 0 is:", opts, ci, "By AM ≥ GM: x + ${k * k}/x ≥ 2√(${k * k}) = $ans.")
            }
            110 -> { // ISI Binomial Theorem
                val n = rng.nextInt(4, 8)
                val ans = n * (1 shl (n - 1))
                val (opts, ci) = makeIntOptions(ans, listOf(1 shl n, -n, n, ans / 2), rng)
                PracticeQuestion(qid, 110, "Sum Σ_{k=0}^{$n} k · C($n, k) equals:", opts, ci, "Identity: n · 2^(n-1) = $n × 2^${n - 1} = $ans.")
            }
            111 -> { // ISI P&C (Stars & Bars)
                val n = rng.nextInt(6, 12)
                val ans = (n - 1) * (n - 2) / 2
                val (opts, ci) = makeIntOptions(ans, listOf(n, -n / 2, 3, -3), rng)
                PracticeQuestion(qid, 111, "Positive integer solutions to x + y + z = $n:", opts, ci, "C($n - 1, 3 - 1) = C(${n - 1}, 2) = $ans.")
            }
            112 -> { // ISI Recurrences
                val n = rng.nextInt(4, 8)
                val ans = (1 shl n) - 1
                val (opts, ci) = makeIntOptions(ans, listOf(1, -1, 2, -(1 shl (n - 1))), rng)
                PracticeQuestion(qid, 112, "If a_0 = 0 and a_n = 2a_{n-1} + 1, find a_$n:", opts, ci, "Closed form a_n = 2^n - 1 => 2^$n - 1 = $ans.")
            }
            113 -> { // ISI Probability
                val n = rng.nextInt(5, 50)
                val (opts, ci) = makeOptions("1", listOf("1/$n", "$n", "1/2"), rng)
                PracticeQuestion(qid, 113, "Expected fixed points in a uniformly random permutation of $n items:", opts, ci, "By Linearity of Expectation: $n × (1/$n) = 1.")
            }
            114 -> { // ISI Number Theory (Legendre trailing zeros)
                val n = listOf(25, 50, 75, 100, 125).random(rng)
                val ans = n / 5 + n / 25 + n / 125
                val (opts, ci) = makeIntOptions(ans, listOf(1, -1, 2, -2), rng)
                PracticeQuestion(qid, 114, "Number of trailing zeros in $n! is:", opts, ci, "v_5($n!) = ⌊$n/5⌋ + ⌊$n/25⌋ + ⌊$n/125⌋ = $ans.")
            }
            115 -> { // ISI Trig Identities
                val a = listOf(3, 5, 6, 8).random(rng)
                val b = when (a) { 3 -> 4; 5 -> 12; 6 -> 8; else -> 15 }
                val r = kotlin.math.sqrt((a * a + b * b).toDouble()).toInt()
                val c = rng.nextInt(1, 6)
                val ans = r + c
                val (opts, ci) = makeIntOptions(ans, listOf(a + b + c - ans, -c, 2, -2), rng)
                PracticeQuestion(qid, 115, "Maximum value of ${a}sin x + ${b}cos x + $c is:", opts, ci, "Max = √($a² + $b²) + $c = $r + $c = $ans.")
            }
            116, 117 -> { // ISI Trig Eq & Inverse Trig
                val n = rng.nextInt(2, 6)
                val ans = 2 * n
                val (opts, ci) = makeIntOptions(ans, listOf(-1, 1, 2, -2), rng)
                PracticeQuestion(qid, chapterId, "Number of solutions of sin(${n}x) = 1/2 in [0, 2π):", opts, ci, "sin θ = 1/2 has 2 solutions per period, so $n periods give $ans solutions.")
            }
            118 -> { // ISI Properties of Triangles
                val a = listOf(3, 5, 6, 8).random(rng)
                val b = when (a) { 3 -> 4; 5 -> 12; 6 -> 8; else -> 15 }
                val c = kotlin.math.sqrt((a * a + b * b).toDouble()).toInt()
                val r = (a + b - c) / 2
                val (opts, ci) = makeIntOptions(r, listOf(1, -1, 2, c / 2 - r), rng)
                PracticeQuestion(qid, 118, "Inradius r of right triangle with sides $a, $b, $c is:", opts, ci, "r = (a + b - c)/2 = ($a + $b - $c)/2 = $r.")
            }
            119 -> { // ISI Complex Numbers
                val a = listOf(3, 5, 6, 8).random(rng)
                val b = when (a) { 3 -> 4; 5 -> 12; 6 -> 8; else -> 15 }
                val r = kotlin.math.sqrt((a * a + b * b).toDouble()).toInt()
                val (opts, ci) = makeIntOptions(r, listOf(1, -1, 2, a + b - r), rng)
                PracticeQuestion(qid, 119, "Modulus |z| of complex number z = $a + ${b}i is:", opts, ci, "|z| = √($a² + $b²) = $r.")
            }
            120, 121 -> { // ISI Plane Geometry & Mensuration
                val k = rng.nextInt(2, 5)
                val ans = k * k * k
                val (opts, ci) = makeIntOptions(ans, listOf(k * k - ans, k - ans, 2, -2), rng)
                PracticeQuestion(qid, chapterId, "If all edges of a solid are scaled by factor $k, its volume multiplies by:", opts, ci, "Volume scales by k³ = $k³ = $ans.")
            }
            122, 123 -> { // ISI Coordinate & Straight Lines
                val k = rng.nextInt(1, 6)
                val ans = 3 * k
                val (opts, ci) = makeIntOptions(ans, listOf(1, -1, 2, 5 * k - ans), rng)
                PracticeQuestion(qid, chapterId, "Distance between parallel lines 3x + 4y = 0 and 3x + 4y = ${15 * k}:", opts, ci, "|${15 * k} - 0| / √(3²+4²) = ${15 * k}/5 = $ans.")
            }
            124 -> { // ISI Circle
                val r = rng.nextInt(2, 6)
                val x = r + 2
                val s1 = x * x - r * r
                val (opts, ci) = makeOptions("√$s1", listOf("√${s1 + 2}", "${x - r}", "√${x * x + r * r}"), rng)
                PracticeQuestion(qid, 124, "Length of tangent from ($x, 0) to circle x² + y² = ${r * r}:", opts, ci, "√S1 = √($x² + 0² - ${r * r}) = √$s1.")
            }
            125, 126, 127 -> { // ISI Conics
                val a = rng.nextInt(2, 9)
                val lr = 4 * a
                val (opts, ci) = makeIntOptions(lr, listOf(-a, a, 2 * a, -2), rng)
                PracticeQuestion(qid, chapterId, "Length of latus rectum of parabola y² = ${lr}x is:", opts, ci, "For y² = 4ax, latus rectum = 4a = $lr.")
            }
            128 -> { // ISI Determinants
                val d = rng.nextInt(2, 7)
                val k = rng.nextInt(2, 4)
                val ans = k * k * k * d
                val (opts, ci) = makeIntOptions(ans, listOf(k * d - ans, k * k * d - ans, 4, -4), rng)
                PracticeQuestion(qid, 128, "If A is a 3×3 matrix with |A| = $d, find |${k}A|:", opts, ci, "|kA| = k³|A| = $k³ × $d = $ans.")
            }
            129 -> { // ISI Matrices
                val a = rng.nextInt(1, 9)
                val d = rng.nextInt(1, 9)
                val tr = a + d
                val (opts, ci) = makeIntOptions(tr, listOf(1, -1, 2, a * d - tr), rng)
                PracticeQuestion(qid, 129, "Sum of eigenvalues of matrix [[$a, 3], [2, $d]] is:", opts, ci, "Sum of eigenvalues = trace = $a + $d = $tr.")
            }
            130, 131 -> { // ISI Sequences & Limits
                val a = rng.nextInt(2, 7)
                val b = rng.nextInt(2, 6)
                val prod = a * b
                val (opts, ci) = makeOptions("e^$prod", listOf("e^${a + b}", "e^$a", "$prod"), rng)
                PracticeQuestion(qid, chapterId, "Evaluate lim_{x→0} (1 + ${a}x)^($b/x):", opts, ci, "1^∞ form: exp(lim ($b/x)(${a}x)) = e^$prod.")
            }
            132, 133, 134 -> { // ISI Differentiation & Extrema
                val b = rng.nextInt(2, 7) * 2
                val c = rng.nextInt(1, 10)
                val minVal = c - (b / 2) * (b / 2)
                val (opts, ci) = makeIntOptions(minVal, listOf(1, -1, 2, b / 2), rng)
                PracticeQuestion(qid, chapterId, "Minimum value of f(x) = x² - ${b}x + $c for x ∈ R is:", opts, ci, "f'(x) = 2x - $b = 0 at x = ${b / 2} => min = $minVal.")
            }
            135, 136 -> { // ISI Integration
                val b = rng.nextInt(2, 10) * 2
                val ans = b / 2
                val (opts, ci) = makeIntOptions(ans, listOf(1, -1, b - ans, 2), rng)
                PracticeQuestion(qid, chapterId, "By King's Property, ∫_0^$b f(x) / [f(x) + f($b - x)] dx equals:", opts, ci, "2I = ∫_0^$b 1 dx = $b => I = $ans.")
            }
            137 -> { // ISI Differential Equations
                val k = rng.nextInt(2, 6)
                val (opts, ci) = makeOptions("x^$k", listOf("e^(${k}x)", "${k}x", "x^${k - 1}"), rng)
                PracticeQuestion(qid, 137, "Integrating factor of dy/dx + ($k/x)y = x² (x > 0) is:", opts, ci, "IF = exp(∫ $k/x dx) = exp($k ln x) = x^$k.")
            }
            else -> { // 25: Probability
                val red = rng.nextInt(2, 6)
                val blue = rng.nextInt(2, 6)
                val tot = red + blue
                val g = gcd(red, tot)
                val ans = "${red / g}/${tot / g}"
                val (opts, ci) = makeOptions(ans, listOf("${blue}/${tot}", "1/2", "1/$tot", "${red}/${tot + 1}"), rng)
                PracticeQuestion(qid, 25, "A bag has $red red and $blue blue balls. P(drawing red):", opts, ci, "P(Red) = $red / ($red + $blue) = $ans.")
            }
        }
    }
}
