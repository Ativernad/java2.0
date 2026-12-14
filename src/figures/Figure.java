package figures;

/** Фігура на площині. */
public abstract class Figure implements Printable {
    protected double area;
    protected double perimeter;

    public Figure() {
        this(0, 0);
    }

    public Figure(double area, double perimeter) {
        this.area = area;
        this.perimeter = perimeter;
    }

    @Override
    public double area() {
        return area;
    }

    @Override
    public double perimeter() {
        return perimeter;
    }

    /** Рядок для збереження у файл: назва класу та параметри через ';'. */
    public abstract String toFileString();

    @Override
    public String toString() {
        return String.format("площа = %.2f, периметр = %.2f", area, perimeter);
    }

    protected static void checkPositive(double value) {
        if (!(value > 0) || Double.isInfinite(value)) {
            throw new IllegalArgumentException("Значення має бути додатним числом: " + value);
        }
    }
}
