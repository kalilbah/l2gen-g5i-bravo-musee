package app;

import javax.swing.SwingUtilities;

import musee.Musees;
import ui.StatMuseeApp;

public class App {
    public static void main(String[] args) {
        Musees musees = new Musees("src/ressources/json/musees-de-france-base-museofile.json");
        SwingUtilities.invokeLater(() -> new StatMuseeApp("Statistiques Musées",musees));
    }
}
