file://<WORKSPACE>/src/ui/StatMuseeApp.java
### java.util.NoSuchElementException: next on empty iterator

occurred in the presentation compiler.

presentation compiler configuration:
Scala version: 3.3.3
Classpath:
<HOME>/.cache/coursier/v1/https/repo1.maven.org/maven2/org/scala-lang/scala3-library_3/3.3.3/scala3-library_3-3.3.3.jar [exists ], <HOME>/.cache/coursier/v1/https/repo1.maven.org/maven2/org/scala-lang/scala-library/2.13.12/scala-library-2.13.12.jar [exists ]
Options:



action parameters:
uri: file://<WORKSPACE>/src/ui/StatMuseeApp.java
text:
```scala
package ui;

import javax.swing.*;
import fr.univrennes.istic.l2gen.geometrie.App;
import fr.univrennes.istic.l2gen.visustats.IDataVisualiseur;

import java.awt.*;
import java.util.List;
import java.util.ArrayList;

import musee.Musee;
import musee.Rapport;
import musee.ensembleMusees;

public class StatMuseeApp extends JFrame {
    private ensembleMusees musees;
    private JPanel checkBoxPanel;
    private JScrollPane checkBoxScrollPane;
    private JComboBox<String> regionOrDeptComboBox;
    private List<JCheckBox> domaineCheckBoxes = new ArrayList<>();

    public StatMuseeApp(String s, ensembleMusees musees) {
        this.musees = musees;
        this.checkBoxPanel = new JPanel();

        setTitle("Repartition du nombre des musées correspondant au domaine séléctionner par rapport a le Zone géographique choisi");
        setSize(1000, 920);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Création et ajout des panneaux
        add(createMenuPanel(), BorderLayout.NORTH);
        add(createCriterPanel(), BorderLayout.WEST);
        add(createStatsPanel(), BorderLayout.EAST);
        add(createResultPanel(), BorderLayout.CENTER);

        // Panneau reinitialisation
        JPanel southPanel = new JPanel(new BorderLayout());
        southPanel.add(createReportPanel(), BorderLayout.NORTH);
        southPanel.add(createResetPanel(), BorderLayout.SOUTH);
        add(southPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    // 🔹 Barre de menu
    private JPanel createMenuPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("File");
        JMenuItem exitItem = new JMenuItem("Quitter");
        exitItem.addActionListener(e -> System.exit(0));

        menu.add(exitItem);
        menuBar.add(menu);
        panel.add(menuBar, BorderLayout.NORTH);

        return panel;
    }

    // 🔹 Sélection des critères (domaines et catégories)
    private JPanel createCriterPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createTitledBorder("Sélection des critères"));

        // Liste des domaines thématiques
        checkBoxPanel.setLayout(new BoxLayout(checkBoxPanel, BoxLayout.Y_AXIS));
        checkBoxPanel.add(new JLabel("Domaines Thématiques"));

        domaineCheckBoxes.clear(); // Vider la liste avant d'ajouter de nouveaux éléments

        for (String domaine : this.musees.getDomainesThematiques()) {
            String capitalizedDomaine = domaine.substring(0, 1).toUpperCase() +
                    domaine.substring(1).toLowerCase();
            JCheckBox checkBox = new JCheckBox(capitalizedDomaine);
            domaineCheckBoxes.add(checkBox); // Stocker les cases dans la liste globale
            checkBoxPanel.add(checkBox);

            checkBox.addItemListener(e -> {
                long selectedCount = domaineCheckBoxes.stream().filter(JCheckBox::isSelected).count();
                if (selectedCount > 5) {
                    checkBox.setSelected(false);
                    JOptionPane.showMessageDialog(null, "Vous ne pouvez sélectionner que 5 domaines maximum.",
                            "Limite atteinte", JOptionPane.WARNING_MESSAGE);
                }
            });
        }

        JScrollPane checkBoxScrollPane = new JScrollPane(checkBoxPanel);
        checkBoxScrollPane.setPreferredSize(new Dimension(200, 120));

        // Sélection de la catégorie
        panel.add(checkBoxScrollPane);

        return panel;
    }

    private List<String> getSelectedDomaines() {
        List<String> selectedDomaines = new ArrayList<>();
        for (JCheckBox checkBox : domaineCheckBoxes) {
            if (checkBox.isSelected()) {
                selectedDomaines.add(checkBox.getText());
            }
        }
        return selectedDomaines;
    }

    // 🔹 Sélection des statistiques (Région/Département + diagrammes)
    private JPanel createStatsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Statistiques"));

        // Sélecteur de niveau (France / Région / Département)
        JPanel comboBoxPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        regionOrDeptComboBox = new JComboBox<>(new String[] { "France", "Région", "Département" });
        regionOrDeptComboBox.setPreferredSize(new Dimension(120, 25));
        regionOrDeptComboBox.addActionListener(e -> updateCheckBoxPanel());

        comboBoxPanel.add(new JLabel("Sélection:"));
        comboBoxPanel.add(regionOrDeptComboBox);

        // Panel contenant les checkboxes
        checkBoxPanel = new JPanel(new GridLayout(0, 1));
        checkBoxScrollPane = new JScrollPane(checkBoxPanel);
        checkBoxScrollPane.setPreferredSize(new Dimension(180, 120));
        checkBoxScrollPane.setVisible(false);

        // Boutons pour les diagrammes
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton buttonCamembert = new JButton("Diagramme Camembert");
        JButton buttonDiagBarre = new JButton("Diagramme en Barres");
        JButton buttonDiagCol = new JButton("Diagramme en Colonnes");

        buttonCamembert.addActionListener(e -> showSelectedItems("Camembert"));
        buttonDiagBarre.addActionListener(e -> showSelectedItems("Barres"));
        buttonDiagCol.addActionListener(e -> showSelectedItems("Colonnes"));

        buttonPanel.add(buttonCamembert);
        buttonPanel.add(buttonDiagBarre);
        buttonPanel.add(buttonDiagCol);
        buttonPanel.setPreferredSize(new Dimension(200, 150));

        panel.add(comboBoxPanel, BorderLayout.NORTH);
        panel.add(checkBoxScrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    // 🔹 Met à jour les checkboxes en fonction de la sélection (Région/Département)
    private void updateCheckBoxPanel() {
        checkBoxPanel.removeAll();
        String selectedOption = (String) regionOrDeptComboBox.getSelectedItem();
        List<String> items = switch (selectedOption) {
            case "Région" -> musees.getRegions();
            case "Département" -> musees.getDepartements();
            default -> null;
        };

        if (items != null) {
            for (String item : items) {
                JCheckBox checkBox = new JCheckBox(item);
                checkBoxPanel.add(checkBox);
            }
            checkBoxScrollPane.setVisible(true);
        } else {
            checkBoxScrollPane.setVisible(false);
        }

        checkBoxPanel.revalidate();
        checkBoxPanel.repaint();
    }

    private void showSelectedItems(String diagramType) {

        try {
            List<String> domaines = getSelectedDomaines(); // Domaines sélectionnés
            List<String> zones = getSelectedItems(); // Zones sélectionnées (régions/départements)

            if (domaines.isEmpty() || zones.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Veuillez sélectionner au moins un domaine et une zone géographique.",
                        "Erreur de sélection", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // ➤ Envoi des données à la méthode générant le diagramme
            IDataVisualiseur diagramme = generateurDiagramme.construireDiagramme(
                    diagramType,
                    "Repartition du nombre des musées correspondant au domaine séléctionner par rapport a le Zone géographique choisi",
                    domaines,
                    zones,
                    musees // Assurer que l'instance musees est bien transmise
            );

            // ➤ Affichage dans le panneau de résultats
            JPanel resultPanel = createSvgPanel(diagramme);
            getContentPane().remove(3); // Remove old result panel
            add(resultPanel, BorderLayout.CENTER);
            revalidate();
            repaint();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Une erreur est survenue lors de la génération du diagramme : " + e.getMessage(),
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    private JPanel createSvgPanel(IDataVisualiseur diagramme) {
        JPanel svgPanel = new JPanel();

        // Ici, on suppose que diagramme générera le SVG sous forme de chaîne
        String svgContent = diagramme.enSVG(); 
        App.svgView(svgContent, "diagramme");
        
        // Crée un JLabel avec l'SVG et l'ajoute à un panneau
        JLabel label = new JLabel("<html>" + svgContent + "</html>");
        svgPanel.add(label);

        return svgPanel;
    }

    // 🔹 Récupère les cases cochées
    private List<String> getSelectedItems() {
        List<String> selectedItems = new ArrayList<>();

        for (JCheckBox checkBox : domaineCheckBoxes) {
            if (checkBox.isSelected()) {
                selectedItems.add(checkBox.getText());
            }
        }

        selectedItems.addAll(getSelectedDomaines());

        for (Component comp : checkBoxPanel.getComponents()) {
            if (comp instanceof JCheckBox checkBox && checkBox.isSelected()) {
                selectedItems.add(checkBox.getText());
            }
        }
        selectedItems.removeAll(getSelectedDomaines());
        return selectedItems;
    }

    // 🔹 Panneau des résultats (vide pour l'instant)
    private JPanel createResultPanel() {
        return new JPanel(new BorderLayout());
    }

    // 🔹 Panneau pour la génération du rapport
    private JPanel createReportPanel() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton buttonResultat = new JButton("Générer diagramme");
        JButton buttonRapport = new JButton("Générer rapport");

        buttonPanel.add(buttonRapport);
        buttonPanel.add(buttonResultat);
        buttonRapport.addActionListener(e -> genererRapport());

        return buttonPanel;
    }

    // Panneau pour reinitialiser les slections de l'utilisateur
    private JPanel createResetPanel() {
        JPanel resetPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton buttonReset = new JButton("Réinitialiser");
        buttonReset.addActionListener(e -> resetSelections());
        resetPanel.add(buttonReset);
        return resetPanel;
    }

    // Méthode pour réinitialiser les sélections de l'utilisateur
    private void resetSelections() {
        for (JCheckBox checkBox : domaineCheckBoxes) {
            checkBox.setSelected(false);
        }
        regionOrDeptComboBox.setSelectedIndex(0);
        checkBoxPanel.removeAll();
        checkBoxScrollPane.setVisible(false);
        checkBoxPanel.revalidate();
        checkBoxPanel.repaint();
        JOptionPane.showMessageDialog(this, "Sélections réinitialisées.", "Réinitialisation",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void genererRapport() {
    try {
        List<String> domaines = getSelectedDomaines();
        if (domaines.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Veuillez sélectionner au moins un domaine thématique.",
                    "Erreur", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Filtrage des musées
        List<Musee> museesFiltres = musees.getMuseesParDomaines(domaines);

        // Création d'une nouvelle instance ensembleMusees à partir des musées filtrés
        ensembleMusees museesPourRapport = new ensembleMusees(museesFiltres);

        // Chemin de sortie du rapport
        String chemin = "rapport_musees.html";

        // Génération du rapport
        Rapport.rapportAge(museesPourRapport, chemin);

        JOptionPane.showMessageDialog(this,
                "Rapport généré avec succès : " + chemin,
                "Succès", JOptionPane.INFORMATION_MESSAGE);

    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this,
                "Erreur lors de la génération du rapport : " + ex.getMessage(),
                "Erreur", JOptionPane.ERROR_MESSAGE);
        ex.printStackTrace();
    }
}

}

```



#### Error stacktrace:

```
scala.collection.Iterator$$anon$19.next(Iterator.scala:973)
	scala.collection.Iterator$$anon$19.next(Iterator.scala:971)
	scala.collection.mutable.MutationTracker$CheckedIterator.next(MutationTracker.scala:76)
	scala.collection.IterableOps.head(Iterable.scala:222)
	scala.collection.IterableOps.head$(Iterable.scala:222)
	scala.collection.AbstractIterable.head(Iterable.scala:933)
	dotty.tools.dotc.interactive.InteractiveDriver.run(InteractiveDriver.scala:168)
	scala.meta.internal.pc.MetalsDriver.run(MetalsDriver.scala:45)
	scala.meta.internal.pc.WithCompilationUnit.<init>(WithCompilationUnit.scala:28)
	scala.meta.internal.pc.SimpleCollector.<init>(PcCollector.scala:367)
	scala.meta.internal.pc.PcSemanticTokensProvider$Collector$.<init>(PcSemanticTokensProvider.scala:61)
	scala.meta.internal.pc.PcSemanticTokensProvider.Collector$lzyINIT1(PcSemanticTokensProvider.scala:61)
	scala.meta.internal.pc.PcSemanticTokensProvider.Collector(PcSemanticTokensProvider.scala:61)
	scala.meta.internal.pc.PcSemanticTokensProvider.provide(PcSemanticTokensProvider.scala:90)
	scala.meta.internal.pc.ScalaPresentationCompiler.semanticTokens$$anonfun$1(ScalaPresentationCompiler.scala:111)
```
#### Short summary: 

java.util.NoSuchElementException: next on empty iterator