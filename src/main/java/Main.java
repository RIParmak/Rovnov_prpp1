import javax.swing.SwingUtilities;

public final class Main {
    public static void main(String[] args) {
        Catalog catalog = new Catalog();
        if (args.length == 1 && args[0].equals("--selftest")) {
            SelfTest.run(catalog);
            return;
        }
        SwingUtilities.invokeLater(() -> new ReadingRoomApp(catalog).build().setVisible(true));
    }
}
