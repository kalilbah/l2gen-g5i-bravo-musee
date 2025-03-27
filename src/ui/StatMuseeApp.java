package ui;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import musee.Musees;
import java.util.List.*;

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
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS)); // Utilisation de BoxLayout vertical
        panel.setBorder(BorderFactory.createTitledBorder("Sélection des critères"));
    
        // Panel contenant les checkboxes avec BoxLayout
        JPanel checkBoxPanel = new JPanel();
        checkBoxPanel.setLayout(new BoxLayout(checkBoxPanel, BoxLayout.Y_AXIS)); // BoxLayout vertical pour les checkboxes
    
        // Ajout du titre pour les domaines thématiques
        checkBoxPanel.add(new JLabel("Domaines Thématiques"));
    
        // Ajout des checkboxes pour chaque domaine thématique
        for (String domaine : this.musees.getDomainesThematiques()) {
            JCheckBox checkBox = new JCheckBox(domaine);
            checkBoxPanel.add(checkBox);
        }
    
        // ScrollPane pour les checkboxes
        JScrollPane checkBoxScrollPane = new JScrollPane(checkBoxPanel);
        checkBoxScrollPane.setPreferredSize(new Dimension(200, 120)); // Taille ajustée
    
        // Panel pour la catégorie des musées
        JPanel categoryPanel = new JPanel();
        categoryPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        categoryPanel.add(new JLabel("Catégorie:"));
        categoryPanel.add(new JComboBox<>(new String[] { "Musée National", "Musée Régional", "Musée Privé" }));
    
        // Ajout des différents panels
        panel.add(categoryPanel);  // Ajout du panel de catégorie
        panel.add(checkBoxScrollPane); // Ajout du panel contenant les checkboxes
    
        return panel;
    }
    
    
    

    private JPanel createStatsPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Statistiques"));
    
        JPanel comboBoxPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JComboBox<String> regionOrDeptComboBox = new JComboBox<>(new String[]{"France", "Région", "Département"});
        regionOrDeptComboBox.setPreferredSize(new Dimension(120, 25)); // Taille réduite
        comboBoxPanel.add(new JLabel("Sélection:"));
        comboBoxPanel.add(regionOrDeptComboBox);
        
        // Panel pour afficher les checkboxes séparément
        JPanel checkBoxPanel = new JPanel();
        checkBoxPanel.setLayout(new GridLayout(0, 1)); // Colonnes dynamiques
        JScrollPane checkBoxScrollPane = new JScrollPane(checkBoxPanel);
        checkBoxScrollPane.setPreferredSize(new Dimension(180, 120)); // Taille ajustée
    
        // Gestion du changement de sélection dans le JComboBox
        regionOrDeptComboBox.addActionListener(e -> {
            String selectedOption = (String) regionOrDeptComboBox.getSelectedItem();
            checkBoxPanel.removeAll();
    
            if ("Région".equals(selectedOption)) {
                for (String region : this.musees.getRegions()) {
                    JCheckBox checkBox = new JCheckBox(region);
                    checkBoxPanel.add(checkBox);
                }
                checkBoxScrollPane.setVisible(true);
            } else if ("Département".equals(selectedOption)) {
                for (String departement : this.musees.getDepartements()) {
                    JCheckBox checkBox = new JCheckBox(departement);
                    checkBoxPanel.add(checkBox);
                }
                checkBoxScrollPane.setVisible(true);
            } else {
                checkBoxScrollPane.setVisible(false);
            }
            panel.revalidate();
            panel.repaint();
        });

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton bouttonCamenbert = new JButton("Camembert");
        JButton bouttonDiagBarre = new JButton("Diagramme en Barres");
        JButton bouttonDiagCol = new JButton("Diagramme en Colonnes");
        buttonPanel.add(bouttonCamenbert);
        buttonPanel.add(bouttonDiagBarre);
        buttonPanel.add(bouttonDiagCol);
        buttonPanel.setPreferredSize(new Dimension(200, 150));
    
        // Sélection par défaut
        regionOrDeptComboBox.setSelectedIndex(0);
        checkBoxScrollPane.setVisible(false);
    
        // Ajout des composants au panel
        panel.add(comboBoxPanel, BorderLayout.NORTH);
        panel.add(checkBoxScrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        panel.setBackground(Color.LIGHT_GRAY);
    
        return panel;
    }
    
    
    
    


    private JPanel createResultPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        return panel;

    }

    private JPanel createReportPanel() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton bouttonResultat = new JButton("Générer diagramme");
        JButton bouttonRapport = new JButton("Générer rapport");
        buttonPanel.add(bouttonRapport,BorderLayout.NORTH);
        buttonPanel.add(bouttonResultat,BorderLayout.SOUTH);
        return buttonPanel;

    }

}
