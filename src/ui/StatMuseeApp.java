package ui;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import musee.Musees;

public class StatMuseeApp extends JFrame {
    private Musees musees;

    public StatMuseeApp(String s, Musees musees) {
        this.musees=musees;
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
    
        // Création des JComboBox
        JComboBox<String> regionOrDeptComboBox = new JComboBox<>(new String[]{"Région", "Département"});
        JComboBox<String> selectionComboBox = new JComboBox<>();
    
        // Mise à jour du JComboBox en fonction de la sélection
        regionOrDeptComboBox.addActionListener(e -> {
            String selectedOption = (String) regionOrDeptComboBox.getSelectedItem();
            selectionComboBox.removeAllItems();
            
            if ("Région".equals(selectedOption)) {
                // Remplir la liste des régions
                for (String region : this.musees.getRegions()) {
                    selectionComboBox.addItem(region);
                }
            } else if ("Département".equals(selectedOption)) {
                // Remplir la liste des départements
                for (String departement : this.musees.getDepartements()) {
                    selectionComboBox.addItem(departement);
                }
            }
        });
    
        // Ajouter une écoute d'action pour la sélection multiple (JComboBox ne permet pas la sélection multiple directement, donc il faut customiser)
        selectionComboBox.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                Component comp = super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value != null && value instanceof String) {
                    // Mettre en surbrillance les éléments sélectionnés
                    list.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
                }
                return comp;
            }
        });
    
        // Initialisation de la liste en fonction du type de sélection
        regionOrDeptComboBox.setSelectedIndex(0);  // Par défaut, afficher les régions
        for (String region : this.musees.getRegions()) {
            selectionComboBox.addItem(region);
        }
    
        // Ajout des composants au panel
        panel.add(new JLabel("Sélectionner Région ou Département:"));
        panel.add(regionOrDeptComboBox);
        panel.add(new JLabel("Sélectionnez une option :"));
        panel.add(selectionComboBox);
    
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
