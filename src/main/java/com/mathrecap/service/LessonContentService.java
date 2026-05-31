package com.mathrecap.service;

import com.mathrecap.model.LessonContent;
import com.mathrecap.model.LessonContent.Section;
import com.mathrecap.model.LessonContent.WorkedExample;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class LessonContentService {

    private final List<LessonContent> lessons;

    public LessonContentService() {
        this.lessons = new ArrayList<>();
        initializeLessons();
    }

    public List<LessonContent> getAllLessons() {
        return lessons;
    }

    public Optional<LessonContent> getLessonBySlug(String slug) {
        return lessons.stream()
                .filter(l -> l.getSlug().equals(slug))
                .findFirst();
    }

    public List<String> getChapters() {
        return lessons.stream()
                .map(LessonContent::getChapter)
                .distinct()
                .collect(Collectors.toList());
    }

    public Map<String, List<LessonContent>> getLessonsByChapter() {
        LinkedHashMap<String, List<LessonContent>> map = new LinkedHashMap<>();
        for (LessonContent lesson : lessons) {
            map.computeIfAbsent(lesson.getChapter(), k -> new ArrayList<>()).add(lesson);
        }
        return map;
    }

    private void initializeLessons() {
        initChapterP();
        initChapter1();
        initChapter2();
        initChapter3();
        initChapter4();
        initChapter5();
        initChapter6();
        initChapter7();
        initChapter8();
        initChapter9();
        initChapter10();
        initChapter11();
        initAppendixA();
    }

    // ===== Chapter P: Prerequisites =====
    private void initChapterP() {
        lessons.add(lesson("review-of-real-numbers", "Review of Real Numbers", "P.1",
            "Classify real numbers, use properties of real numbers, and evaluate expressions using order of operations.",
            "Chapter P: Prerequisites", 1,
            sections(
                section("Real Number Classification",
                    "Real numbers include: Natural numbers (1,2,3,...), Whole numbers (0,1,2,...), Integers (...,-2,-1,0,1,2,...), Rational numbers (fractions p/q), and Irrational numbers (non-repeating, non-terminating decimals like pi and sqrt(2)). Every real number is either rational or irrational.",
                    examples(
                        example("Classify each number: -7, 0, 3/4, sqrt(5), 0.333...", steps("Integers: -7, 0", "Rational: -7, 0, 3/4, 0.333... (= 1/3)", "Irrational: sqrt(5)", "All are real numbers"), "-7 and 0 are integers; 3/4 and 0.333... are rational; sqrt(5) is irrational"),
                        example("Is 0.101001000100001... rational or irrational?", steps("Check if it repeats: the pattern grows (1,2,3,4... zeros)", "It never repeats, so it's irrational"), "Irrational (non-repeating, non-terminating)")
                    )),
                section("Properties of Real Numbers",
                    "Commutative: a+b=b+a, ab=ba. Associative: (a+b)+c=a+(b+c). Distributive: a(b+c)=ab+ac. Identity: a+0=a, a*1=a. Inverse: a+(-a)=0, a*(1/a)=1.",
                    examples(
                        example("Identify the property: 3(x+5) = 3x+15", steps("The expression distributes 3 across (x+5)", "This is the Distributive Property"), "Distributive Property"),
                        example("Identify: (2+7)+3 = 2+(7+3)", steps("The grouping of addition changed but not the order", "This is the Associative Property of Addition"), "Associative Property of Addition")
                    )),
                section("Order of Operations and Absolute Value",
                    "PEMDAS: Parentheses, Exponents, Multiplication/Division (left to right), Addition/Subtraction (left to right). Absolute value |a| is the distance from 0 on the number line.",
                    examples(
                        example("Evaluate: 3 + 2 * (8 - 3)^2 / 5", steps("Parentheses: 8-3=5", "Exponents: 5^2=25", "Multiply/Divide: 2*25/5=50/5=10", "Add: 3+10=13"), "13"),
                        example("Evaluate: |3-8| + |2*(-4)|", steps("|3-8| = |-5| = 5", "|2*(-4)| = |-8| = 8", "5 + 8 = 13"), "13")
                    ))
            ),
            takeaways("Every real number is either rational or irrational", "Properties of real numbers justify algebraic manipulations", "PEMDAS determines evaluation order", "Absolute value is always non-negative")
        ));

        lessons.add(lesson("exponents-and-radicals", "Exponents and Radicals", "P.2",
            "Simplify expressions with integer and rational exponents. Rationalize denominators and simplify radical expressions.",
            "Chapter P: Prerequisites", 2,
            sections(
                section("Laws of Exponents",
                    "Product Rule: a^m * a^n = a^(m+n). Quotient Rule: a^m / a^n = a^(m-n). Power Rule: (a^m)^n = a^(mn). Zero Exponent: a^0 = 1. Negative Exponent: a^(-n) = 1/a^n. Power of Product: (ab)^n = a^n * b^n.",
                    examples(
                        example("Simplify: (3x^2y)^3 * (2x)^(-2)", steps("(3x^2y)^3 = 27x^6y^3", "(2x)^(-2) = 1/(4x^2)", "27x^6y^3 / (4x^2) = 27x^4y^3/4"), "27x^4y^3 / 4"),
                        example("Simplify: (x^5 * x^(-2)) / x^4", steps("Numerator: x^(5+(-2)) = x^3", "x^3 / x^4 = x^(3-4) = x^(-1) = 1/x"), "1/x")
                    )),
                section("Simplifying Radicals",
                    "sqrt(a*b) = sqrt(a)*sqrt(b). sqrt(a/b) = sqrt(a)/sqrt(b). To simplify, factor out perfect squares. Like radicals can be combined.",
                    examples(
                        example("Simplify: sqrt(72)", steps("72 = 36 * 2", "sqrt(72) = sqrt(36)*sqrt(2) = 6*sqrt(2)"), "6sqrt(2)"),
                        example("Simplify: 3*sqrt(50) - 2*sqrt(18)", steps("sqrt(50) = 5*sqrt(2), so 3*5*sqrt(2) = 15*sqrt(2)", "sqrt(18) = 3*sqrt(2), so 2*3*sqrt(2) = 6*sqrt(2)", "15*sqrt(2) - 6*sqrt(2) = 9*sqrt(2)"), "9sqrt(2)")
                    )),
                section("Rational Exponents and Rationalizing",
                    "a^(1/n) = nth root of a. a^(m/n) = (nth root of a)^m. To rationalize a denominator, multiply by the conjugate or appropriate radical.",
                    examples(
                        example("Simplify: 8^(2/3)", steps("8^(1/3) = cube root of 8 = 2", "8^(2/3) = 2^2 = 4"), "4"),
                        example("Rationalize: 5 / (sqrt(3) - 1)", steps("Multiply by conjugate: 5(sqrt(3)+1) / ((sqrt(3)-1)(sqrt(3)+1))", "Denominator: 3-1=2", "5(sqrt(3)+1)/2"), "5(sqrt(3)+1) / 2")
                    ))
            ),
            takeaways("Negative exponents mean reciprocals: a^(-n) = 1/a^n", "Fractional exponents are radicals: a^(1/n) = nth root of a", "Simplify radicals by factoring out perfect squares/cubes", "Rationalize by multiplying by the conjugate")
        ));

        lessons.add(lesson("polynomials-and-factoring", "Polynomials and Factoring", "P.3",
            "Perform operations on polynomials and factor using GCF, grouping, special products, and advanced techniques.",
            "Chapter P: Prerequisites", 3,
            sections(
                section("Polynomial Operations",
                    "Add/subtract by combining like terms. Multiply using distributive property (FOIL for binomials). Special products: (a+b)^2=a^2+2ab+b^2, (a-b)^2=a^2-2ab+b^2, (a+b)(a-b)=a^2-b^2.",
                    examples(
                        example("Expand: (3x-2)(2x^2+x-4)", steps("3x(2x^2+x-4) = 6x^3+3x^2-12x", "-2(2x^2+x-4) = -4x^2-2x+8", "Combine: 6x^3-x^2-14x+8"), "6x^3 - x^2 - 14x + 8"),
                        example("Expand: (2x+3)^2", steps("Use (a+b)^2 = a^2+2ab+b^2", "a=2x, b=3", "4x^2 + 12x + 9"), "4x^2 + 12x + 9")
                    )),
                section("Factoring Techniques",
                    "Always start with GCF. Then try: difference of squares (a^2-b^2), perfect square trinomials, trinomial factoring (ac method), grouping, sum/difference of cubes.",
                    examples(
                        example("Factor completely: 2x^3 - 8x", steps("GCF = 2x: 2x(x^2-4)", "Difference of squares: 2x(x+2)(x-2)"), "2x(x+2)(x-2)"),
                        example("Factor: 6x^2 + 7x - 3", steps("ac = 6*(-3) = -18", "Find factors of -18 that add to 7: 9 and -2", "Rewrite: 6x^2+9x-2x-3", "Group: 3x(2x+3)-1(2x+3)", "Factor: (3x-1)(2x+3)"), "(3x-1)(2x+3)"),
                        example("Factor: x^3 + 27", steps("Sum of cubes: a^3+b^3 = (a+b)(a^2-ab+b^2)", "a=x, b=3", "(x+3)(x^2-3x+9)"), "(x+3)(x^2-3x+9)")
                    )),
                section("Special Factoring Patterns",
                    "Difference of cubes: a^3-b^3=(a-b)(a^2+ab+b^2). Factor by grouping for 4-term polynomials. Recognize disguised patterns like x^4-1=(x^2+1)(x+1)(x-1).",
                    examples(
                        example("Factor: x^4 - 16", steps("Difference of squares: (x^2+4)(x^2-4)", "Factor again: (x^2+4)(x+2)(x-2)", "x^2+4 cannot be factored over reals"), "(x^2+4)(x+2)(x-2)"),
                        example("Factor by grouping: x^3 - 2x^2 + 3x - 6", steps("Group: (x^3-2x^2)+(3x-6)", "Factor each: x^2(x-2)+3(x-2)", "Common factor: (x^2+3)(x-2)"), "(x^2+3)(x-2)")
                    ))
            ),
            takeaways("Always factor out GCF first", "Difference of squares: a^2-b^2=(a+b)(a-b)", "Sum/difference of cubes have specific patterns", "Factor by grouping works for 4-term polynomials", "Check by multiplying factors back together")
        ));
    }

    // ===== Chapter 1: Equations, Inequalities, and Mathematical Modeling =====
    private void initChapter1() {
        lessons.add(lesson("linear-equations", "Linear Equations", "1.1",
            "Solve linear equations including those with fractions, decimals, and absolute values. Apply to real-world modeling.",
            "Chapter 1: Equations, Inequalities, and Mathematical Modeling", 4,
            sections(
                section("Solving Linear Equations",
                    "A linear equation has the form ax+b=c. Strategy: simplify both sides, collect variable terms on one side, constant terms on the other, then divide.",
                    examples(
                        example("Solve: 3(2x+1) = 4(x-2) + 15", steps("Distribute: 6x+3 = 4x-8+15", "Simplify right: 6x+3 = 4x+7", "Subtract 4x: 2x+3=7", "Subtract 3: 2x=4", "x=2"), "x = 2"),
                        example("Solve: (x+3)/4 - (x-1)/3 = 1", steps("LCD = 12. Multiply through: 3(x+3)-4(x-1)=12", "3x+9-4x+4=12", "-x+13=12", "-x=-1, x=1"), "x = 1")
                    )),
                section("Absolute Value Equations",
                    "|ax+b| = c means ax+b = c OR ax+b = -c (when c >= 0). If c < 0, no solution.",
                    examples(
                        example("Solve: |2x-5| = 7", steps("Case 1: 2x-5=7 -> 2x=12 -> x=6", "Case 2: 2x-5=-7 -> 2x=-2 -> x=-1"), "x = 6 or x = -1"),
                        example("Solve: |3x+1| = -4", steps("Absolute value cannot equal a negative number"), "No solution")
                    )),
                section("Literal Equations and Applications",
                    "Solve formulas for a specified variable. Apply linear equations to distance, mixture, and work problems.",
                    examples(
                        example("Solve for h: A = (1/2)bh", steps("Multiply both sides by 2: 2A = bh", "Divide by b: h = 2A/b"), "h = 2A/b"),
                        example("A train travels 240 miles. If it went 20 mph faster, the trip would take 1 hour less. Find the speed.", steps("Let s = speed. Time = 240/s", "Faster: 240/(s+20) = 240/s - 1", "Multiply by s(s+20): 240s = 240(s+20) - s(s+20)", "240s = 240s+4800-s^2-20s", "s^2+20s-4800=0", "(s+80)(s-60)=0, s=60"), "60 mph")
                    ))
            ),
            takeaways("Clear fractions by multiplying by LCD", "Absolute value equations split into two cases", "Check solutions in the original equation", "Word problems: define variable, write equation, solve, verify")
        ));

        lessons.add(lesson("quadratic-equations", "Quadratic Equations", "1.2",
            "Solve quadratic equations by factoring, square roots, completing the square, and the quadratic formula. Analyze the discriminant.",
            "Chapter 1: Equations, Inequalities, and Mathematical Modeling", 5,
            sections(
                section("Solving by Factoring",
                    "Set equation to zero, factor, apply zero-product property. Works best when roots are rational.",
                    examples(
                        example("Solve: x^2 - 7x + 12 = 0", steps("Factor: (x-3)(x-4)=0", "x-3=0 or x-4=0", "x=3 or x=4"), "x = 3 or x = 4"),
                        example("Solve: 6x^2 + x - 2 = 0", steps("Factor: (2x-1)(3x+2)=0", "2x-1=0 -> x=1/2", "3x+2=0 -> x=-2/3"), "x = 1/2 or x = -2/3")
                    )),
                section("Completing the Square",
                    "Rewrite ax^2+bx+c=0 as a(x-h)^2=k. Take half of b, square it, add to both sides.",
                    examples(
                        example("Solve by completing the square: x^2 + 6x - 7 = 0", steps("Move constant: x^2+6x = 7", "Half of 6 is 3, square it: 9", "Add 9 to both sides: x^2+6x+9 = 16", "(x+3)^2 = 16", "x+3 = +/-4", "x = 1 or x = -7"), "x = 1 or x = -7"),
                        example("Solve: 2x^2 - 12x + 7 = 0", steps("Divide by 2: x^2-6x+7/2=0", "x^2-6x = -7/2", "Add 9: x^2-6x+9 = -7/2+9 = 11/2", "(x-3)^2 = 11/2", "x = 3 +/- sqrt(11/2)"), "x = 3 +/- sqrt(22)/2")
                    )),
                section("The Quadratic Formula and Discriminant",
                    "x = (-b +/- sqrt(b^2-4ac)) / (2a). The discriminant D=b^2-4ac determines: D>0 two real solutions, D=0 one repeated solution, D<0 no real solutions.",
                    examples(
                        example("Solve: 3x^2 + 5x - 2 = 0", steps("a=3, b=5, c=-2", "D = 25-4(3)(-2) = 25+24 = 49", "x = (-5+/-7)/6", "x = 2/6=1/3 or x=-12/6=-2"), "x = 1/3 or x = -2"),
                        example("Determine the nature of roots: x^2 - 4x + 5 = 0", steps("D = 16-4(1)(5) = 16-20 = -4", "D < 0: no real solutions"), "No real solutions (two complex roots)")
                    )),
                section("Applications of Quadratics",
                    "Projectile motion: h(t)=-16t^2+v0*t+h0. Area problems, Pythagorean theorem applications.",
                    examples(
                        example("A ball is thrown upward at 48 ft/s from 64 ft. When does it hit the ground?", steps("h(t) = -16t^2+48t+64 = 0", "Divide by -16: t^2-3t-4=0", "(t-4)(t+1)=0", "t=4 (reject t=-1)"), "4 seconds")
                    ))
            ),
            takeaways("Try factoring first - it's fastest", "Completing the square always works and reveals vertex form", "Quadratic formula is universal", "Discriminant tells you the number and type of solutions", "Always check for extraneous solutions")
        ));

        lessons.add(lesson("inequalities", "Inequalities", "1.3",
            "Solve linear, compound, absolute value, and quadratic inequalities. Express solutions in interval notation.",
            "Chapter 1: Equations, Inequalities, and Mathematical Modeling", 6,
            sections(
                section("Linear Inequalities",
                    "Solve like equations but FLIP the inequality sign when multiplying or dividing by a negative number. Express in interval notation.",
                    examples(
                        example("Solve: -3x + 7 > 16", steps("Subtract 7: -3x > 9", "Divide by -3 (FLIP): x < -3"), "(-inf, -3)"),
                        example("Solve: 2(x-1) <= 5x + 4", steps("2x-2 <= 5x+4", "-3x <= 6", "x >= -2"), "[-2, inf)")
                    )),
                section("Compound Inequalities",
                    "AND: both conditions must hold (intersection). OR: at least one holds (union). Three-part inequalities: a < x < b.",
                    examples(
                        example("Solve: -1 < 2x+3 <= 9", steps("Subtract 3 from all parts: -4 < 2x <= 6", "Divide by 2: -2 < x <= 3"), "(-2, 3]"),
                        example("Solve: 3x-1 < 5 OR 2x+3 > 11", steps("First: 3x<6, x<2", "Second: 2x>8, x>4", "Union: x<2 or x>4"), "(-inf, 2) U (4, inf)")
                    )),
                section("Absolute Value Inequalities",
                    "|x| < a means -a < x < a (AND). |x| > a means x < -a OR x > a.",
                    examples(
                        example("Solve: |2x-3| < 7", steps("-7 < 2x-3 < 7", "Add 3: -4 < 2x < 10", "Divide by 2: -2 < x < 5"), "(-2, 5)"),
                        example("Solve: |x+4| >= 6", steps("x+4 >= 6 OR x+4 <= -6", "x >= 2 OR x <= -10"), "(-inf, -10] U [2, inf)")
                    )),
                section("Quadratic Inequalities",
                    "Solve the related equation to find critical points. Test intervals between critical points to determine sign.",
                    examples(
                        example("Solve: x^2 - 5x + 6 > 0", steps("Factor: (x-2)(x-3) > 0", "Critical points: x=2, x=3", "Test intervals: x<2: (+)(+)>0 YES, 2<x<3: (+)(-)>0 NO, x>3: (+)(+)>0 YES"), "(-inf, 2) U (3, inf)"),
                        example("Solve: x^2 + 2x - 8 <= 0", steps("Factor: (x+4)(x-2) <= 0", "Critical points: x=-4, x=2", "Negative between roots"), "[-4, 2]")
                    ))
            ),
            takeaways("Flip inequality when multiplying/dividing by negative", "< and > use open intervals ( ); <= and >= use closed [ ]", "|x|<a is an AND (between); |x|>a is an OR (outside)", "For quadratic inequalities, find zeros then test intervals")
        ));
    }

    // ===== Chapter 2: Functions and Their Graphs =====
    private void initChapter2() {
        lessons.add(lesson("functions-and-graphs", "Introduction to Functions", "2.1",
            "Understand function definition, notation, domain, range, piecewise functions, and the difference quotient.",
            "Chapter 2: Functions and Their Graphs", 7,
            sections(
                section("Function Definition and Notation",
                    "A function f assigns exactly one output f(x) to each input x in its domain. Vertical line test: if any vertical line crosses a graph more than once, it's not a function.",
                    examples(
                        example("If f(x) = 3x^2 - 2x + 1, find f(-2)", steps("f(-2) = 3(-2)^2 - 2(-2) + 1", "= 3(4) + 4 + 1", "= 12 + 4 + 1 = 17"), "f(-2) = 17"),
                        example("Does y^2 = x define y as a function of x?", steps("Solve for y: y = +/-sqrt(x)", "For x=4: y=2 or y=-2 (two outputs)", "Fails vertical line test"), "No, it is not a function")
                    )),
                section("Domain and Range",
                    "Domain: set of all valid inputs. Restrictions: denominators != 0, radicands >= 0 (even roots), logarithm arguments > 0. Range: set of all outputs.",
                    examples(
                        example("Find the domain of f(x) = sqrt(3x-6)", steps("Radicand must be >= 0: 3x-6 >= 0", "3x >= 6", "x >= 2"), "Domain: [2, inf)"),
                        example("Find the domain of g(x) = (x+1)/(x^2-4)", steps("Denominator != 0: x^2-4 != 0", "(x-2)(x+2) != 0", "x != 2 and x != -2"), "Domain: all reals except x=2 and x=-2")
                    )),
                section("Piecewise Functions and Difference Quotient",
                    "Piecewise functions use different formulas on different intervals. The difference quotient [f(x+h)-f(x)]/h measures average rate of change.",
                    examples(
                        example("Evaluate f(x) = {2x+1 if x<0; x^2-1 if x>=0} at x=-3 and x=2", steps("f(-3): use 2x+1 since -3<0: 2(-3)+1=-5", "f(2): use x^2-1 since 2>=0: 4-1=3"), "f(-3)=-5, f(2)=3"),
                        example("Find the difference quotient for f(x)=x^2+3x", steps("f(x+h) = (x+h)^2+3(x+h) = x^2+2xh+h^2+3x+3h", "f(x+h)-f(x) = 2xh+h^2+3h", "[f(x+h)-f(x)]/h = 2x+h+3"), "2x + h + 3")
                    ))
            ),
            takeaways("A function gives exactly one output per input", "Domain restrictions: no zero denominators, no negative even roots", "Difference quotient is the foundation of derivatives in calculus", "Piecewise functions: check which piece applies to the input")
        ));

        lessons.add(lesson("transformations", "Transformations of Functions", "2.2",
            "Apply vertical/horizontal shifts, reflections, stretches, and compressions to parent functions.",
            "Chapter 2: Functions and Their Graphs", 8,
            sections(
                section("Parent Functions Library",
                    "Key parent functions: f(x)=x (linear), f(x)=x^2 (quadratic), f(x)=x^3 (cubic), f(x)=sqrt(x), f(x)=|x|, f(x)=1/x. Know their shapes and key features.",
                    examples(
                        example("Identify the parent function and describe: g(x) = (x-3)^2 + 1", steps("Parent: f(x) = x^2 (parabola)", "Shifted right 3, up 1", "Vertex at (3, 1)"), "Parent: x^2; shifted right 3, up 1")
                    )),
                section("Shifts (Translations)",
                    "Vertical shift: f(x)+k (up if k>0, down if k<0). Horizontal shift: f(x-h) (right if h>0, left if h<0). Note: horizontal shifts are opposite to the sign.",
                    examples(
                        example("Describe transformations: g(x) = sqrt(x+4) - 2", steps("Parent: f(x)=sqrt(x)", "x+4 = x-(-4): shift LEFT 4", "-2: shift DOWN 2"), "Left 4, down 2"),
                        example("Write the equation: |x| shifted right 5, up 3", steps("Start with f(x)=|x|", "Right 5: |x-5|", "Up 3: |x-5|+3"), "g(x) = |x-5| + 3")
                    )),
                section("Reflections and Stretches",
                    "Reflection over x-axis: -f(x). Over y-axis: f(-x). Vertical stretch/compress: a*f(x) (|a|>1 stretch, 0<|a|<1 compress). Horizontal: f(bx).",
                    examples(
                        example("Describe all transformations: g(x) = -2(x+1)^3 - 4", steps("Parent: f(x)=x^3", "x+1: shift left 1", "Multiply by 2: vertical stretch by factor 2", "Negative: reflect over x-axis", "-4: shift down 4"), "Left 1, vertical stretch by 2, reflect x-axis, down 4"),
                        example("If f(x)=x^2, write g(x) that is horizontally compressed by 3 and reflected over y-axis", steps("Horizontal compress by 3: f(3x) = (3x)^2 = 9x^2", "Reflect y-axis: f(-3x) = (-3x)^2 = 9x^2", "Note: for even functions, y-axis reflection has no visible effect"), "g(x) = 9x^2 (or equivalently (3x)^2)")
                    ))
            ),
            takeaways("Inside the function (with x) affects horizontal (opposite direction)", "Outside the function affects vertical (same direction)", "Order of transformations: horizontal then vertical", "Reflections: -f(x) flips over x-axis, f(-x) flips over y-axis")
        ));
    }

    // ===== Chapter 3: Polynomial Functions =====
    private void initChapter3() {
        lessons.add(lesson("polynomial-functions", "Polynomial Functions and Graphs", "3.1",
            "Analyze end behavior, find zeros with multiplicity, determine turning points, and sketch polynomial graphs.",
            "Chapter 3: Polynomial Functions", 9,
            sections(
                section("End Behavior",
                    "Determined by leading term a_n*x^n. Even degree: both ends same direction. Odd degree: ends opposite. Positive leading coefficient: rises right. Negative: falls right.",
                    examples(
                        example("Describe end behavior: f(x) = -3x^5 + 2x^3 - x", steps("Leading term: -3x^5", "Odd degree (5): ends go opposite directions", "Negative coefficient: falls right, rises left"), "As x->+inf, f(x)->-inf; as x->-inf, f(x)->+inf"),
                        example("Describe end behavior: g(x) = 2x^4 - x^2 + 1", steps("Leading term: 2x^4", "Even degree (4): both ends same direction", "Positive coefficient: rises both sides"), "As x->+/-inf, g(x)->+inf")
                    )),
                section("Zeros and Multiplicity",
                    "Zeros are x-values where f(x)=0. Multiplicity is how many times a factor repeats. Odd multiplicity: graph crosses x-axis. Even multiplicity: graph touches and turns.",
                    examples(
                        example("Find zeros and behavior: f(x) = (x-1)^2(x+3)^3", steps("Zeros: x=1 (multiplicity 2), x=-3 (multiplicity 3)", "x=1: even multiplicity -> touches, turns around", "x=-3: odd multiplicity -> crosses through"), "x=1 (touches), x=-3 (crosses)"),
                        example("Find a polynomial with zeros x=-2 (mult 1), x=1 (mult 2), degree 3", steps("f(x) = a(x+2)(x-1)^2", "Degree: 1+2=3. Choose a=1", "f(x) = (x+2)(x-1)^2"), "f(x) = (x+2)(x-1)^2")
                    )),
                section("Turning Points and Graphing Strategy",
                    "A polynomial of degree n has at most n-1 turning points. Use zeros, end behavior, multiplicity, and y-intercept to sketch.",
                    examples(
                        example("Sketch strategy for f(x) = x^3 - 4x", steps("Factor: x(x-2)(x+2)", "Zeros: x=0, 2, -2 (all multiplicity 1, cross)", "End behavior: odd degree, positive -> falls left, rises right", "y-intercept: f(0)=0", "At most 2 turning points"), "Crosses at -2, 0, 2; falls left, rises right; 2 turning points")
                    ))
            ),
            takeaways("Leading term determines end behavior", "Degree n polynomial has at most n zeros and n-1 turning points", "Odd multiplicity: crosses; even multiplicity: touches", "Use all features together to sketch the graph")
        ));

        lessons.add(lesson("dividing-polynomials", "Dividing Polynomials", "3.2",
            "Use long division and synthetic division. Apply the Remainder Theorem, Factor Theorem, and Rational Zeros Theorem.",
            "Chapter 3: Polynomial Functions", 10,
            sections(
                section("Polynomial Long Division",
                    "Divide polynomials like long division with numbers. Dividend = Divisor * Quotient + Remainder.",
                    examples(
                        example("Divide: (2x^3 + 3x^2 - 5x + 1) / (x + 2)", steps("2x^3 / x = 2x^2. Multiply: 2x^2(x+2)=2x^3+4x^2", "Subtract: -x^2-5x+1", "-x^2/x = -x. Multiply: -x(x+2)=-x^2-2x", "Subtract: -3x+1", "-3x/x=-3. Multiply: -3(x+2)=-3x-6", "Subtract: 7"), "2x^2 - x - 3 remainder 7")
                    )),
                section("Synthetic Division",
                    "Shortcut for dividing by (x-c). Write coefficients, bring down, multiply by c, add. Last number is remainder.",
                    examples(
                        example("Divide (x^3 - 4x^2 + x + 6) by (x-3) using synthetic division", steps("Use c=3. Coefficients: 1, -4, 1, 6", "Bring down 1. 1*3=3. -4+3=-1. -1*3=-3. 1+(-3)=-2. -2*3=-6. 6+(-6)=0", "Quotient: x^2-x-2, Remainder: 0"), "x^2 - x - 2 (remainder 0, so x-3 is a factor)"),
                        example("Find f(2) for f(x) = x^4 - 3x^3 + 2x - 5 using Remainder Theorem", steps("By Remainder Theorem, f(2) = remainder when dividing by (x-2)", "Synthetic: c=2, coefficients: 1,-3,0,2,-5", "1 | -1 | -2 | -2 | -9", "f(2) = -9"), "f(2) = -9")
                    )),
                section("Rational Zeros Theorem and Finding All Zeros",
                    "Possible rational zeros = +/-(factors of constant term)/(factors of leading coefficient). Test with synthetic division, then factor the quotient.",
                    examples(
                        example("Find all zeros of f(x) = 2x^3 - 3x^2 - 8x - 3", steps("Possible rational zeros: +/-{1,3,1/2,3/2}", "Test x=3: synthetic gives remainder 0", "Quotient: 2x^2+3x+1 = (2x+1)(x+1)", "Zeros: x=3, x=-1/2, x=-1"), "x = 3, -1/2, -1")
                    ))
            ),
            takeaways("Remainder Theorem: f(c) = remainder when dividing by (x-c)", "Factor Theorem: (x-c) is a factor iff f(c)=0", "Synthetic division only works for linear divisors (x-c)", "Rational Zeros Theorem narrows the search for rational roots")
        ));
    }

    // ===== Chapter 4: Rational Functions and Conics =====
    private void initChapter4() {
        lessons.add(lesson("rational-functions", "Rational Functions", "4.1",
            "Find vertical, horizontal, and oblique asymptotes. Identify holes. Graph rational functions completely.",
            "Chapter 4: Rational Functions and Conics", 11,
            sections(
                section("Vertical and Horizontal Asymptotes",
                    "VA: set simplified denominator = 0. HA: compare degrees. If deg(num)<deg(den): y=0. If equal: y=leading coefficients ratio. If deg(num)>deg(den): no HA (check oblique).",
                    examples(
                        example("Find all asymptotes: f(x) = (3x^2+1)/(x^2-4)", steps("VA: x^2-4=0, x=+/-2", "HA: degrees equal (both 2), ratio = 3/1 = 3", "HA: y=3"), "VA: x=2, x=-2; HA: y=3"),
                        example("Find asymptotes: g(x) = (2x)/(x^2+1)", steps("VA: x^2+1=0 has no real solutions -> no VA", "HA: deg(num)=1 < deg(den)=2 -> y=0"), "No VA; HA: y=0")
                    )),
                section("Holes and Oblique Asymptotes",
                    "Holes occur when a factor cancels from both numerator and denominator. Oblique (slant) asymptote exists when deg(num) = deg(den)+1; find by long division.",
                    examples(
                        example("Find the hole: f(x) = (x^2-4)/(x^2-x-2)", steps("Factor: (x+2)(x-2)/((x-2)(x+1))", "Cancel (x-2): hole at x=2", "Simplified: (x+2)/(x+1)", "y-value at hole: f(2)=(2+2)/(2+1)=4/3"), "Hole at (2, 4/3); VA: x=-1; HA: y=1"),
                        example("Find the oblique asymptote: f(x) = (x^2+2x+1)/(x-1)", steps("Degree of num (2) = degree of den (1) + 1", "Long divide: x^2+2x+1 divided by x-1", "Quotient: x+3, remainder 4", "Oblique asymptote: y=x+3"), "Oblique asymptote: y = x + 3")
                    )),
                section("Graphing Rational Functions",
                    "Strategy: (1) Find domain, (2) Simplify/find holes, (3) Find intercepts, (4) Find asymptotes, (5) Plot points in each region, (6) Sketch.",
                    examples(
                        example("Graph: f(x) = (x-1)/(x^2-x-6)", steps("Factor denom: (x-3)(x+2)", "Domain: x!=3, x!=-2", "VA: x=3, x=-2. HA: y=0 (deg num < deg den)", "x-intercept: x=1. y-intercept: f(0)=(-1)/(-6)=1/6", "Test regions between asymptotes"), "VA at x=-2,3; HA at y=0; crosses x-axis at (1,0)")
                    ))
            ),
            takeaways("Always factor and simplify first to find holes", "VA from zeros of simplified denominator", "HA from degree comparison", "Oblique asymptote when numerator degree is exactly one more", "Graph cannot cross VA but can cross HA")
        ));

        lessons.add(lesson("conics", "Conic Sections", "4.2",
            "Identify and graph circles, ellipses, parabolas, and hyperbolas. Convert between general and standard form.",
            "Chapter 4: Rational Functions and Conics", 12,
            sections(
                section("Circles",
                    "Standard form: (x-h)^2+(y-k)^2=r^2 with center (h,k) and radius r. Complete the square to convert from general form.",
                    examples(
                        example("Find center and radius: x^2+y^2-6x+4y-12=0", steps("Group: (x^2-6x)+(y^2+4y)=12", "Complete square: (x^2-6x+9)+(y^2+4y+4)=12+9+4", "(x-3)^2+(y+2)^2=25"), "Center (3,-2), radius 5")
                    )),
                section("Ellipses",
                    "Standard form: (x-h)^2/a^2 + (y-k)^2/b^2 = 1. If a>b: horizontal major axis. Foci at distance c from center where c^2=a^2-b^2.",
                    examples(
                        example("Find foci of: x^2/25 + y^2/9 = 1", steps("a^2=25, b^2=9, so a=5, b=3", "c^2=a^2-b^2=25-9=16, c=4", "Horizontal major axis: foci at (+/-4, 0)"), "Foci: (4,0) and (-4,0)"),
                        example("Write equation: center (0,0), vertex (0,6), co-vertex (4,0)", steps("Vertex on y-axis: vertical major axis", "a=6 (semi-major), b=4 (semi-minor)", "x^2/16 + y^2/36 = 1"), "x^2/16 + y^2/36 = 1")
                    )),
                section("Parabolas and Hyperbolas",
                    "Parabola: y=a(x-h)^2+k (vertical) or x=a(y-k)^2+h (horizontal). Focus at distance 1/(4a) from vertex. Hyperbola: (x-h)^2/a^2 - (y-k)^2/b^2 = 1.",
                    examples(
                        example("Find vertex, focus, directrix: y = (1/8)(x-2)^2 + 1", steps("Vertex: (2,1)", "a=1/8, so 1/(4a)=1/(1/2)=2", "Opens up: focus 2 above vertex: (2,3)", "Directrix: y=1-2=-1"), "Vertex (2,1), Focus (2,3), Directrix y=-1"),
                        example("Find asymptotes: (x-1)^2/9 - (y+2)^2/4 = 1", steps("Center: (1,-2), a=3, b=2", "Horizontal transverse axis", "Asymptotes: y-(-2) = +/-(b/a)(x-1)", "y+2 = +/-(2/3)(x-1)"), "y = -2 +/- (2/3)(x-1)")
                    ))
            ),
            takeaways("Complete the square to convert to standard form", "Ellipse: c^2=a^2-b^2 (foci inside)", "Hyperbola: c^2=a^2+b^2 (foci outside)", "Parabola has one focus; distance to focus = distance to directrix", "Eccentricity: circle=0, ellipse<1, parabola=1, hyperbola>1")
        ));
    }

    // ===== Chapter 5: Exponential and Logarithmic Functions =====
    private void initChapter5() {
        lessons.add(lesson("exponential-functions", "Exponential Functions", "5.1",
            "Graph exponential functions, solve exponential equations, and apply to compound interest and growth/decay models.",
            "Chapter 5: Exponential and Logarithmic Functions", 13,
            sections(
                section("Exponential Functions and Graphs",
                    "f(x)=b^x where b>0, b!=1. If b>1: growth (increasing). If 0<b<1: decay (decreasing). Always passes through (0,1). HA: y=0. Domain: all reals. Range: (0,inf).",
                    examples(
                        example("Graph and describe: f(x) = 2^(x-1) + 3", steps("Parent: 2^x", "Shift right 1, up 3", "HA shifts to y=3", "Point (0,1) moves to (1,4)", "Domain: all reals, Range: (3,inf)"), "Shifted right 1, up 3; HA: y=3; Range: (3,inf)")
                    )),
                section("Solving Exponential Equations",
                    "Strategy 1: Rewrite both sides with same base. Strategy 2: Take logarithm of both sides.",
                    examples(
                        example("Solve: 4^(x+1) = 8^x", steps("Rewrite: (2^2)^(x+1) = (2^3)^x", "2^(2x+2) = 2^(3x)", "2x+2 = 3x", "x = 2"), "x = 2"),
                        example("Solve: 5^(2x-1) = 20", steps("Take ln of both sides: (2x-1)ln5 = ln20", "2x-1 = ln20/ln5 = 1.861", "2x = 2.861", "x = 1.431"), "x = ln20/(2ln5) + 1/2 (approx 1.431)")
                    )),
                section("Compound Interest and Applications",
                    "Compound interest: A=P(1+r/n)^(nt). Continuous: A=Pe^(rt). Growth/decay: y=y0*e^(kt) where k>0 is growth, k<0 is decay.",
                    examples(
                        example("$5000 invested at 6% compounded monthly for 10 years", steps("A = 5000(1+0.06/12)^(12*10)", "A = 5000(1.005)^120", "A = 5000(1.8194) = $9097.01"), "$9,097.01"),
                        example("A population doubles every 5 years. Starting at 1000, find population after 12 years.", steps("y=1000*2^(t/5)", "y=1000*2^(12/5)=1000*2^2.4", "y=1000*5.278=5278"), "Approximately 5,278")
                    ))
            ),
            takeaways("Exponential functions have HA at y=0 (or shifted)", "Same-base strategy: if b^m=b^n then m=n", "e is approximately 2.71828 (natural base)", "Compound interest: more frequent compounding = more growth", "Continuous compounding uses A=Pe^(rt)")
        ));

        lessons.add(lesson("logarithmic-functions", "Logarithmic Functions", "5.2",
            "Understand logarithms as inverses of exponentials. Use properties to expand, condense, and solve logarithmic equations.",
            "Chapter 5: Exponential and Logarithmic Functions", 14,
            sections(
                section("Logarithm Basics",
                    "log_b(x)=y means b^y=x. Common log: log(x)=log_10(x). Natural log: ln(x)=log_e(x). Domain: (0,inf). Range: all reals. VA: x=0.",
                    examples(
                        example("Evaluate: log_3(81), log(0.01), ln(e^5)", steps("log_3(81): 3^?=81, 3^4=81, so 4", "log(0.01): 10^?=0.01, 10^(-2)=0.01, so -2", "ln(e^5) = 5 (inverse property)"), "4, -2, 5"),
                        example("Find domain: f(x) = ln(x^2-4)", steps("Argument must be > 0: x^2-4 > 0", "(x-2)(x+2) > 0", "x < -2 or x > 2"), "Domain: (-inf,-2) U (2,inf)")
                    )),
                section("Properties of Logarithms",
                    "Product: log(ab)=log(a)+log(b). Quotient: log(a/b)=log(a)-log(b). Power: log(a^n)=n*log(a). Change of base: log_b(x)=ln(x)/ln(b).",
                    examples(
                        example("Expand: log_2(x^3*sqrt(y)/z^2)", steps("= log_2(x^3) + log_2(sqrt(y)) - log_2(z^2)", "= 3log_2(x) + (1/2)log_2(y) - 2log_2(z)"), "3log_2(x) + (1/2)log_2(y) - 2log_2(z)"),
                        example("Condense: 2ln(x) - ln(x+1) + (1/3)ln(y)", steps("= ln(x^2) - ln(x+1) + ln(y^(1/3))", "= ln(x^2 * y^(1/3) / (x+1))"), "ln(x^2 * cbrt(y) / (x+1))")
                    )),
                section("Solving Logarithmic Equations",
                    "Strategy: condense to single log, convert to exponential form, solve, CHECK for extraneous solutions (arguments must be positive).",
                    examples(
                        example("Solve: log(x) + log(x-3) = 1", steps("Condense: log(x(x-3)) = 1", "Convert: x(x-3) = 10^1 = 10", "x^2-3x-10=0", "(x-5)(x+2)=0", "x=5 (reject x=-2: log(-2) undefined)"), "x = 5"),
                        example("Solve: ln(2x+3) = ln(x) + ln(4)", steps("Right side: ln(4x)", "2x+3 = 4x", "3 = 2x, x = 3/2", "Check: ln(6)=ln(3/2)+ln(4)=ln(6). Valid."), "x = 3/2")
                    ))
            ),
            takeaways("log_b(x)=y means b^y=x", "ln and e are inverses: ln(e^x)=x, e^(ln x)=x", "Always check for extraneous solutions", "Change of base: log_b(x) = ln(x)/ln(b)", "Domain of log is always positive arguments only")
        ));
    }

    // ===== Chapter 6: Trigonometry =====
    private void initChapter6() {
        lessons.add(lesson("trig-ratios", "Trigonometric Ratios", "6.1",
            "Define trig functions using right triangles. Solve for missing sides and angles. Apply to real-world problems.",
            "Chapter 6: Trigonometry", 15,
            sections(
                section("SOH-CAH-TOA",
                    "sin(A)=opposite/hypotenuse, cos(A)=adjacent/hypotenuse, tan(A)=opposite/adjacent. Reciprocals: csc=1/sin, sec=1/cos, cot=1/tan.",
                    examples(
                        example("In a right triangle, opposite=5, adjacent=12. Find all six trig ratios.", steps("hyp=sqrt(25+144)=sqrt(169)=13", "sin=5/13, cos=12/13, tan=5/12", "csc=13/5, sec=13/12, cot=12/5"), "sin=5/13, cos=12/13, tan=5/12, csc=13/5, sec=13/12, cot=12/5")
                    )),
                section("Special Triangles",
                    "30-60-90: sides 1, sqrt(3), 2. 45-45-90: sides 1, 1, sqrt(2). Memorize exact values for these angles.",
                    examples(
                        example("Find exact values: sin(60), cos(45), tan(30)", steps("sin(60)=sqrt(3)/2 (from 30-60-90, opp=sqrt(3), hyp=2)", "cos(45)=sqrt(2)/2 (from 45-45-90, adj=1, hyp=sqrt(2))", "tan(30)=1/sqrt(3)=sqrt(3)/3"), "sin60=sqrt3/2, cos45=sqrt2/2, tan30=sqrt3/3"),
                        example("A 30-60-90 triangle has hypotenuse 10. Find all sides.", steps("Short leg (opposite 30) = hyp/2 = 5", "Long leg (opposite 60) = short*sqrt(3) = 5sqrt(3)"), "Sides: 5, 5sqrt(3), 10")
                    )),
                section("Solving Right Triangles and Applications",
                    "Given enough information (one side + one acute angle, or two sides), find all remaining parts. Applications: angle of elevation/depression.",
                    examples(
                        example("From 200m away, the angle of elevation to a building top is 35 degrees. Find the height.", steps("tan(35) = height/200", "height = 200*tan(35) = 200*0.7002 = 140.0m"), "Approximately 140 meters"),
                        example("A plane descends at 3 degrees. After traveling 5000m along the path, how much altitude was lost?", steps("sin(3) = altitude/5000", "altitude = 5000*sin(3) = 5000*0.0523 = 261.8m"), "Approximately 262 meters")
                    ))
            ),
            takeaways("SOH-CAH-TOA for right triangle ratios", "Memorize exact values for 30, 45, 60 degree angles", "Use inverse trig (arcsin, arccos, arctan) to find angles", "Angle of elevation: looking up; angle of depression: looking down")
        ));

        lessons.add(lesson("unit-circle", "The Unit Circle", "6.2",
            "Extend trig to all angles using the unit circle. Convert between degrees and radians. Find exact values using reference angles.",
            "Chapter 6: Trigonometry", 16,
            sections(
                section("Radian Measure",
                    "One radian = angle subtended by arc length equal to radius. pi radians = 180 degrees. Convert: deg*(pi/180)=rad, rad*(180/pi)=deg.",
                    examples(
                        example("Convert: 225 degrees to radians, 7pi/4 to degrees", steps("225*(pi/180) = 225pi/180 = 5pi/4", "7pi/4 * (180/pi) = 7*180/4 = 315 degrees"), "225 deg = 5pi/4 rad; 7pi/4 rad = 315 deg"),
                        example("Find arc length: radius 6cm, central angle 2pi/3", steps("Arc length s = r*theta", "s = 6*(2pi/3) = 4pi cm"), "4pi cm (approx 12.57 cm)")
                    )),
                section("Unit Circle Coordinates",
                    "On the unit circle, angle theta corresponds to point (cos theta, sin theta). Memorize values at 0, pi/6, pi/4, pi/3, pi/2 and use symmetry for all quadrants.",
                    examples(
                        example("Find exact values: sin(5pi/6), cos(7pi/4), tan(4pi/3)", steps("5pi/6: ref angle pi/6, Q2 -> sin positive: sin=1/2", "7pi/4: ref angle pi/4, Q4 -> cos positive: cos=sqrt(2)/2", "4pi/3: ref angle pi/3, Q3 -> tan positive: tan=sqrt(3)"), "sin(5pi/6)=1/2, cos(7pi/4)=sqrt2/2, tan(4pi/3)=sqrt3")
                    )),
                section("Reference Angles and Signs",
                    "Reference angle: acute angle to x-axis. Use ASTC (All Students Take Calculus) for signs: Q1 all+, Q2 sin+, Q3 tan+, Q4 cos+.",
                    examples(
                        example("Find reference angle and evaluate: cos(240 degrees)", steps("240 is in Q3 (180<240<270)", "Reference angle: 240-180=60 degrees", "In Q3, cos is negative", "cos(240)=-cos(60)=-1/2"), "cos(240) = -1/2"),
                        example("Find all angles in [0,360) where sin(theta)=-sqrt(3)/2", steps("Reference angle: sin=sqrt(3)/2 at 60 degrees", "sin is negative in Q3 and Q4", "Q3: 180+60=240 degrees", "Q4: 360-60=300 degrees"), "theta = 240 deg or 300 deg")
                    ))
            ),
            takeaways("pi radians = 180 degrees", "Unit circle point: (cos theta, sin theta)", "ASTC: All, Sin, Tan, Cos positive by quadrant", "Reference angle is always acute (0 to 90 degrees)", "Arc length: s = r*theta (theta in radians)")
        ));
    }

    // ===== Chapter 7: Analytic Trigonometry =====
    private void initChapter7() {
        lessons.add(lesson("trig-identities", "Trigonometric Identities", "7.1",
            "Verify and use fundamental identities including Pythagorean, reciprocal, quotient, and cofunction identities.",
            "Chapter 7: Analytic Trigonometry", 17,
            sections(
                section("Fundamental Identities",
                    "Pythagorean: sin^2+cos^2=1, tan^2+1=sec^2, 1+cot^2=csc^2. Reciprocal: csc=1/sin, sec=1/cos, cot=1/tan. Quotient: tan=sin/cos, cot=cos/sin.",
                    examples(
                        example("Simplify: sin(x)*sec(x)", steps("sec(x)=1/cos(x)", "sin(x)/cos(x)=tan(x)"), "tan(x)"),
                        example("Simplify: (1-cos^2(x))/sin(x)", steps("1-cos^2(x)=sin^2(x)", "sin^2(x)/sin(x)=sin(x)"), "sin(x)"),
                        example("Verify: tan^2(x)-sin^2(x) = tan^2(x)*sin^2(x)", steps("LHS = sin^2/cos^2 - sin^2 = sin^2(1/cos^2 - 1)", "= sin^2*(1-cos^2)/cos^2 = sin^2*sin^2/cos^2", "= sin^2*tan^2 = RHS"), "Verified")
                    )),
                section("Verifying Identities",
                    "Work on one side only (usually the more complex side). Convert everything to sin and cos. Factor, combine fractions, or multiply by conjugate.",
                    examples(
                        example("Verify: (sec(x)+1)(sec(x)-1) = tan^2(x)", steps("LHS = sec^2(x)-1", "By Pythagorean identity: sec^2(x)-1=tan^2(x)", "= RHS"), "Verified"),
                        example("Verify: cos(x)/(1-sin(x)) = (1+sin(x))/cos(x)", steps("Multiply LHS by (1+sin(x))/(1+sin(x))", "= cos(x)(1+sin(x))/(1-sin^2(x))", "= cos(x)(1+sin(x))/cos^2(x)", "= (1+sin(x))/cos(x) = RHS"), "Verified")
                    )),
                section("Solving Trigonometric Equations",
                    "Isolate the trig function, find reference angle, determine all solutions in [0,2pi), then add 2npi for general solution.",
                    examples(
                        example("Solve: 2sin(x)-1=0 on [0,2pi)", steps("sin(x)=1/2", "Reference angle: pi/6", "sin positive in Q1 and Q2", "x=pi/6 or x=5pi/6"), "x = pi/6, 5pi/6"),
                        example("Solve: 2cos^2(x)-cos(x)-1=0 on [0,2pi)", steps("Factor: (2cos(x)+1)(cos(x)-1)=0", "cos(x)=-1/2 or cos(x)=1", "cos=-1/2: x=2pi/3, 4pi/3", "cos=1: x=0"), "x = 0, 2pi/3, 4pi/3")
                    ))
            ),
            takeaways("sin^2+cos^2=1 is the master identity", "Convert to sin/cos when stuck", "Work one side only when verifying", "For equations: factor like algebra, then find all angles", "General solution adds 2n*pi (or n*pi for tangent)")
        ));

        lessons.add(lesson("double-angle-formulas", "Sum, Difference, and Multiple Angle Formulas", "7.2",
            "Apply sum/difference identities, double angle, and half angle formulas to evaluate expressions and solve equations.",
            "Chapter 7: Analytic Trigonometry", 18,
            sections(
                section("Sum and Difference Formulas",
                    "sin(A+/-B)=sinAcosB+/-cosAsinB. cos(A+/-B)=cosAcosB-/+sinAsinB. tan(A+/-B)=(tanA+/-tanB)/(1-/+tanAtanB).",
                    examples(
                        example("Find exact value: cos(75 degrees)", steps("cos(75)=cos(45+30)", "=cos45*cos30-sin45*sin30", "=(sqrt2/2)(sqrt3/2)-(sqrt2/2)(1/2)", "=(sqrt6-sqrt2)/4"), "(sqrt6-sqrt2)/4"),
                        example("Find exact value: sin(pi/12)", steps("pi/12 = pi/3 - pi/4", "sin(pi/3-pi/4)=sin(pi/3)cos(pi/4)-cos(pi/3)sin(pi/4)", "=(sqrt3/2)(sqrt2/2)-(1/2)(sqrt2/2)", "=(sqrt6-sqrt2)/4"), "(sqrt6-sqrt2)/4")
                    )),
                section("Double Angle Formulas",
                    "sin(2x)=2sin(x)cos(x). cos(2x)=cos^2(x)-sin^2(x)=2cos^2(x)-1=1-2sin^2(x). tan(2x)=2tan(x)/(1-tan^2(x)).",
                    examples(
                        example("If cos(x)=3/5 and x is in Q4, find sin(2x) and cos(2x)", steps("In Q4: sin is negative. sin(x)=-4/5", "sin(2x)=2(-4/5)(3/5)=-24/25", "cos(2x)=2(9/25)-1=18/25-1=-7/25"), "sin(2x)=-24/25, cos(2x)=-7/25"),
                        example("Solve: sin(2x)=cos(x) on [0,2pi)", steps("2sin(x)cos(x)=cos(x)", "cos(x)(2sin(x)-1)=0", "cos(x)=0: x=pi/2, 3pi/2", "sin(x)=1/2: x=pi/6, 5pi/6"), "x=pi/6, pi/2, 5pi/6, 3pi/2")
                    )),
                section("Half Angle Formulas",
                    "sin(x/2)=+/-sqrt((1-cos(x))/2). cos(x/2)=+/-sqrt((1+cos(x))/2). Sign depends on quadrant of x/2.",
                    examples(
                        example("Find exact value: cos(pi/8)", steps("pi/8 is half of pi/4", "cos(pi/8)=sqrt((1+cos(pi/4))/2)", "=sqrt((1+sqrt2/2)/2)", "=sqrt((2+sqrt2)/4)=sqrt(2+sqrt2)/2"), "sqrt(2+sqrt2)/2"),
                        example("If cos(x)=-3/5 and pi<x<3pi/2, find sin(x/2)", steps("x is in Q3, so x/2 is in Q2 (pi/2<x/2<3pi/4)", "In Q2, sin is positive", "sin(x/2)=+sqrt((1-(-3/5))/2)=sqrt((8/5)/2)=sqrt(4/5)=2/sqrt5"), "2sqrt(5)/5")
                    ))
            ),
            takeaways("Sum/difference formulas let you find exact values for non-standard angles", "Double angle formulas are derived from sum formulas with A=B", "cos(2x) has three forms - choose based on what you know", "Half angle sign depends on the quadrant of the HALF angle", "These formulas are essential for calculus integration")
        ));
    }

    // ===== Chapter 8: Additional Topics in Trigonometry =====
    private void initChapter8() {
        lessons.add(lesson("law-of-sines", "Law of Sines", "8.1",
            "Solve oblique triangles using the Law of Sines for AAS, ASA, and the ambiguous SSA case. Find triangle area.",
            "Chapter 8: Additional Topics in Trigonometry", 19,
            sections(
                section("The Law of Sines",
                    "For any triangle: a/sinA = b/sinB = c/sinC. Use when you know: two angles and any side (AAS/ASA), or two sides and an angle opposite one (SSA).",
                    examples(
                        example("Solve triangle: A=42, B=73, a=12", steps("C=180-42-73=65 degrees", "a/sinA=b/sinB: 12/sin42=b/sin73", "b=12*sin73/sin42=12*0.9563/0.6691=17.15", "c=12*sin65/sin42=12*0.9063/0.6691=16.24"), "B=73, C=65, b=17.15, c=16.24"),
                        example("Find the area: a=8, b=12, C=40 degrees", steps("Area = (1/2)*a*b*sinC", "= (1/2)(8)(12)sin40", "= 48*0.6428 = 30.86"), "Area = 30.86 square units")
                    )),
                section("The Ambiguous Case (SSA)",
                    "Given two sides and a non-included angle, there may be 0, 1, or 2 triangles. Compare a to b*sinA to determine the case.",
                    examples(
                        example("Determine triangles: a=10, b=14, A=30 degrees", steps("b*sinA = 14*sin30 = 7", "Since a=10 > 7=b*sinA and a<b: TWO triangles possible", "sinB=14*sin30/10=0.7, B=44.4 or B=135.6", "Both give valid triangles (A+B<180)"), "Two triangles"),
                        example("Determine triangles: a=5, b=12, A=40 degrees", steps("b*sinA=12*sin40=7.71", "Since a=5 < 7.71=b*sinA: NO triangle possible"), "No triangle exists")
                    )),
                section("Area Formulas",
                    "Area=(1/2)ab*sinC (two sides and included angle). Heron's formula: Area=sqrt(s(s-a)(s-b)(s-c)) where s=(a+b+c)/2.",
                    examples(
                        example("Find area of triangle with sides 7, 8, 9 using Heron's formula", steps("s=(7+8+9)/2=12", "Area=sqrt(12*5*4*3)=sqrt(720)=12*sqrt(5)=26.83"), "Area = 12sqrt(5) = 26.83 square units")
                    ))
            ),
            takeaways("Law of Sines: a/sinA = b/sinB = c/sinC", "Use for AAS, ASA, or SSA configurations", "SSA is ambiguous: check if 0, 1, or 2 triangles exist", "Area = (1/2)ab*sinC for SAS", "Heron's formula works with SSS")
        ));

        lessons.add(lesson("law-of-cosines", "Law of Cosines", "8.2",
            "Solve triangles using the Law of Cosines for SAS and SSS. Connect to the Pythagorean theorem and find areas.",
            "Chapter 8: Additional Topics in Trigonometry", 20,
            sections(
                section("The Law of Cosines",
                    "c^2=a^2+b^2-2ab*cosC. Use when you know: two sides and included angle (SAS), or all three sides (SSS). When C=90, reduces to Pythagorean theorem.",
                    examples(
                        example("Find c: a=8, b=11, C=55 degrees", steps("c^2=64+121-2(8)(11)cos55", "=185-176*0.5736=185-100.9=84.1", "c=sqrt(84.1)=9.17"), "c = 9.17"),
                        example("Find angle A: a=13, b=14, c=15", steps("cosA=(b^2+c^2-a^2)/(2bc)", "=(196+225-169)/(2*14*15)", "=252/420=0.6", "A=arccos(0.6)=53.1 degrees"), "A = 53.1 degrees")
                    )),
                section("Solving SSS Triangles",
                    "Given all three sides, find the largest angle first (opposite longest side), then use Law of Sines or Cosines for remaining angles.",
                    examples(
                        example("Solve triangle: a=6, b=8, c=10", steps("Largest side c=10, find C first", "cosC=(36+64-100)/(2*6*8)=0/96=0", "C=90 degrees (right triangle!)", "sinA=6/10=0.6, A=36.87 degrees", "B=180-90-36.87=53.13 degrees"), "A=36.9, B=53.1, C=90 (right triangle)"),
                        example("Find the largest angle: sides 5, 7, 9", steps("Largest angle opposite longest side (9)", "cosC=(25+49-81)/(2*5*7)=-7/70=-0.1", "C=arccos(-0.1)=95.7 degrees"), "Largest angle = 95.7 degrees (obtuse)")
                    )),
                section("Applications",
                    "Navigation, surveying, force vectors, and distance problems often require the Law of Cosines.",
                    examples(
                        example("Two ships leave port: Ship A travels 30km at bearing 040, Ship B travels 40km at bearing 100. Distance apart?", steps("Angle between paths: 100-40=60 degrees", "c^2=900+1600-2(30)(40)cos60", "=2500-2400*0.5=2500-1200=1300", "c=sqrt(1300)=36.1 km"), "36.1 km apart"),
                        example("A parallelogram has sides 8 and 12 with a 60 degree angle. Find both diagonals.", steps("Longer diagonal: d^2=64+144+2(8)(12)cos60=208+96=304, d=17.4", "Shorter diagonal: d^2=64+144-2(8)(12)cos60=208-96=112, d=10.6"), "Diagonals: 17.4 and 10.6")
                    ))
            ),
            takeaways("c^2=a^2+b^2-2ab*cosC (generalizes Pythagorean theorem)", "Use for SAS or SSS configurations", "Find largest angle first in SSS (opposite longest side)", "If cosC<0, the angle is obtuse", "Combines with Law of Sines for complete triangle solving")
        ));
    }

    // ===== Chapter 9: Systems of Equations and Inequalities =====
    private void initChapter9() {
        lessons.add(lesson("systems-of-equations", "Systems of Linear Equations", "9.1",
            "Solve 2-variable and 3-variable systems using substitution, elimination, and graphing. Classify systems.",
            "Chapter 9: Systems of Equations and Inequalities", 21,
            sections(
                section("Two-Variable Systems",
                    "Substitution: solve one equation for a variable, substitute into the other. Elimination: add/subtract equations to cancel a variable.",
                    examples(
                        example("Solve by elimination: 3x+2y=14, 5x-2y=2", steps("Add equations: 8x=16, x=2", "Substitute: 3(2)+2y=14, 2y=8, y=4"), "(2, 4)"),
                        example("Solve by substitution: y=x^2-1, y=2x+2", steps("x^2-1=2x+2", "x^2-2x-3=0, (x-3)(x+1)=0", "x=3: y=8. x=-1: y=0"), "(3,8) and (-1,0)")
                    )),
                section("Three-Variable Systems",
                    "Use elimination to reduce to a 2-variable system, then solve. Back-substitute to find all three variables.",
                    examples(
                        example("Solve: x+y+z=6, 2x-y+z=3, x+2y-z=2", steps("Add eq1+eq3: 2x+3y=8", "Add eq1+eq2: 3x+2z=9... use eq2+eq3: 3x+y=5", "From 3x+y=5 and 2x+3y=8: solve to get x=1,y=2,z=3"), "(1, 2, 3)")
                    )),
                section("Classification and Applications",
                    "Consistent independent: one solution (lines intersect). Consistent dependent: infinite solutions (same line). Inconsistent: no solution (parallel).",
                    examples(
                        example("A store sells pens($2), notebooks($5). 12 items cost $39. How many of each?", steps("p+n=12, 2p+5n=39", "p=12-n: 2(12-n)+5n=39", "24+3n=39, n=5, p=7"), "7 pens, 5 notebooks"),
                        example("Classify: 2x+4y=6, x+2y=3", steps("Second equation *2: 2x+4y=6", "Same as first equation!", "Infinite solutions (dependent system)"), "Consistent dependent (infinite solutions)")
                    ))
            ),
            takeaways("Substitution works best when a variable is already isolated", "Elimination works best when coefficients align", "3-variable systems: eliminate one variable to get a 2-variable system", "Parallel lines = no solution; same line = infinite solutions", "Nonlinear systems may have multiple solution points")
        ));

        lessons.add(lesson("systems-of-inequalities", "Systems of Inequalities", "9.2",
            "Graph systems of linear inequalities, identify feasible regions, and apply to linear programming.",
            "Chapter 9: Systems of Equations and Inequalities", 22,
            sections(
                section("Graphing Linear Inequalities",
                    "Graph the boundary line (solid for <=/>= , dashed for </>). Test a point to determine which half-plane to shade.",
                    examples(
                        example("Graph the system: y>=2x-1, y<-x+4, x>=0", steps("Line 1: y=2x-1 (solid), shade above", "Line 2: y=-x+4 (dashed), shade below", "Line 3: x=0 (solid), shade right (y-axis)", "Solution: triangular region where all three overlap"), "Triangular feasible region in first quadrant")
                    )),
                section("Linear Programming",
                    "Maximize or minimize an objective function subject to constraints. Optimal values occur at vertices of the feasible region.",
                    examples(
                        example("Maximize P=3x+2y subject to: x+y<=6, 2x+y<=8, x>=0, y>=0", steps("Graph constraints, find feasible region", "Vertices: (0,0), (4,0), (2,4), (0,6)", "P at each: P(0,0)=0, P(4,0)=12, P(2,4)=14, P(0,6)=12", "Maximum at (2,4)"), "Maximum P=14 at (2,4)")
                    )),
                section("Applications",
                    "Linear programming applies to resource allocation, production planning, and optimization problems.",
                    examples(
                        example("A factory makes chairs($25 profit) and tables($40 profit). Each chair needs 2hrs assembly, 1hr finishing. Each table needs 3hrs assembly, 2hrs finishing. Available: 120hrs assembly, 80hrs finishing. Maximize profit.", steps("Let x=chairs, y=tables", "Constraints: 2x+3y<=120, x+2y<=80, x>=0, y>=0", "Vertices: (0,0),(60,0),(0,40),(24,24)", "Profit: 0, 1500, 1600, 1560", "Max at (0,40): $1600"), "Make 0 chairs and 40 tables for $1600 profit")
                    ))
            ),
            takeaways("Dashed line for strict inequalities, solid for non-strict", "Test point (0,0) unless it's on the boundary", "Feasible region is intersection of all half-planes", "Linear programming: check all vertices for optimal value", "Optimal solution always occurs at a vertex")
        ));
    }

    // ===== Chapter 10: Matrices and Determinants =====
    private void initChapter10() {
        lessons.add(lesson("intro-to-matrices", "Introduction to Matrices", "10.1",
            "Perform matrix addition, scalar multiplication, and matrix multiplication. Understand dimensions and properties.",
            "Chapter 10: Matrices and Determinants", 23,
            sections(
                section("Matrix Operations",
                    "A matrix is a rectangular array (m rows x n columns). Add/subtract: same dimensions, element-wise. Scalar multiplication: multiply every element.",
                    examples(
                        example("If A=[1 2; 3 4] and B=[5 6; 7 8], find 2A-B", steps("2A=[2 4; 6 8]", "2A-B=[2-5, 4-6; 6-7, 8-8]=[-3,-2;-1,0]"), "[-3 -2; -1 0]")
                    )),
                section("Matrix Multiplication",
                    "A(mxn) * B(nxp) = C(mxp). Element c_ij = dot product of row i of A with column j of B. NOT commutative: AB != BA generally.",
                    examples(
                        example("Multiply: [2 1 3; 0 -1 2] * [1; 4; -2]", steps("Row 1 dot col: 2(1)+1(4)+3(-2)=2+4-6=0", "Row 2 dot col: 0(1)+(-1)(4)+2(-2)=0-4-4=-8"), "[0; -8]"),
                        example("If A=[1 2; 3 4] and B=[0 1; 1 0], show AB != BA", steps("AB=[1(0)+2(1), 1(1)+2(0); 3(0)+4(1), 3(1)+4(0)]=[2,1;4,3]", "BA=[0(1)+1(3), 0(2)+1(4); 1(1)+0(3), 1(2)+0(4)]=[3,4;1,2]", "AB=[2,1;4,3] != BA=[3,4;1,2]"), "AB != BA (not commutative)")
                    )),
                section("Gauss-Jordan Elimination",
                    "Use row operations to reduce augmented matrix to reduced row echelon form (RREF). Row operations: swap rows, multiply row by nonzero scalar, add multiple of one row to another.",
                    examples(
                        example("Solve using augmented matrix: x+2y=5, 3x-y=1", steps("[1 2|5; 3 -1|1]", "R2=R2-3R1: [1 2|5; 0 -7|-14]", "R2=R2/(-7): [1 2|5; 0 1|2]", "R1=R1-2R2: [1 0|1; 0 1|2]"), "x=1, y=2")
                    ))
            ),
            takeaways("Matrix dimensions: rows x columns", "Addition requires same dimensions", "Multiplication: columns of first must equal rows of second", "Matrix multiplication is NOT commutative", "Row operations preserve the solution set")
        ));

        lessons.add(lesson("determinants", "Determinants and Inverse Matrices", "10.2",
            "Calculate determinants, find inverse matrices, and apply Cramer's Rule to solve systems.",
            "Chapter 10: Matrices and Determinants", 24,
            sections(
                section("Determinants",
                    "2x2: det[a b;c d]=ad-bc. 3x3: expand along a row/column using cofactors. det=0 means singular (no inverse).",
                    examples(
                        example("Find det: [3 1 2; 0 -1 4; 2 5 3]", steps("Expand along row 1:", "3*det[-1,4;5,3] - 1*det[0,4;2,3] + 2*det[0,-1;2,5]", "3(-3-20) - 1(0-8) + 2(0+2)", "3(-23)-1(-8)+2(2)=-69+8+4=-57"), "det = -57")
                    )),
                section("Inverse Matrices",
                    "A^(-1) exists iff det(A)!=0. For 2x2: A^(-1)=(1/det)[d,-b;-c,a]. For larger: use [A|I] -> row reduce -> [I|A^(-1)].",
                    examples(
                        example("Find inverse: A=[2 1; 5 3]", steps("det=2(3)-1(5)=6-5=1", "A^(-1)=(1/1)[3,-1;-5,2]=[3,-1;-5,2]", "Check: AA^(-1)=[6-5,−2+2;15-15,−5+6]=[1,0;0,1]"), "A^(-1) = [3 -1; -5 2]")
                    )),
                section("Cramer's Rule",
                    "For system Ax=b: x_i = det(A_i)/det(A) where A_i has column i replaced by b. Only works when det(A)!=0.",
                    examples(
                        example("Solve using Cramer's Rule: 2x+3y=7, x-y=1", steps("det(A)=det[2,3;1,-1]=-2-3=-5", "det(Ax)=det[7,3;1,-1]=-7-3=-10, x=-10/-5=2", "det(Ay)=det[2,7;1,1]=2-7=-5, y=-5/-5=1"), "x=2, y=1")
                    ))
            ),
            takeaways("det=0 means no inverse (singular matrix)", "2x2 inverse: swap diagonals, negate off-diagonals, divide by det", "Cramer's Rule: replace columns with constants vector", "Row operations change the determinant (track multipliers)", "Inverse useful for solving multiple systems with same coefficient matrix")
        ));
    }

    // ===== Chapter 11: Sequences, Series, and Probability =====
    private void initChapter11() {
        lessons.add(lesson("sequences-and-series", "Sequences and Series", "11.1",
            "Work with arithmetic and geometric sequences and series. Apply formulas for nth term and partial sums.",
            "Chapter 11: Sequences, Series, and Probability", 25,
            sections(
                section("Arithmetic Sequences and Series",
                    "Common difference d: a_n=a_1+(n-1)d. Sum of first n terms: S_n=n/2*(a_1+a_n)=n/2*(2a_1+(n-1)d).",
                    examples(
                        example("Find the 20th term and sum of first 20 terms: 3, 7, 11, 15, ...", steps("d=4, a_1=3", "a_20=3+(20-1)(4)=3+76=79", "S_20=20/2*(3+79)=10*82=820"), "a_20=79, S_20=820"),
                        example("An arithmetic sequence has a_5=17 and a_12=45. Find a_1 and d.", steps("a_12-a_5=7d: 45-17=28, d=4", "a_5=a_1+4d: 17=a_1+16, a_1=1"), "a_1=1, d=4")
                    )),
                section("Geometric Sequences and Series",
                    "Common ratio r: a_n=a_1*r^(n-1). Partial sum: S_n=a_1*(1-r^n)/(1-r). Infinite sum (|r|<1): S=a_1/(1-r).",
                    examples(
                        example("Find S_8 for: 3, 6, 12, 24, ...", steps("a_1=3, r=2", "S_8=3*(1-2^8)/(1-2)=3*(1-256)/(-1)=3*255=765"), "S_8 = 765"),
                        example("Find the sum of infinite series: 12+4+4/3+4/9+...", steps("a_1=12, r=1/3", "|r|=1/3<1, so converges", "S=12/(1-1/3)=12/(2/3)=18"), "S = 18"),
                        example("A ball drops from 10m, bounces to 60% height each time. Total distance?", steps("Down: 10+6+3.6+... = 10/(1-0.6)=25", "Up: 6+3.6+... = 6/(1-0.6)=15", "Total=25+15=40m"), "40 meters total")
                    )),
                section("Sigma Notation and Binomial Theorem",
                    "Sigma notation: sum from i=1 to n of a_i. Binomial theorem: (a+b)^n = sum of C(n,k)*a^(n-k)*b^k.",
                    examples(
                        example("Expand: (x+2)^4", steps("C(4,0)x^4 + C(4,1)x^3(2) + C(4,2)x^2(4) + C(4,3)x(8) + C(4,4)(16)", "= x^4 + 8x^3 + 24x^2 + 32x + 16"), "x^4 + 8x^3 + 24x^2 + 32x + 16"),
                        example("Find the 4th term of (2x-3)^6", steps("Term k+1: C(6,k)*(2x)^(6-k)*(-3)^k", "4th term: k=3", "C(6,3)*(2x)^3*(-3)^3=20*8x^3*(-27)", "=-4320x^3"), "-4320x^3")
                    ))
            ),
            takeaways("Arithmetic: constant difference, linear growth", "Geometric: constant ratio, exponential growth/decay", "Infinite geometric series converges only when |r|<1", "Binomial theorem: C(n,k) gives coefficients (Pascal's triangle)", "Sigma notation is compact way to write sums")
        ));

        lessons.add(lesson("probability", "Probability and Counting", "11.2",
            "Apply fundamental counting principle, permutations, combinations, and basic probability rules.",
            "Chapter 11: Sequences, Series, and Probability", 26,
            sections(
                section("Counting Principles",
                    "Fundamental counting principle: if event A has m outcomes and event B has n outcomes, then A followed by B has m*n outcomes. Factorial: n!=n*(n-1)*...*1.",
                    examples(
                        example("A license plate has 3 letters followed by 4 digits. How many possible plates?", steps("Letters: 26 choices each, 3 positions: 26^3=17,576", "Digits: 10 choices each, 4 positions: 10^4=10,000", "Total: 17,576*10,000=175,760,000"), "175,760,000 plates")
                    )),
                section("Permutations and Combinations",
                    "Permutation (order matters): P(n,r)=n!/(n-r)!. Combination (order doesn't matter): C(n,r)=n!/(r!(n-r)!).",
                    examples(
                        example("How many ways to arrange 4 books from 10 on a shelf?", steps("Order matters (arrangement)", "P(10,4)=10!/6!=10*9*8*7=5040"), "5,040 ways"),
                        example("How many ways to choose a committee of 3 from 8 people?", steps("Order doesn't matter (choosing)", "C(8,3)=8!/(3!*5!)=(8*7*6)/(3*2*1)=56"), "56 ways"),
                        example("A hand of 5 cards from 52. How many contain exactly 2 aces?", steps("Choose 2 aces from 4: C(4,2)=6", "Choose 3 non-aces from 48: C(48,3)=17,296", "Total: 6*17,296=103,776"), "103,776 hands")
                    )),
                section("Probability",
                    "P(E)=favorable outcomes/total outcomes. P(A or B)=P(A)+P(B)-P(A and B). P(A and B)=P(A)*P(B) if independent.",
                    examples(
                        example("Two dice are rolled. P(sum=7)?", steps("Total outcomes: 6*6=36", "Favorable: (1,6),(2,5),(3,4),(4,3),(5,2),(6,1)=6", "P=6/36=1/6"), "1/6"),
                        example("A bag has 5 red, 3 blue, 2 green marbles. Draw 2 without replacement. P(both red)?", steps("P(1st red)=5/10=1/2", "P(2nd red|1st red)=4/9", "P(both)=(1/2)(4/9)=4/18=2/9"), "2/9")
                    ))
            ),
            takeaways("Permutations: order matters (arrangements)", "Combinations: order doesn't matter (selections)", "P(E) is always between 0 and 1", "Complement: P(not E)=1-P(E)", "Independent events: P(A and B)=P(A)*P(B)")
        ));
    }

    // ===== Appendix A =====
    private void initAppendixA() {
        lessons.add(lesson("algebra-of-calculus", "Errors and the Algebra of Calculus", "A.1",
            "Identify and avoid common algebraic errors. Master techniques essential for success in calculus.",
            "Appendix A: Errors and the Algebra of Calculus", 27,
            sections(
                section("Common Algebraic Errors",
                    "These mistakes are the most frequent sources of errors in algebra and calculus. Recognizing them prevents costly mistakes.",
                    examples(
                        example("Identify error: (x+3)^2 = x^2+9", steps("WRONG: missing middle term", "Correct: (x+3)^2 = x^2+6x+9", "Rule: (a+b)^2 = a^2+2ab+b^2"), "(a+b)^2 = a^2 + 2ab + b^2, NOT a^2+b^2"),
                        example("Identify error: sqrt(x^2+9) = x+3", steps("WRONG: cannot distribute square root over addition", "sqrt(a^2+b^2) != a+b", "Example: sqrt(9+16)=sqrt(25)=5, but 3+4=7"), "sqrt(a^2+b^2) cannot be simplified"),
                        example("Identify error: 1/(x+y) = 1/x + 1/y", steps("WRONG: cannot split fraction over addition in denominator", "Test: 1/(2+3)=1/5, but 1/2+1/3=5/6", "These are not equal"), "1/(a+b) != 1/a + 1/b")
                    )),
                section("Techniques for Calculus",
                    "Calculus requires fluency in: factoring, rationalizing, working with fractional exponents, simplifying complex fractions, and long division.",
                    examples(
                        example("Rationalize the numerator: (sqrt(x+h)-sqrt(x))/h", steps("Multiply by conjugate: (sqrt(x+h)-sqrt(x))(sqrt(x+h)+sqrt(x)) / (h(sqrt(x+h)+sqrt(x)))", "Numerator: (x+h)-x = h", "= h / (h(sqrt(x+h)+sqrt(x)))", "= 1/(sqrt(x+h)+sqrt(x))"), "1/(sqrt(x+h)+sqrt(x))"),
                        example("Rewrite without negative exponents: (x^(-1)+y^(-1))/(x^(-2)-y^(-2))", steps("= (1/x+1/y)/(1/x^2-1/y^2)", "Multiply num and den by x^2*y^2", "Num: xy^2+x^2y = xy(y+x)", "Den: y^2-x^2 = (y+x)(y-x)", "= xy/(y-x)"), "xy/(y-x)")
                    )),
                section("Simplifying Complex Fractions",
                    "Method 1: Simplify numerator and denominator separately, then divide. Method 2: Multiply all terms by the LCD of all mini-fractions.",
                    examples(
                        example("Simplify: (1/x - 1/(x+1)) / (1/(x^2))", steps("Numerator: (x+1-x)/(x(x+1)) = 1/(x(x+1))", "Divide by 1/x^2: multiply by x^2", "= x^2/(x(x+1)) = x/(x+1)"), "x/(x+1)"),
                        example("Simplify: (x^(1/2) - x^(-1/2)) / (x-1)", steps("Factor out x^(-1/2) from numerator: x^(-1/2)(x-1)", "= x^(-1/2)(x-1)/(x-1)", "= x^(-1/2) = 1/sqrt(x)"), "1/sqrt(x)")
                    ))
            ),
            takeaways("(a+b)^n != a^n + b^n for n>1", "sqrt(a+b) != sqrt(a)+sqrt(b)", "1/(a+b) != 1/a + 1/b", "Rationalizing numerators is key for calculus limits", "Rewrite radicals as fractional exponents for calculus", "Always simplify complex fractions before proceeding")
        ));
    }

    // ===== Helper methods =====
    private LessonContent lesson(String slug, String title, String sectionNum, String description, String chapter, int lessonNumber, List<Section> sections, List<String> takeaways) {
        return new LessonContent(slug, title, sectionNum, description, chapter, lessonNumber, sections, takeaways);
    }

    private List<Section> sections(Section... secs) {
        return Arrays.asList(secs);
    }

    private Section section(String heading, String explanation, List<WorkedExample> examples) {
        return new Section(heading, explanation, examples);
    }

    private List<WorkedExample> examples(WorkedExample... exs) {
        return Arrays.asList(exs);
    }

    private WorkedExample example(String problem, List<String> steps, String answer) {
        return new WorkedExample(problem, steps, answer);
    }

    private List<String> steps(String... s) {
        return Arrays.asList(s);
    }

    private List<String> takeaways(String... t) {
        return Arrays.asList(t);
    }
}
