package com.mathrecap.config;

import com.mathrecap.model.Question;
import com.mathrecap.repository.QuestionRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@Order(1)
public class DataLoader implements CommandLineRunner {

    private final QuestionRepository questionRepository;

    public DataLoader(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    private Question q(String text, String a, String b, String c, String d, String correct, String hint, int lesson, String lessonTitle, String topic, String category) {
        return new Question(text, a, b, c, d, correct, hint, lesson, lessonTitle, topic, category);
    }

    @Override
    public void run(String... args) {
        if (questionRepository.count() > 0) return;
        List<Question> all = new ArrayList<>();
        all.addAll(algebraQuestions());
        all.addAll(trigQuestions());
        questionRepository.saveAll(all);
    }

    private List<Question> algebraQuestions() {
        return List.of(
            // Lesson 1 - Linear Equations
            q("Solve: 5x - 3 = 2x + 9", "x = 2", "x = 3", "x = 4", "x = 6", "C", "Subtract 2x: 3x-3=9. Add 3: 3x=12. Divide: x=4.", 1, "Linear Equations", "Algebra", "ALGEBRA"),
            q("Solve: 3(2x + 1) = 21", "x = 2", "x = 3", "x = 4", "x = 5", "B", "Distribute: 6x+3=21. Subtract 3: 6x=18. x=3.", 1, "Linear Equations", "Algebra", "ALGEBRA"),
            q("Find the slope of 4x - 2y = 8", "2", "-2", "4", "-4", "A", "Solve for y: y=2x-4. Slope is coefficient of x: m=2.", 1, "Linear Equations", "Algebra", "ALGEBRA"),
            q("A line passes through (1,3) and (3,7). Find the slope.", "1", "2", "3", "4", "B", "m=(7-3)/(3-1)=4/2=2.", 1, "Linear Equations", "Algebra", "ALGEBRA"),
            q("Solve: (x+2)/3 = 5", "x = 13", "x = 15", "x = 17", "x = 11", "A", "Multiply by 3: x+2=15. Subtract 2: x=13.", 1, "Linear Equations", "Algebra", "ALGEBRA"),
            // Lesson 2 - Quadratic Equations
            q("Solve: x² - 9 = 0", "x = ±3", "x = ±9", "x = 3", "x = 9", "A", "x²=9, so x=±√9=±3.", 2, "Quadratic Equations", "Algebra", "ALGEBRA"),
            q("Factor: x² + 5x + 6", "(x+2)(x+3)", "(x+1)(x+6)", "(x-2)(x-3)", "(x+2)(x-3)", "A", "Find two numbers that multiply to 6 and add to 5: 2 and 3.", 2, "Quadratic Equations", "Algebra", "ALGEBRA"),
            q("Solve: x² - 7x + 12 = 0", "x=3,4", "x=2,6", "x=1,12", "x=-3,-4", "A", "Factor: (x-3)(x-4)=0. x=3 or x=4.", 2, "Quadratic Equations", "Algebra", "ALGEBRA"),
            q("What is the discriminant of 2x²+3x-5=0?", "49", "41", "-31", "9", "A", "b²-4ac=9-4(2)(-5)=9+40=49.", 2, "Quadratic Equations", "Algebra", "ALGEBRA"),
            q("The vertex of y=x²-4x+3 is at:", "(2,-1)", "(2,1)", "(-2,-1)", "(4,3)", "A", "x=-b/2a=4/2=2. y=4-8+3=-1. Vertex (2,-1).", 2, "Quadratic Equations", "Algebra", "ALGEBRA"),
            // Lesson 3 - Polynomials
            q("Simplify: (3x²+2x-1)+(x²-4x+5)", "4x²-2x+4", "4x²+6x+4", "2x²-2x+4", "4x²-2x-4", "A", "Combine like terms: 3x²+x²=4x², 2x-4x=-2x, -1+5=4.", 3, "Polynomials", "Algebra", "ALGEBRA"),
            q("Multiply: (x+3)(x-5)", "x²-2x-15", "x²+2x-15", "x²-8x-15", "x²-2x+15", "A", "FOIL: x²-5x+3x-15=x²-2x-15.", 3, "Polynomials", "Algebra", "ALGEBRA"),
            q("What is the degree of 5x⁴-3x²+7?", "2", "3", "4", "5", "C", "The highest exponent is 4.", 3, "Polynomials", "Algebra", "ALGEBRA"),
            q("Expand: (2x-1)²", "4x²-4x+1", "4x²-2x+1", "4x²+4x+1", "2x²-2x+1", "A", "(2x-1)²=4x²-4x+1.", 3, "Polynomials", "Algebra", "ALGEBRA"),
            q("Divide: (x³-8) ÷ (x-2)", "x²+2x+4", "x²-2x+4", "x²+4", "x²-4", "A", "Factor as difference of cubes or use long division.", 3, "Polynomials", "Algebra", "ALGEBRA"),
            // Lesson 4 - Rational Expressions
            q("Simplify: (x²-4)/(x+2)", "x-2", "x+2", "x²-2", "(x-2)²", "A", "Factor numerator: (x+2)(x-2)/(x+2)=x-2.", 4, "Rational Expressions", "Algebra", "ALGEBRA"),
            q("Add: 1/x + 1/(x+1)", "(2x+1)/(x²+x)", "2/(2x+1)", "1/(x²+x)", "2x/(x+1)", "A", "LCD=x(x+1). (x+1+x)/(x²+x)=(2x+1)/(x²+x).", 4, "Rational Expressions", "Algebra", "ALGEBRA"),
            q("Solve: 2/x = 6", "x = 1/3", "x = 3", "x = 12", "x = 1/6", "A", "Multiply both sides by x: 2=6x. x=2/6=1/3.", 4, "Rational Expressions", "Algebra", "ALGEBRA"),
            q("Simplify: (x²-9)/(x²-x-6)", "(x+3)/(x+2)", "(x-3)/(x+2)", "(x+3)/(x-3)", "(x-3)/(x-2)", "A", "Factor: (x+3)(x-3)/((x-3)(x+2))=(x+3)/(x+2).", 4, "Rational Expressions", "Algebra", "ALGEBRA"),
            q("What value makes x/(x-3) undefined?", "x = 0", "x = 3", "x = -3", "x = 1", "B", "Denominator=0 when x-3=0, so x=3.", 4, "Rational Expressions", "Algebra", "ALGEBRA"),
            // Lesson 5 - Systems of Equations
            q("Solve: x+y=7, x-y=3", "(5,2)", "(4,3)", "(3,4)", "(6,1)", "A", "Add equations: 2x=10, x=5. Then y=7-5=2.", 5, "Systems of Equations", "Algebra", "ALGEBRA"),
            q("Solve: 2x+3y=12, x=y+1", "(3,2)", "(2,3)", "(4,1)", "(1,4)", "A", "Substitute: 2(y+1)+3y=12. 5y+2=12. y=2, x=3.", 5, "Systems of Equations", "Algebra", "ALGEBRA"),
            q("How many solutions: y=2x+1, y=2x+5?", "0", "1", "2", "Infinite", "A", "Same slope, different intercepts = parallel = no solution.", 5, "Systems of Equations", "Algebra", "ALGEBRA"),
            q("Solve: 3x-y=5, 6x-2y=10", "No solution", "(5,10)", "Infinite solutions", "(1,-2)", "C", "Second equation is 2× the first. Same line = infinite solutions.", 5, "Systems of Equations", "Algebra", "ALGEBRA"),
            q("Solve: x+2y=8, 3x-y=3", "(2,3)", "(3,2)", "(1,3.5)", "(4,2)", "A", "From 2nd: y=3x-3. Sub: x+2(3x-3)=8. 7x=14. x=2, y=3.", 5, "Systems of Equations", "Algebra", "ALGEBRA")
        );
    }

    private List<Question> trigQuestions() {
        return List.of(
            // Lesson 16 - Trigonometric Ratios
            q("In a right triangle, if opposite=5 and hypotenuse=13, find sin(θ).", "5/13", "12/13", "5/12", "13/5", "A", "sin(θ)=opposite/hypotenuse=5/13.", 16, "Trigonometric Ratios", "Trigonometry", "TRIGONOMETRY"),
            q("If cos(θ)=4/5, find tan(θ).", "3/4", "4/3", "3/5", "5/3", "A", "adj=4, hyp=5, opp=3 (Pythagorean). tan=opp/adj=3/4.", 16, "Trigonometric Ratios", "Trigonometry", "TRIGONOMETRY"),
            q("A ladder 10m long leans at 60° to the ground. Height reached?", "5m", "5√3 m", "10√3 m", "8m", "B", "sin(60°)=h/10. h=10×(√3/2)=5√3.", 16, "Trigonometric Ratios", "Trigonometry", "TRIGONOMETRY"),
            q("If tan(θ)=1, what is θ?", "30°", "45°", "60°", "90°", "B", "tan(45°)=1.", 16, "Trigonometric Ratios", "Trigonometry", "TRIGONOMETRY"),
            q("In a 30-60-90 triangle with hypotenuse 8, find the shorter leg.", "4", "4√3", "8√3", "2", "A", "Shorter leg = hypotenuse/2 = 8/2 = 4.", 16, "Trigonometric Ratios", "Trigonometry", "TRIGONOMETRY"),
            // Lesson 17 - Unit Circle
            q("What is cos(0°)?", "0", "1", "-1", "1/2", "B", "On the unit circle, cos(0°)=1.", 17, "Unit Circle", "Trigonometry", "TRIGONOMETRY"),
            q("What is sin(90°)?", "0", "1", "-1", "1/2", "B", "On the unit circle, sin(90°)=1.", 17, "Unit Circle", "Trigonometry", "TRIGONOMETRY"),
            q("What is cos(180°)?", "0", "1", "-1", "1/2", "C", "cos(180°)=-1.", 17, "Unit Circle", "Trigonometry", "TRIGONOMETRY"),
            q("In which quadrant is sin positive and cos negative?", "I", "II", "III", "IV", "B", "Quadrant II: sin+, cos-.", 17, "Unit Circle", "Trigonometry", "TRIGONOMETRY"),
            q("What is tan(90°)?", "0", "1", "Undefined", "-1", "C", "tan(90°)=sin(90°)/cos(90°)=1/0=undefined.", 17, "Unit Circle", "Trigonometry", "TRIGONOMETRY"),
            // Lesson 18 - Trig Identities
            q("Simplify: sin²θ + cos²θ", "0", "1", "2", "sin(2θ)", "B", "Pythagorean identity: sin²θ+cos²θ=1.", 18, "Trig Identities", "Trigonometry", "TRIGONOMETRY"),
            q("Which equals tan(θ)?", "sin/cos", "cos/sin", "1/sin", "1/cos", "A", "tan(θ)=sin(θ)/cos(θ).", 18, "Trig Identities", "Trigonometry", "TRIGONOMETRY"),
            q("Simplify: 1 - sin²θ", "cos²θ", "sin²θ", "tan²θ", "1", "A", "From sin²θ+cos²θ=1: cos²θ=1-sin²θ.", 18, "Trig Identities", "Trigonometry", "TRIGONOMETRY"),
            q("What is sec(θ)?", "1/sin(θ)", "1/cos(θ)", "1/tan(θ)", "sin(θ)/cos(θ)", "B", "sec(θ)=1/cos(θ).", 18, "Trig Identities", "Trigonometry", "TRIGONOMETRY"),
            q("Simplify: tan²θ + 1", "sec²θ", "csc²θ", "cos²θ", "sin²θ", "A", "Pythagorean identity: tan²θ+1=sec²θ.", 18, "Trig Identities", "Trigonometry", "TRIGONOMETRY"),
            // Lesson 19 - Law of Sines
            q("In triangle ABC, a=8, A=30°, B=45°. Find b.", "8√2", "4√2", "8", "4", "A", "a/sinA=b/sinB. 8/sin30°=b/sin45°. 16=b/(√2/2). b=8√2.", 19, "Law of Sines", "Trigonometry", "TRIGONOMETRY"),
            q("The Law of Sines states:", "a/sinA = b/sinB = c/sinC", "a²=b²+c²-2bc·cosA", "sinA/a = cosB/b", "a·sinB = b·sinA", "A", "Law of Sines: a/sinA=b/sinB=c/sinC.", 19, "Law of Sines", "Trigonometry", "TRIGONOMETRY"),
            q("When is the Law of Sines used?", "When you know 2 sides and included angle", "When you know 2 angles and a side", "Only for right triangles", "Only for obtuse triangles", "B", "Use Law of Sines with AAS or ASA.", 19, "Law of Sines", "Trigonometry", "TRIGONOMETRY"),
            q("In a triangle, A=40°, B=60°, a=10. Find b.", "13.47", "12.86", "15.32", "11.55", "A", "b=a·sinB/sinA=10·sin60°/sin40°≈10·0.866/0.643≈13.47.", 19, "Law of Sines", "Trigonometry", "TRIGONOMETRY"),
            q("Can the Law of Sines produce an ambiguous case?", "Yes, with SSA", "No, never", "Only with right triangles", "Only with obtuse angles", "A", "SSA can give 0, 1, or 2 triangles (ambiguous case).", 19, "Law of Sines", "Trigonometry", "TRIGONOMETRY"),
            // Lesson 20 - Law of Cosines
            q("Find c if a=5, b=7, C=60°.", "√39", "√109", "6.24", "8.12", "A", "c²=25+49-2(5)(7)cos60°=74-35=39. c=√39.", 20, "Law of Cosines", "Trigonometry", "TRIGONOMETRY"),
            q("The Law of Cosines is:", "c²=a²+b²-2ab·cosC", "c=a+b-2ab", "c²=a²+b²+2ab·cosC", "c=a²+b²", "A", "c²=a²+b²-2ab·cosC.", 20, "Law of Cosines", "Trigonometry", "TRIGONOMETRY"),
            q("When do you use Law of Cosines?", "ASA", "SAS or SSS", "AAS", "Only right triangles", "B", "Use with SAS (2 sides + included angle) or SSS (all 3 sides).", 20, "Law of Cosines", "Trigonometry", "TRIGONOMETRY"),
            q("Find angle A if a=8, b=5, c=7.", "≈82°", "≈75°", "≈90°", "≈60°", "A", "cosA=(25+49-64)/(2·5·7)=10/70≈0.143. A≈82°.", 20, "Law of Cosines", "Trigonometry", "TRIGONOMETRY"),
            q("If C=90° in the Law of Cosines, it becomes:", "Pythagorean theorem", "Law of Sines", "Distance formula", "Heron's formula", "A", "cos90°=0, so c²=a²+b² (Pythagorean theorem).", 20, "Law of Cosines", "Trigonometry", "TRIGONOMETRY")
        );
    }
}
