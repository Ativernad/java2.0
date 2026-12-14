package figures;

public class Circle extends Figure {
    private final double radius;

    public Circle() {
        this(1);
    }

    public Circle(double radius) {
        checkPositive(radius);
        this.radius = radius;
        area = calcArea();
        perimeter = calcLength();
    }

    public double calcArea() {
        return Math.PI * radius * radius;
    }

    /** Довжина кола. */
    public double calcLength() {
        return 2 * Math.PI * radius;
    }

    @Override
    public String toFileString() {
        return "Circle;" + radius;
    }

    @Override
    public String toString() {
        return String.format("Круг (r = %s): площа = %.2f, довжина кола = %.2f",
                radius, area, perimeter);
    }
}
