package figures;

public class Rhombus extends Figure {
    private final double d1;
    private final double d2;

    public Rhombus() {
        this(6, 8);
    }

    public Rhombus(double d1, double d2) {
        checkPositive(d1);
        checkPositive(d2);
        this.d1 = d1;
        this.d2 = d2;
        area = calcArea();
        perimeter = calcPerimeter();
    }

    public double calcArea() {
        return d1 * d2 / 2;
    }

    /** Сторона ромба — гіпотенуза з половин діагоналей. */
    public double calcPerimeter() {
        return 4 * Math.hypot(d1 / 2, d2 / 2);
    }

    @Override
    public String toFileString() {
        return "Rhombus;" + d1 + ";" + d2;
    }

    @Override
    public String toString() {
        return "Ромб (d1 = " + d1 + ", d2 = " + d2 + "): " + super.toString();
    }
}
