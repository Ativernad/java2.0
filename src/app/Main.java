package app;

import figures.*;

import java.io.IOException;
import java.util.List;

/** Консольна демонстрація. */
public class Main {
    public static void main(String[] args) throws IOException {
        List<Figure> figures = List.of(
                new Triangle(), new Triangle(5, 5, 6),
                new Circle(), new Circle(2.5),
                new Rhombus(), new Rhombus(10, 4));

        System.out.println("--- Фігури ---");
        figures.forEach(Figure::print);

        FigureStorage storage = new FigureStorage();
        storage.save(figures);

        System.out.println("\n--- Прочитано з файлу ---");
        storage.load().forEach(Figure::print);
    }
}
