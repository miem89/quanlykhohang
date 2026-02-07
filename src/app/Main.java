package app;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            new MainForm().setVisible(true);
        });
    }
}

