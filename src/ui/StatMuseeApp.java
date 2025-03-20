package ui;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class StatMuseeApp extends JFrame {

    public StatMuseeApp(String s) {
        // Titre de la fenêtre
        setTitle("Statistique des musées des Francais");
        setSize(1000, 920);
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
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 1));
        panel.setBorder(BorderFactory.createTitledBorder("Statistiques"));

        // Données des régions et départements
        Map<String, String[]> regionsDepartements = new HashMap<>();
        
        //ajout des région départemments



        // Création des JComboBox
        JComboBox<String> regionComboBox = new JComboBox<>(regionsDepartements.keySet().toArray(new String[0]));
        JComboBox<String> departementComboBox = new JComboBox<>();

        // Mise à jour des départements en fonction de la région sélectionnée
        regionComboBox.addActionListener(e -> {
            departementComboBox.removeAllItems();
            String selectedRegion = (String) regionComboBox.getSelectedItem();
            if (selectedRegion != null) {
                for (String dept : regionsDepartements.get(selectedRegion)) {
                    departementComboBox.addItem(dept);
                }
            }
        });

        // Initialisation des départements avec la première région par défaut
        regionComboBox.setSelectedIndex(0);
        for (String dept : regionsDepartements.get(regionComboBox.getSelectedItem())) {
            departementComboBox.addItem(dept);
        }

        // Ajout des composants au panel
        panel.add(new JLabel("Sélectionnez une région :"));
        panel.add(regionComboBox);
        panel.add(new JLabel("Sélectionnez un département :"));
        panel.add(departementComboBox);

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
