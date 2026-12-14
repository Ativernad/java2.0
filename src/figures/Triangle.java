package figures;

public class Triangle extends Figure {
    private final double a;
    private final double b;
    private final double c;

    public Triangle() {
        this(3, 4, 5);
    }

    public Triangle(double a, double b, double c) {
        checkPositive(a);
        checkPositive(b);
        checkPositive(c);
        if (a + b <= c || a + c <= b || b + c <= a) {
            throw new IllegalArgumentException("Трикутник з такими сторонами не існує");
        }
        this.a = a;
        this.b = b;
        this.c = c;
        perimeter = calcPerimeter();
        area = calcArea();
    }

    public double calcPerimeter() {
        return a + b + c;
    }

    /** Формула Герона. */
    public double calcArea() {
        double p = calcPerimeter() / 2;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }

    @Override
    public String toFileString() {
        return "Triangle;" + a + ";" + b + ";" + c;
    }

    @Override
    public String toString() {
        return "Трикутник (" + a + ", " + b + ", " + c + "): " + super.toString();
    }
}
