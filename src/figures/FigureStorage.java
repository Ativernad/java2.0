package figures;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/** Збереження фігур у текстовий файл і читання з нього. */
public class FigureStorage {
    private final Path file;

    public FigureStorage() {
        this("figures.txt");
    }

    public FigureStorage(String fileName) {
        this.file = Path.of(fileName);
    }

    public void save(List<Figure> figures) throws IOException {
        List<String> lines = new ArrayList<>();
        for (Figure f : figures) {
            lines.add(f.toFileString());
        }
        Files.write(file, lines, StandardCharsets.UTF_8);
    }

    public List<Figure> load() throws IOException {
        List<Figure> figures = new ArrayList<>();
        for (String line : Files.readAllLines(file, StandardCharsets.UTF_8)) {
            String[] p = line.split(";");
            switch (p[0]) {
                case "Triangle" -> figures.add(new Triangle(num(p[1]), num(p[2]), num(p[3])));
                case "Circle" -> figures.add(new Circle(num(p[1])));
                case "Rhombus" -> figures.add(new Rhombus(num(p[1]), num(p[2])));
                default -> throw new IOException("Невідома фігура: " + p[0]);
            }
        }
        return figures;
    }

    private static double num(String s) {
        return Double.parseDouble(s);
    }
}
