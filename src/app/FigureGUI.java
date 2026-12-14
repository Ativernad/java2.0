package app;

import figures.*;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/** Графічний інтерфейс. */
public class FigureGUI extends JFrame {
    private final JComboBox<String> type = new JComboBox<>(new String[]{"Трикутник", "Круг", "Ромб"});
    private final JTextField params = new JTextField("3 4 5", 14);
    private final JTextArea output = new JTextArea(12, 55);
    private final List<Figure> figures = new ArrayList<>();
    private final FigureStorage storage = new FigureStorage();

    public FigureGUI() {
        this("Фігури на площині");
    }

    public FigureGUI(String title) {
        super(title);
        JButton add = new JButton("Додати");
        JButton save = new JButton("Зберегти");
        JButton load = new JButton("Завантажити");

        JPanel top = new JPanel();
        top.add(type);
        top.add(new JLabel("Параметри:"));
        top.add(params);
        top.add(add);

        JPanel bottom = new JPanel();
        bottom.add(save);
        bottom.add(load);

        output.setEditable(false);
        add(top, BorderLayout.NORTH);
        add(new JScrollPane(output), BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        type.addActionListener(e -> params.setText(
                new String[]{"3 4 5", "1", "6 8"}[type.getSelectedIndex()]));
        add.addActionListener(e -> addFigure());
        save.addActionListener(e -> saveFigures());
        load.addActionListener(e -> loadFigures());

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
    }

    private void addFigure() {
        try {
            String[] s = params.getText().trim().replace(',', '.').split("\\s+");
            double[] v = new double[s.length];
            for (int i = 0; i < s.length; i++) {
                v[i] = Double.parseDouble(s[i]);
            }
            int index = type.getSelectedIndex();
            int expected = new int[]{3, 1, 2}[index];
            if (v.length != expected) {
                throw new IllegalArgumentException("Потрібно чисел: " + expected);
            }
            Figure f = switch (index) {
                case 0 -> new Triangle(v[0], v[1], v[2]);
                case 1 -> new Circle(v[0]);
                default -> new Rhombus(v[0], v[1]);
            };
            figures.add(f);
            output.append(f + "\n");
        } catch (NumberFormatException e) {
            error("Введіть числа через пробіл");
        } catch (IllegalArgumentException e) {
            error(e.getMessage());
        }
    }

    private void saveFigures() {
        try {
            storage.save(figures);
            output.append("Збережено фігур: " + figures.size() + "\n");
        } catch (IOException e) {
            error("Помилка запису: " + e.getMessage());
        }
    }

    private void loadFigures() {
        try {
            List<Figure> loaded = storage.load();
            figures.clear();
            figures.addAll(loaded);
            output.setText("");
            figures.forEach(f -> output.append(f + "\n"));
        } catch (IOException | RuntimeException e) {
            error("Помилка читання: " + e.getMessage());
        }
    }

    private void error(String message) {
        JOptionPane.showMessageDialog(this, message, "Помилка", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FigureGUI().setVisible(true));
    }
}
