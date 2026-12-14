package figures;

/** Інтерфейс: вміє обчислювати та виводити площу й периметр. */
public interface Printable {
    double area();
    double perimeter();

    default void print() {
        System.out.println(this);
    }
}
