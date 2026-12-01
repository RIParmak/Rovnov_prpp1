import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class ReadingRoomApp {

    public static JFrame build() {
        JFrame fr = new JFrame("Читальный зал");
        fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel a = new JPanel(new BorderLayout(8, 8));
        a.setBorder(new EmptyBorder(8, 8, 8, 8));
        fr.setContentPane(a);

        a.add(toolbar(), BorderLayout.NORTH);
        a.add(center(), BorderLayout.CENTER);
        a.add(side(), BorderLayout.EAST);
        a.add(status(), BorderLayout.SOUTH);

        fr.pack();
        fr.setMinimumSize(fr.getSize());
        fr.setLocationRelativeTo(null);
        return fr;
    }

    private static JPanel toolbar() {
        JPanel knops = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        knops.add(new JButton("Выдать"));
        knops.add(new JButton("Вернуть"));
        knops.add(new JButton("Обновить"));
        return knops;
    }

    private static JScrollPane center() {
        String[] books = {
                "Лем — Солярис",
                "Булгаков — Мастер и Маргарита",
                "Стругацкие — Пикник на обочине",
                "Кристи — Убийство в Восточном экспрессе",
                "Толстой — Анна Каренина",
                "Конан Дойл — Собака Баскервилей",
                "Брэдбери — 451 градус по Фаренгейту",
                "Кристи — Загадка Эндхауза"
        };
        JList<String> list = new JList<>(books);
        JScrollPane scrollPane = new JScrollPane(list);
        scrollPane.setPreferredSize(new Dimension(330, 190));
        return scrollPane;
    }

    private static JPanel side() {
        JPanel sidePanel = new JPanel(new BorderLayout(0, 8));
        sidePanel.setBorder(new EmptyBorder(0, 8, 0, 0));

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        formPanel.setBorder(new TitledBorder("Карточка книги"));
        formPanel.setPreferredSize(new Dimension(280, 130));
        formPanel.add(new JLabel("Жанр:"));
        formPanel.add(new JTextField());
        formPanel.add(new JLabel("Автор:"));
        formPanel.add(new JTextField());
        formPanel.add(new JLabel("Название:"));
        formPanel.add(new JTextField());
        formPanel.add(new JLabel("Год:"));
        formPanel.add(new JTextField());

        JPanel buttonsPanel = new JPanel();
        buttonsPanel.setLayout(new BoxLayout(buttonsPanel, BoxLayout.Y_AXIS));
        buttonsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        buttonsPanel.add(new JButton("Добавить"));
        buttonsPanel.add(Box.createVerticalStrut(6));
        buttonsPanel.add(new JButton("Изменить"));
        buttonsPanel.add(Box.createVerticalStrut(6));
        buttonsPanel.add(new JButton("Удалить"));

        sidePanel.add(formPanel, BorderLayout.NORTH);
        sidePanel.add(buttonsPanel, BorderLayout.CENTER);
        return sidePanel;
    }

    private static JLabel status() {
        return new JLabel("Готово. Записей: 8");
    }

    public static void printTree(Component c, int depth) {
        StringBuilder indent = new StringBuilder();
        for (int i = 0; i < depth; i++) {
            indent.append("    ");
        }

        String className = c.getClass().getSimpleName();

        if (c instanceof JPanel p && p.getLayout() != null) {
            String layoutName = p.getLayout().getClass().getSimpleName();
            System.out.println(indent + className + " [" + layoutName + "]");
        } else {
            System.out.println(indent + className);
        }

        if (c instanceof JScrollPane sp) {
            printTree(sp.getViewport().getView(), depth + 1);
        }

        else if (c instanceof Container container) {
            for (Component child : container.getComponents()) {
                printTree(child, depth + 1);
            }
        }
    }
}