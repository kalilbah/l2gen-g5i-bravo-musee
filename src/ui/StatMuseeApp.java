package ui;

import javax.swing.*;
import java.awt.*;

public class StatMuseeApp extends JFrame {

    public StatMuseeApp(String s) {
        // Titre de la fenêtre
        setTitle("Statistique des musées des Francais");
        setSize(1000, 1000);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        setLayout(new BorderLayout());
        // Création des panneaux
        JPanel menuPanel = createMenuPanel(); // Barre de menu
        JPanel criterPanel = createCriterPanel(); // Sélection des critères
        JPanel statsPanel = createStatsPanel(); // Sélection des statistiques
        JPanel resultPanel = createResultPanel(); // Affichage des résultats
        JPanel reportPanel = createReportPanel(); // Génération du rapport

        // Ajout des panneaux au JFrame
        add(menuPanel, BorderLayout.NORTH);
        add(criterPanel, BorderLayout.WEST);
        add(statsPanel, BorderLayout.EAST);
        add(resultPanel, BorderLayout.CENTER);
        add(reportPanel, BorderLayout.SOUTH);

        setVisible(true);

    }

    private JPanel createMenuPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.LIGHT_GRAY);

        JMenuBar menuBar = new JMenuBar();

        JMenu menu = new JMenu("File");
        JMenuItem exitItem = new JMenuItem("Quitter");
        exitItem.addActionListener(e -> System.exit(0));

        menu.add(exitItem);
        menuBar.add(menu);

        panel.add(menuBar);
        return panel;
    }

    private JPanel createCriterPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 1));
        panel.setBorder(BorderFactory.createTitledBorder("Sélection des critères"));

        panel.add(new JLabel("Domaine Thématique:"));
        panel.add(new JComboBox<>(new String[] { "Art", "Histoire", "Science", "Autre" }));

        panel.add(new JLabel("Catégorie:"));
        panel.add(new JComboBox<>(new String[] { "Musée National", "Musée Régional", "Musée Privé" }));

        return panel;
    }

    private JPanel createStatsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        return panel;

    }

    private JPanel createResultPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        return panel;

    }

    private JPanel createReportPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        return panel;

    }

}
