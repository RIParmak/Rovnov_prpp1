import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("Rovnov Artem, prpp1");
        SwingUtilities.invokeLater(() -> {
            JFrame frame = ReadingRoomApp.build();
            ReadingRoomApp.printTree(frame.getContentPane(), 0);
            frame.setVisible(true);
        });
    }
}