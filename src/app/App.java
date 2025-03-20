package app;

import javax.swing.SwingUtilities;

import ui.StatMuseeApp;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StatMuseeApp("Statistiques Musées"));
    }
}
