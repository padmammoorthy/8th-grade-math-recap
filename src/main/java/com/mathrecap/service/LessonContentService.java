package com.mathrecap.service;

import com.mathrecap.model.LessonContent;
import com.mathrecap.model.LessonContent.Section;
import com.mathrecap.model.LessonContent.WorkedExample;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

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

    private void initializeLessons() {
        // Lesson 1: Linear Equations
        lessons.add(new LessonContent(
                "linear-equations",
                "Linear Equations",
                "📈",
                "Learn to solve equations of the form ax + b = c and understand their graphical representation.",
                Arrays.asList(
                        new Section(
                                "Solving One-Variable Linear Equations",
                                "A linear equation in one variable has the form ax + b = c. To solve, isolate x by performing inverse operations on both sides of the equation.",
                                "<svg viewBox=\"0 0 300 200\" xmlns=\"http://www.w3.org/2000/svg\"><rect width=\"300\" height=\"200\" fill=\"#f8f9fa\"/><line x1=\"30\" y1=\"170\" x2=\"280\" y2=\"170\" stroke=\"#333\" stroke-width=\"2\"/><line x1=\"30\" y1=\"20\" x2=\"30\" y2=\"170\" stroke=\"#333\" stroke-width=\"2\"/><line x1=\"30\" y1=\"140\" x2=\"250\" y2=\"40\" stroke=\"#6c5ce7\" stroke-width=\"3\"/><text x=\"255\" y=\"35\" font-size=\"12\" fill=\"#6c5ce7\">y = 2x + 1</text><text x=\"140\" y=\"190\" font-size=\"11\" fill=\"#333\">x</text><text x=\"10\" y=\"95\" font-size=\"11\" fill=\"#333\">y</text></svg>",
                                Arrays.asList(
                                        new WorkedExample(
                                                "Solve: 3x + 7 = 22",
                                                Arrays.asList("Subtract 7 from both sides: 3x = 15", "Divide both sides by 3: x = 5"),
                                                "x = 5"
                                        ),
                                        new WorkedExample(
                                                "Solve: 2(x - 4) = 10",
                                                Arrays.asList("Distribute: 2x - 8 = 10", "Add 8 to both sides: 2x = 18", "Divide by 2: x = 9"),
                                                "x = 9"
                                        )
                                )
                        ),
                        new Section(
                                "Graphing Linear Equations",
                                "A linear equation in two variables (y = mx + b) graphs as a straight line. The slope m tells you the steepness, and b is the y-intercept.",
                                Arrays.asList(
                                        new WorkedExample(
                                                "Graph y = 2x + 1. Find two points.",
                                                Arrays.asList("When x = 0: y = 2(0) + 1 = 1 → point (0, 1)", "When x = 2: y = 2(2) + 1 = 5 → point (2, 5)", "Plot both points and draw a line through them"),
                                                "Line passes through (0,1) and (2,5)"
                                        )
                                )
                        )
                ),
                Arrays.asList(
                        "Always perform the same operation on both sides of the equation",
                        "The slope (m) determines the direction and steepness of the line",
                        "The y-intercept (b) is where the line crosses the y-axis"
                )
        ));

        // Lesson 2: Quadratic Equations
        lessons.add(new LessonContent(
                "quadratic-equations",
                "Quadratic Equations",
                "📊",
                "Explore equations of the form ax² + bx + c = 0 and learn factoring, completing the square, and the quadratic formula.",
                Arrays.asList(
                        new Section(
                                "Factoring Quadratics",
                                "A quadratic equation has the form ax² + bx + c = 0. Factoring means rewriting it as a product of two binomials.",
                                "<svg viewBox=\"0 0 300 200\" xmlns=\"http://www.w3.org/2000/svg\"><rect width=\"300\" height=\"200\" fill=\"#f8f9fa\"/><line x1=\"30\" y1=\"170\" x2=\"280\" y2=\"170\" stroke=\"#333\" stroke-width=\"2\"/><line x1=\"150\" y1=\"20\" x2=\"150\" y2=\"170\" stroke=\"#333\" stroke-width=\"2\"/><path d=\"M 50 30 Q 150 180 250 30\" stroke=\"#e17055\" stroke-width=\"3\" fill=\"none\"/><text x=\"200\" y=\"25\" font-size=\"12\" fill=\"#e17055\">y = x² - 4</text><circle cx=\"100\" cy=\"170\" r=\"4\" fill=\"#00b894\"/><circle cx=\"200\" cy=\"170\" r=\"4\" fill=\"#00b894\"/><text x=\"90\" y=\"190\" font-size=\"10\" fill=\"#00b894\">-2</text><text x=\"195\" y=\"190\" font-size=\"10\" fill=\"#00b894\">2</text></svg>",
                                Arrays.asList(
                                        new WorkedExample(
                                                "Solve: x² - 5x + 6 = 0",
                                                Arrays.asList("Find two numbers that multiply to 6 and add to -5: -2 and -3", "Factor: (x - 2)(x - 3) = 0", "Set each factor to zero: x - 2 = 0 or x - 3 = 0"),
                                                "x = 2 or x = 3"
                                        )
                                )
                        ),
                        new Section(
                                "The Quadratic Formula",
                                "When factoring is difficult, use the quadratic formula: x = (-b ± √(b² - 4ac)) / 2a. The discriminant (b² - 4ac) tells you how many solutions exist.",
                                Arrays.asList(
                                        new WorkedExample(
                                                "Solve: 2x² + 3x - 2 = 0",
                                                Arrays.asList("Identify a=2, b=3, c=-2", "Discriminant: 9 - 4(2)(-2) = 9 + 16 = 25", "x = (-3 ± √25) / 4 = (-3 ± 5) / 4", "x = 2/4 = 0.5 or x = -8/4 = -2"),
                                                "x = 0.5 or x = -2"
                                        )
                                )
                        )
                ),
                Arrays.asList(
                        "A quadratic can have 0, 1, or 2 real solutions depending on the discriminant",
                        "Factoring is fastest when the roots are integers",
                        "The quadratic formula always works for any quadratic equation"
                )
        ));

        // Lesson 3: Trigonometric Ratios
        lessons.add(new LessonContent(
                "trigonometric-ratios",
                "Trigonometric Ratios",
                "📐",
                "Understand sine, cosine, and tangent as ratios of sides in a right triangle.",
                Arrays.asList(
                        new Section(
                                "SOH-CAH-TOA",
                                "In a right triangle, the three primary trig ratios relate an angle to the sides: sin(θ) = opposite/hypotenuse, cos(θ) = adjacent/hypotenuse, tan(θ) = opposite/adjacent.",
                                "<svg viewBox=\"0 0 300 220\" xmlns=\"http://www.w3.org/2000/svg\"><rect width=\"300\" height=\"220\" fill=\"#f8f9fa\"/><polygon points=\"50,180 250,180 250,50\" fill=\"none\" stroke=\"#333\" stroke-width=\"2\"/><rect x=\"240\" y=\"170\" width=\"10\" height=\"10\" fill=\"none\" stroke=\"#333\" stroke-width=\"1\"/><text x=\"130\" y=\"198\" font-size=\"12\" fill=\"#0984e3\">adjacent</text><text x=\"255\" y=\"120\" font-size=\"12\" fill=\"#d63031\">opposite</text><text x=\"120\" y=\"105\" font-size=\"12\" fill=\"#6c5ce7\">hypotenuse</text><text x=\"55\" y=\"175\" font-size=\"14\" fill=\"#333\">θ</text><text x=\"60\" y=\"215\" font-size=\"11\" fill=\"#555\">sin θ = opp/hyp | cos θ = adj/hyp | tan θ = opp/adj</text></svg>",
                                Arrays.asList(
                                        new WorkedExample(
                                                "In a right triangle with angle θ, opposite = 3, hypotenuse = 5. Find sin(θ) and the adjacent side.",
                                                Arrays.asList("sin(θ) = opposite/hypotenuse = 3/5 = 0.6", "Use Pythagorean theorem: adj² + 3² = 5²", "adj² = 25 - 9 = 16, so adj = 4"),
                                                "sin(θ) = 0.6, adjacent = 4"
                                        )
                                )
                        ),
                        new Section(
                                "Finding Missing Sides",
                                "When you know one angle and one side of a right triangle, you can find any other side using the appropriate trig ratio.",
                                Arrays.asList(
                                        new WorkedExample(
                                                "A ladder leans against a wall at 60°. The ladder is 10 m long. How high up the wall does it reach?",
                                                Arrays.asList("The height is opposite to the 60° angle", "sin(60°) = height / 10", "height = 10 × sin(60°) = 10 × 0.866 = 8.66 m"),
                                                "The ladder reaches approximately 8.66 m up the wall"
                                        )
                                )
                        )
                ),
                Arrays.asList(
                        "SOH-CAH-TOA is the mnemonic for remembering trig ratios",
                        "Always identify which sides are opposite, adjacent, and hypotenuse relative to the given angle",
                        "The Pythagorean theorem connects all three sides: a² + b² = c²"
                )
        ));

        // Lesson 4: Polynomials
        lessons.add(new LessonContent(
                "polynomials",
                "Polynomials",
                "🔢",
                "Learn to add, subtract, multiply, and factor polynomial expressions.",
                Arrays.asList(
                        new Section(
                                "Adding and Subtracting Polynomials",
                                "Combine like terms (same variable and exponent) by adding or subtracting their coefficients. Arrange terms in descending order of degree.",
                                Arrays.asList(
                                        new WorkedExample(
                                                "Add: (3x² + 2x - 5) + (x² - 4x + 3)",
                                                Arrays.asList("Group like terms: (3x² + x²) + (2x - 4x) + (-5 + 3)", "Combine: 4x² - 2x - 2"),
                                                "4x² - 2x - 2"
                                        ),
                                        new WorkedExample(
                                                "Subtract: (5x³ - 2x + 1) - (3x³ + x² - 4)",
                                                Arrays.asList("Distribute the negative: 5x³ - 2x + 1 - 3x³ - x² + 4", "Combine like terms: 2x³ - x² - 2x + 5"),
                                                "2x³ - x² - 2x + 5"
                                        )
                                )
                        ),
                        new Section(
                                "Multiplying Polynomials",
                                "Use the distributive property (FOIL for binomials) to multiply each term in one polynomial by every term in the other.",
                                Arrays.asList(
                                        new WorkedExample(
                                                "Multiply: (2x + 3)(x - 4)",
                                                Arrays.asList("First: 2x × x = 2x²", "Outer: 2x × (-4) = -8x", "Inner: 3 × x = 3x", "Last: 3 × (-4) = -12", "Combine: 2x² - 8x + 3x - 12 = 2x² - 5x - 12"),
                                                "2x² - 5x - 12"
                                        )
                                )
                        )
                ),
                Arrays.asList(
                        "Only like terms (same variable and exponent) can be combined",
                        "FOIL works for multiplying two binomials: First, Outer, Inner, Last",
                        "The degree of the product equals the sum of the degrees of the factors"
                )
        ));

        // Lesson 5: Systems of Equations
        lessons.add(new LessonContent(
                "systems-of-equations",
                "Systems of Equations",
                "✖️",
                "Solve systems of two linear equations using substitution and elimination methods.",
                Arrays.asList(
                        new Section(
                                "Substitution Method",
                                "Solve one equation for one variable, then substitute that expression into the other equation. This reduces the system to a single equation with one unknown.",
                                "<svg viewBox=\"0 0 300 200\" xmlns=\"http://www.w3.org/2000/svg\"><rect width=\"300\" height=\"200\" fill=\"#f8f9fa\"/><line x1=\"30\" y1=\"170\" x2=\"280\" y2=\"170\" stroke=\"#333\" stroke-width=\"2\"/><line x1=\"150\" y1=\"20\" x2=\"150\" y2=\"170\" stroke=\"#333\" stroke-width=\"2\"/><line x1=\"40\" y1=\"150\" x2=\"260\" y2=\"40\" stroke=\"#6c5ce7\" stroke-width=\"2.5\"/><line x1=\"40\" y1=\"40\" x2=\"260\" y2=\"150\" stroke=\"#e17055\" stroke-width=\"2.5\"/><circle cx=\"150\" cy=\"95\" r=\"5\" fill=\"#00b894\"/><text x=\"158\" y=\"90\" font-size=\"11\" fill=\"#00b894\">(2, 3)</text><text x=\"230\" y=\"35\" font-size=\"10\" fill=\"#6c5ce7\">y = -x + 5</text><text x=\"220\" y=\"160\" font-size=\"10\" fill=\"#e17055\">y = x + 1</text></svg>",
                                Arrays.asList(
                                        new WorkedExample(
                                                "Solve: y = 2x + 1 and 3x + y = 11",
                                                Arrays.asList("Substitute y = 2x + 1 into the second equation", "3x + (2x + 1) = 11", "5x + 1 = 11 → 5x = 10 → x = 2", "Substitute back: y = 2(2) + 1 = 5"),
                                                "x = 2, y = 5"
                                        )
                                )
                        ),
                        new Section(
                                "Elimination Method",
                                "Add or subtract equations to eliminate one variable. You may need to multiply one or both equations by a constant first.",
                                Arrays.asList(
                                        new WorkedExample(
                                                "Solve: 2x + 3y = 12 and 4x - 3y = 6",
                                                Arrays.asList("Add both equations (y terms cancel): 6x = 18", "x = 3", "Substitute into first equation: 2(3) + 3y = 12", "6 + 3y = 12 → 3y = 6 → y = 2"),
                                                "x = 3, y = 2"
                                        )
                                )
                        )
                ),
                Arrays.asList(
                        "The solution to a system is the point where the lines intersect",
                        "Use substitution when one variable is already isolated",
                        "Use elimination when coefficients are easy to cancel"
                )
        ));
    }
}
