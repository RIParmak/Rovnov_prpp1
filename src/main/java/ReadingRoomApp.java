import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.image.BufferedImage;

public final class ReadingRoomApp {
    private final Catalog catalog;
    private final DefaultListModel<Book> listModel = new DefaultListModel<>();
    private final JList<Book> list = new JList<>(listModel);

    private final JTextField genre = new JTextField();
    private final JTextField author = new JTextField();
    private final JTextField title = new JTextField();
    private final JTextField year = new JTextField();

    private final JButton issue = new JButton("Выдать");
    private final JButton returnBook = new JButton("Вернуть");
    private final JButton refresh = new JButton("Обновить");
    private final JButton add = new JButton("Добавить");
    private final JButton edit = new JButton("Изменить");
    private final JButton remove = new JButton("Удалить");
    private final JLabel status = new JLabel();

    public ReadingRoomApp(Catalog catalog) {
        this.catalog = catalog;
    }

    public JFrame build() {
        JFrame frame = new JFrame("Читальный зал");
        // A transparent image suppresses the default Java icon in the native title bar.
        frame.setIconImage(new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel root = new JPanel(new BorderLayout(8, 8));
        root.setBorder(new EmptyBorder(8, 8, 8, 8));
        root.add(toolbar(), BorderLayout.NORTH);
        root.add(center(), BorderLayout.CENTER);
        root.add(side(), BorderLayout.EAST);
        root.add(status, BorderLayout.SOUTH);
        frame.setContentPane(root);

        refreshList(-1);
        setSelectionButtons(false);
        showStatus("Готово");
        listen();

        frame.pack();
        frame.setMinimumSize(frame.getSize());
        frame.setLocationRelativeTo(null);
        return frame;
    }

    private JPanel toolbar() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        panel.add(issue);
        panel.add(returnBook);
        panel.add(refresh);
        return panel;
    }

    private JScrollPane center() {
        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane pane = new JScrollPane(list);
        pane.setPreferredSize(new Dimension(330, 190));
        return pane;
    }

    private JPanel side() {
        JPanel sidePanel = new JPanel(new BorderLayout(0, 8));
        sidePanel.setBorder(new EmptyBorder(0, 8, 0, 0));

        JPanel form = new JPanel(new GridLayout(4, 2, 5, 5));
        form.setBorder(new TitledBorder("Карточка книги"));
        form.setPreferredSize(new Dimension(280, 130));
        form.add(new JLabel("Жанр:"));
        form.add(genre);
        form.add(new JLabel("Автор:"));
        form.add(author);
        form.add(new JLabel("Название:"));
        form.add(title);
        form.add(new JLabel("Год:"));
        form.add(year);

        JPanel buttons = new JPanel();
        buttons.setLayout(new BoxLayout(buttons, BoxLayout.Y_AXIS));
        buttons.add(add);
        buttons.add(Box.createVerticalStrut(6));
        buttons.add(edit);
        buttons.add(Box.createVerticalStrut(6));
        buttons.add(remove);

        sidePanel.add(form, BorderLayout.NORTH);
        sidePanel.add(buttons, BorderLayout.CENTER);
        return sidePanel;
    }

    private void listen() {
        list.addListSelectionListener(event -> {
            if (event.getValueIsAdjusting()) return;
            fillForm(list.getSelectedValue());
            setSelectionButtons(!list.isSelectionEmpty());
        });
        add.addActionListener(event -> {
            apply(() -> catalog.add(genre.getText(), author.getText(), title.getText(), year.getText()),
                    -1, "Книга добавлена");
        });
        edit.addActionListener(event -> {
            int index = list.getSelectedIndex();
            apply(() -> catalog.update(index, genre.getText(), author.getText(), title.getText(), year.getText()),
                    index, "Книга изменена");
        });
        remove.addActionListener(event ->
                apply(() -> catalog.remove(list.getSelectedIndex()), -1, "Книга удалена"));
        issue.addActionListener(event -> {
            int index = list.getSelectedIndex();
            apply(() -> catalog.setIssued(index, true), index, "Книга выдана");
        });
        returnBook.addActionListener(event -> {
            int index = list.getSelectedIndex();
            apply(() -> catalog.setIssued(index, false), index, "Книга возвращена");
        });
        refresh.addActionListener(event -> {
            refreshList(list.getSelectedIndex());
            showStatus("Список обновлён");
        });
    }

    private void apply(Runnable action, int selectedIndex, String message) {
        try {
            action.run();
        } catch (IllegalArgumentException exception) {
            status.setText(exception.getMessage());
            return;
        }
        refreshList(selectedIndex);
        if (selectedIndex < 0) {
            fillForm(null);
        }
        showStatus(message);
    }

    private void refreshList(int selectedIndex) {
        list.clearSelection();
        listModel.clear();
        listModel.addAll(catalog.getBooks());
        list.setSelectedIndex(selectedIndex);
        if (selectedIndex >= 0) {
            list.ensureIndexIsVisible(selectedIndex);
        }
    }

    private void fillForm(Book book) {
        genre.setText(book == null ? "" : book.getGenre());
        author.setText(book == null ? "" : book.getAuthor());
        title.setText(book == null ? "" : book.getTitle());
        year.setText(book == null ? "" : Integer.toString(book.getYear()));
    }

    private void setSelectionButtons(boolean enabled) {
        issue.setEnabled(enabled);
        returnBook.setEnabled(enabled);
        edit.setEnabled(enabled);
        remove.setEnabled(enabled);
    }

    private void showStatus(String message) {
        status.setText(message + ". Записей: " + catalog.size());
    }
}
