package com.mathrecap.config;

import com.mathrecap.model.Test;
import com.mathrecap.model.TestQuestion;
import com.mathrecap.repository.TestRepository;
import com.mathrecap.repository.TestQuestionRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@Order(2)
public class TestDataLoader implements CommandLineRunner {

    private final TestRepository testRepository;
    private final TestQuestionRepository testQuestionRepository;

    public TestDataLoader(TestRepository testRepository, TestQuestionRepository testQuestionRepository) {
        this.testRepository = testRepository;
        this.testQuestionRepository = testQuestionRepository;
    }

    private TestQuestion tq(Long tid, String text, String a, String b, String c, String d, String correct, String hint, String topic, int lesson) {
        return new TestQuestion(tid, text, a, b, c, d, correct, hint, topic, lesson);
    }

    @Override
    public void run(String... args) {
        if (testRepository.count() > 0) return;

        Test ae = testRepository.save(new Test("Algebra Basics", Test.Difficulty.EASY, "algebra", "Fundamental algebra: solving simple equations and expressions."));
        Test am = testRepository.save(new Test("Algebra Intermediate", Test.Difficulty.MEDIUM, "algebra", "Multi-step equations, systems, and factoring."));
        Test ah = testRepository.save(new Test("Algebra Advanced", Test.Difficulty.HARD, "algebra", "Complex polynomials, rational expressions, and advanced systems."));
        Test ae2 = testRepository.save(new Test("Algebra Mixed Review", Test.Difficulty.EASY, "algebra", "Review of basic algebra concepts."));
        Test am2 = testRepository.save(new Test("Algebra Problem Solving", Test.Difficulty.MEDIUM, "algebra", "Word problems and applied algebra."));
        Test ah2 = testRepository.save(new Test("Algebra Challenge", Test.Difficulty.HARD, "algebra", "Competition-level algebra problems."));

        Test te = testRepository.save(new Test("Trig Fundamentals", Test.Difficulty.EASY, "trigonometry", "Basic trig ratios and right triangle problems."));
        Test tm = testRepository.save(new Test("Trig Intermediate", Test.Difficulty.MEDIUM, "trigonometry", "Unit circle, identities, and graphing."));
        Test th = testRepository.save(new Test("Trig Advanced", Test.Difficulty.HARD, "trigonometry", "Law of Sines/Cosines, complex identities."));
        Test te2 = testRepository.save(new Test("Trig Applications", Test.Difficulty.EASY, "trigonometry", "Real-world trig applications."));
        Test tm2 = testRepository.save(new Test("Trig Problem Solving", Test.Difficulty.MEDIUM, "trigonometry", "Multi-step trig problems."));
        Test th2 = testRepository.save(new Test("Trig Challenge", Test.Difficulty.HARD, "trigonometry", "Advanced trig and proofs."));

        List<TestQuestion> all = new ArrayList<>();
        all.addAll(List.of(
            tq(ae.getId(), "Solve: x + 7 = 12", "x=4", "x=5", "x=6", "x=19", "B", "Subtract 7: x=5.", "Algebra", 1),
            tq(ae.getId(), "Solve: 3x = 18", "x=3", "x=6", "x=9", "x=15", "B", "Divide by 3: x=6.", "Algebra", 1),
            tq(ae.getId(), "Simplify: 2x + 3x", "5x", "6x", "5x²", "6", "A", "Combine like terms: 5x.", "Algebra", 3),
            tq(ae.getId(), "Evaluate 2x+1 when x=3", "5", "6", "7", "8", "C", "2(3)+1=7.", "Algebra", 1),
            tq(ae.getId(), "Solve: x/4 = 3", "x=7", "x=12", "x=3/4", "x=1", "B", "Multiply by 4: x=12.", "Algebra", 1),
            tq(ae.getId(), "What is 3²?", "6", "9", "12", "27", "B", "3²=3×3=9.", "Algebra", 8),
            tq(ae.getId(), "Factor: x²-4", "(x-2)(x+2)", "(x-4)(x+1)", "x(x-4)", "(x-2)²", "A", "Difference of squares: a²-b²=(a-b)(a+b).", "Algebra", 11),
            tq(ae.getId(), "Solve: 2x-1=9", "x=4", "x=5", "x=10", "x=8", "B", "Add 1: 2x=10. Divide: x=5.", "Algebra", 1),
            tq(ae.getId(), "Simplify: (x³)(x²)", "x⁵", "x⁶", "x¹", "2x⁵", "A", "Add exponents: x³⁺²=x⁵.", "Algebra", 8),
            tq(ae.getId(), "What is √49?", "6", "7", "8", "9", "B", "7×7=49, so √49=7.", "Algebra", 9)
        ));
        all.addAll(List.of(
            tq(am.getId(), "Solve: 4(x-2)+3=15", "x=4", "x=5", "x=3", "x=6", "B", "4x-8+3=15. 4x-5=15. 4x=20. x=5.", "Algebra", 1),
            tq(am.getId(), "Factor: x²+7x+12", "(x+3)(x+4)", "(x+2)(x+6)", "(x+1)(x+12)", "(x+4)(x+3)", "A", "3×4=12, 3+4=7.", "Algebra", 11),
            tq(am.getId(), "Solve: x²-5x+6=0", "x=2,3", "x=1,6", "x=-2,-3", "x=2,-3", "A", "Factor: (x-2)(x-3)=0.", "Algebra", 2),
            tq(am.getId(), "Solve the system: x+y=10, 2x-y=5", "(5,5)", "(4,6)", "(3,7)", "(6,4)", "A", "Add: 3x=15, x=5, y=5.", "Algebra", 5),
            tq(am.getId(), "Simplify: (2x+3)(x-4)", "2x²-5x-12", "2x²+5x-12", "2x²-8x+3", "2x²-x-12", "A", "FOIL: 2x²-8x+3x-12=2x²-5x-12.", "Algebra", 3),
            tq(am.getId(), "Solve: |x-3|=7", "x=10,-4", "x=10,4", "x=-10,4", "x=4,-10", "A", "x-3=7→x=10 or x-3=-7→x=-4.", "Algebra", 10),
            tq(am.getId(), "Simplify: (x²-9)/(x-3)", "x+3", "x-3", "x²-3", "9/(x-3)", "A", "Factor: (x-3)(x+3)/(x-3)=x+3.", "Algebra", 4),
            tq(am.getId(), "Solve: 2^x = 16", "x=2", "x=3", "x=4", "x=8", "C", "2⁴=16, so x=4.", "Algebra", 8),
            tq(am.getId(), "Find the 10th term: 3,7,11,15,...", "39", "43", "41", "37", "A", "a₁₀=3+(10-1)(4)=3+36=39.", "Algebra", 12),
            tq(am.getId(), "Solve: 3x+2>14", "x>4", "x>3", "x>5", "x<4", "A", "3x>12, x>4.", "Algebra", 6)
        ));
        all.addAll(List.of(
            tq(ah.getId(), "Solve: x³-8=0", "x=2", "x=-2", "x=4", "x=8", "A", "x³=8, x=∛8=2.", "Algebra", 3),
            tq(ah.getId(), "If f(x)=x²-3x+2, find f(5)", "12", "10", "8", "15", "A", "25-15+2=12.", "Algebra", 7),
            tq(ah.getId(), "Solve: log₂(x)=5", "x=10", "x=25", "x=32", "x=64", "C", "2⁵=32.", "Algebra", 15),
            tq(ah.getId(), "Simplify: (3+2i)(1-i)", "5-i", "1+5i", "5+i", "1-i", "A", "3-3i+2i-2i²=3-i+2=5-i.", "Algebra", 14),
            tq(ah.getId(), "Find the sum: Σ(k=1 to 5) 2k", "20", "30", "25", "15", "B", "2+4+6+8+10=30.", "Algebra", 12),
            tq(ah.getId(), "Solve: x⁴-5x²+4=0", "x=±1,±2", "x=±1,±4", "x=±2,±3", "x=1,4", "A", "Let u=x²: u²-5u+4=0. (u-1)(u-4)=0. x²=1,4. x=±1,±2.", "Algebra", 2),
            tq(ah.getId(), "Divide: (2x³+x²-5x+2)÷(x+2)", "2x²-3x+1", "2x²+3x-1", "2x²-x+1", "x²-3x+1", "A", "Use synthetic or long division.", "Algebra", 3),
            tq(ah.getId(), "Solve: 3/(x-1) + 2/(x+1) = 1", "x=5±√17)/2", "x=3", "x=5", "x=(5±√17)/2", "D", "Multiply by (x-1)(x+1): 3(x+1)+2(x-1)=x²-1. 5x+1=x²-1. x²-5x-2=0.", "Algebra", 4),
            tq(ah.getId(), "What is the inverse of f(x)=2x+3?", "f⁻¹(x)=(x-3)/2", "f⁻¹(x)=2x-3", "f⁻¹(x)=(x+3)/2", "f⁻¹(x)=x/2+3", "A", "y=2x+3. Swap: x=2y+3. y=(x-3)/2.", "Algebra", 7),
            tq(ah.getId(), "Solve: 2ˣ⁺¹=8ˣ⁻¹", "x=2", "x=3", "x=4", "x=5", "A", "2ˣ⁺¹=2³⁽ˣ⁻¹⁾. x+1=3x-3. 4=2x. x=2.", "Algebra", 8)
        ));
        // Trig tests
        all.addAll(List.of(
            tq(te.getId(), "sin(30°)=?", "1/2", "√2/2", "√3/2", "1", "A", "sin(30°)=1/2.", "Trigonometry", 16),
            tq(te.getId(), "cos(60°)=?", "1/2", "√2/2", "√3/2", "0", "A", "cos(60°)=1/2.", "Trigonometry", 17),
            tq(te.getId(), "tan(45°)=?", "0", "1", "√3", "Undefined", "B", "tan(45°)=1.", "Trigonometry", 16),
            tq(te.getId(), "If opp=6, hyp=10, find sin(θ)", "3/5", "4/5", "3/4", "5/6", "A", "sin=opp/hyp=6/10=3/5.", "Trigonometry", 16),
            tq(te.getId(), "What is the reciprocal of sin?", "cos", "tan", "csc", "sec", "C", "csc(θ)=1/sin(θ).", "Trigonometry", 18),
            tq(te.getId(), "Convert 180° to radians", "π", "2π", "π/2", "3π/2", "A", "180°=π radians.", "Trigonometry", 24),
            tq(te.getId(), "sin(0°)=?", "0", "1", "-1", "1/2", "A", "sin(0°)=0.", "Trigonometry", 17),
            tq(te.getId(), "cos(90°)=?", "0", "1", "-1", "1/2", "A", "cos(90°)=0.", "Trigonometry", 17),
            tq(te.getId(), "In a 45-45-90 triangle, if leg=5, hypotenuse=?", "5√2", "10", "5√3", "5/√2", "A", "hyp=leg×√2=5√2.", "Trigonometry", 16),
            tq(te.getId(), "What quadrant has both sin and cos positive?", "I", "II", "III", "IV", "A", "Quadrant I: all positive.", "Trigonometry", 17)
        ));
        all.addAll(List.of(
            tq(tm.getId(), "Simplify: sin²θ+cos²θ", "0", "1", "2sinθ", "sin(2θ)", "B", "Pythagorean identity.", "Trigonometry", 18),
            tq(tm.getId(), "Period of y=sin(2x)?", "π", "2π", "π/2", "4π", "A", "Period=2π/|b|=2π/2=π.", "Trigonometry", 26),
            tq(tm.getId(), "Amplitude of y=3cos(x)?", "1", "2", "3", "6", "C", "Amplitude=|a|=3.", "Trigonometry", 26),
            tq(tm.getId(), "sin(π/6)=?", "1/2", "√3/2", "√2/2", "1", "A", "π/6=30°. sin(30°)=1/2.", "Trigonometry", 24),
            tq(tm.getId(), "cos(2π/3)=?", "1/2", "-1/2", "√3/2", "-√3/2", "B", "2π/3=120°. cos(120°)=-1/2.", "Trigonometry", 17),
            tq(tm.getId(), "Solve: 2sin(x)=1, 0≤x<2π", "π/6, 5π/6", "π/3, 2π/3", "π/4, 3π/4", "0, π", "A", "sin(x)=1/2. x=π/6 or 5π/6.", "Trigonometry", 23),
            tq(tm.getId(), "What is arcsin(1)?", "0", "π/4", "π/2", "π", "C", "sin(π/2)=1, so arcsin(1)=π/2.", "Trigonometry", 22),
            tq(tm.getId(), "Simplify: 1+tan²θ", "sec²θ", "csc²θ", "cos²θ", "2", "A", "Pythagorean identity: 1+tan²θ=sec²θ.", "Trigonometry", 18),
            tq(tm.getId(), "Phase shift of y=sin(x-π/3)?", "π/3 right", "π/3 left", "π/3 up", "π/3 down", "A", "y=sin(x-c): shift c units right.", "Trigonometry", 27),
            tq(tm.getId(), "tan(π/4)=?", "0", "1", "√3", "Undefined", "B", "tan(45°)=tan(π/4)=1.", "Trigonometry", 16)
        ));
        all.addAll(List.of(
            tq(th.getId(), "Use Law of Cosines: a=7, b=9, C=60°. Find c.", "√67", "8", "√73", "√79", "C", "c²=49+81-2(7)(9)(0.5)=130-63=67... Actually c²=49+81-63=67. c=√67. Let me recheck: 2(7)(9)cos60°=63. c²=130-63=67.", "Trigonometry", 20),
            tq(th.getId(), "sin(2θ)=?", "2sinθcosθ", "sin²θ-cos²θ", "2sinθ", "sinθ+cosθ", "A", "Double angle: sin(2θ)=2sinθcosθ.", "Trigonometry", 28),
            tq(th.getId(), "cos(2θ)=?", "cos²θ-sin²θ", "2cosθ", "cosθ-sinθ", "1-sinθ", "A", "Double angle: cos(2θ)=cos²θ-sin²θ.", "Trigonometry", 28),
            tq(th.getId(), "Find area of triangle: a=5, b=8, C=30°", "10", "20", "15", "40", "A", "Area=½ab·sinC=½(5)(8)(0.5)=10.", "Trigonometry", 20),
            tq(th.getId(), "Solve: cos²x-sin²x=0, 0≤x<2π", "π/4, 3π/4, 5π/4, 7π/4", "0, π", "π/2, 3π/2", "π/6, 5π/6", "A", "cos(2x)=0. 2x=π/2,3π/2,5π/2,7π/2. x=π/4,3π/4,5π/4,7π/4.", "Trigonometry", 23),
            tq(th.getId(), "Convert (3, π/4) from polar to rectangular.", "(3√2/2, 3√2/2)", "(3, 3)", "(3/2, 3/2)", "(√3, 1)", "A", "x=3cos(π/4)=3√2/2, y=3sin(π/4)=3√2/2.", "Trigonometry", 30),
            tq(th.getId(), "sin(A+B)=?", "sinAcosB+cosAsinB", "sinAsinB+cosAcosB", "sinA+sinB", "cosAcosB-sinAsinB", "A", "Sum formula: sin(A+B)=sinAcosB+cosAsinB.", "Trigonometry", 18),
            tq(th.getId(), "If sinθ=3/5 and θ is in QI, find cos(2θ).", "7/25", "-7/25", "24/25", "-24/25", "A", "cosθ=4/5. cos(2θ)=cos²θ-sin²θ=16/25-9/25=7/25.", "Trigonometry", 28),
            tq(th.getId(), "Solve: 2sin²x-sinx-1=0", "x=π/2,7π/6,11π/6", "x=0,π", "x=π/3,5π/3", "x=π/4,3π/4", "A", "Factor: (2sinx+1)(sinx-1)=0. sinx=-1/2 or sinx=1.", "Trigonometry", 23),
            tq(th.getId(), "What is the period of y=tan(x)?", "π", "2π", "π/2", "4π", "A", "tan has period π.", "Trigonometry", 21)
        ));
        // Remaining easy/medium/hard tests with shorter question sets
        all.addAll(List.of(
            tq(ae2.getId(), "Solve: x-5=8", "x=3", "x=13", "x=-3", "x=40", "B", "Add 5: x=13.", "Algebra", 1),
            tq(ae2.getId(), "Simplify: 4x-x", "3x", "4", "3", "5x", "A", "4x-1x=3x.", "Algebra", 3),
            tq(ae2.getId(), "Solve: 2x+6=0", "x=3", "x=-3", "x=6", "x=-6", "B", "2x=-6, x=-3.", "Algebra", 1),
            tq(ae2.getId(), "What is (-3)²?", "-9", "9", "-6", "6", "B", "(-3)²=(-3)(-3)=9.", "Algebra", 8),
            tq(ae2.getId(), "Solve: x²=25", "x=5", "x=-5", "x=±5", "x=12.5", "C", "x=±√25=±5.", "Algebra", 2),
            tq(am2.getId(), "A number doubled plus 5 equals 17. Find it.", "6", "7", "8", "11", "A", "2n+5=17. 2n=12. n=6.", "Algebra", 1),
            tq(am2.getId(), "The sum of 3 consecutive integers is 42. Find the smallest.", "12", "13", "14", "15", "B", "n+(n+1)+(n+2)=42. 3n+3=42. n=13.", "Algebra", 5),
            tq(am2.getId(), "A rectangle has perimeter 30 and length 9. Width?", "6", "7", "12", "21", "A", "2(9+w)=30. 9+w=15. w=6.", "Algebra", 1),
            tq(ah2.getId(), "Solve: |2x-5|≤3", "1≤x≤4", "x≤1 or x≥4", "-1≤x≤4", "1≤x≤3", "A", "-3≤2x-5≤3. 2≤2x≤8. 1≤x≤4.", "Algebra", 6),
            tq(ah2.getId(), "If f(x)=x²+1 and g(x)=2x, find f(g(3)).", "37", "19", "13", "49", "A", "g(3)=6. f(6)=36+1=37.", "Algebra", 7)
        ));
        all.addAll(List.of(
            tq(te2.getId(), "A tree casts a 12m shadow. Angle of elevation is 40°. Height?", "≈10.1m", "≈14.3m", "≈8.5m", "≈15.6m", "A", "tan(40°)=h/12. h=12×tan(40°)≈12×0.839≈10.1.", "Trigonometry", 16),
            tq(te2.getId(), "A ramp rises 3m over 12m horizontal. Angle?", "≈14°", "≈25°", "≈30°", "≈45°", "A", "tan(θ)=3/12=0.25. θ≈14°.", "Trigonometry", 16),
            tq(te2.getId(), "From 50m away, angle of elevation to a building top is 60°. Height?", "≈86.6m", "≈50m", "≈100m", "≈25m", "A", "tan(60°)=h/50. h=50√3≈86.6.", "Trigonometry", 16),
            tq(tm2.getId(), "Verify: sin(60°)cos(30°)+cos(60°)sin(30°)=sin(90°)", "True", "False", "Only if x>0", "Undefined", "A", "sin(A+B)=sinAcosB+cosAsinB. sin(60°+30°)=sin(90°)=1. ✓", "Trigonometry", 18),
            tq(tm2.getId(), "Find exact value: cos(75°)", "(√6-√2)/4", "(√6+√2)/4", "√3/4", "1/4", "A", "cos(45°+30°)=cos45cos30-sin45sin30=(√2/2)(√3/2)-(√2/2)(1/2)=(√6-√2)/4.", "Trigonometry", 18),
            tq(th2.getId(), "Prove: (1-cos²θ)/sinθ = sinθ", "Use sin²θ=1-cos²θ", "Use cos²θ=1-sin²θ", "Use tanθ", "Cannot prove", "A", "LHS=(sin²θ)/sinθ=sinθ=RHS. ✓", "Trigonometry", 18),
            tq(th2.getId(), "Solve: sin(2x)=cos(x), 0≤x<2π", "π/6,π/2,5π/6,3π/2", "0,π/3,π", "π/4,3π/4", "π/2 only", "A", "2sinxcosx=cosx. cosx(2sinx-1)=0. cosx=0 or sinx=1/2.", "Trigonometry", 23)
        ));

        testQuestionRepository.saveAll(all);
    }
}
