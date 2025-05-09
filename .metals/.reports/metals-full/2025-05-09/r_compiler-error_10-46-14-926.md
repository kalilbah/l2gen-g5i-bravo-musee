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

/**
 * Classe principale de l'interface graphique pour la visualisation de
 * statistiques
 * sur les musées à partir d’un ensemble de données {@code ensembleMusees}.
 *
 * Cette interface permet à l'utilisateur de :
 * Sélectionner des régions ou départements
 * Choisir des domaines thématiques à analyser
 * Générer des représentations graphiques (diagrammes)
 *
 */
public class StatMuseeApp extends JFrame {

    /**
     * Contient l'ensemble des musées chargés depuis un fichier JSON.
     */
    private ensembleMusees musees;

    /**
     * Panneau destiné à accueillir dynamiquement les cases à cocher des domaines
     * thématiques.
     */
    private JPanel checkBoxPanel;

    /**
     * Conteneur défilant qui englobe {@code checkBoxPanel} pour gérer l'affichage
     * vertical.
     */
    private JScrollPane checkBoxScrollPane;

    /**
     * Menu déroulant permettant à l'utilisateur de choisir entre les régions ou
     * départements.
     */
    private JComboBox<String> regionOrDeptComboBox;

    /**
     * Liste des cases à cocher associées aux différents domaines thématiques
     * disponibles.
     */
    private List<JCheckBox> domaineCheckBoxes = new ArrayList<>();

    /**
     * Constructeur principal de l'interface graphique {@code StatMuseeApp}.
     * Il initialise la fenêtre, configure les composants Swing, et organise les
     * panneaux
     * permettant la sélection de critères, l’affichage de statistiques et la
     * génération de rapports.
     *
     * @param s      Chaîne de caractères pouvant servir à une éventuelle
     *               configuration ou titre (non utilisée ici)
     * @param musees L'ensemble des musées à partir duquel les statistiques seront
     *               construites
     */
    public StatMuseeApp(String s, ensembleMusees musees) {
        this.musees = musees;
        this.checkBoxPanel = new JPanel();

        setTitle(
                "Repartition du nombre des musées correspondant au domaine séléctionner par rapport a le Zone géographique choisi");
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

    /**
     * Crée le panneau de menu supérieur contenant une barre de menus simple.
     * Actuellement, le menu propose uniquement l’option de quitter l’application.
     *
     * @return un {@code JPanel} avec une barre de menus Swing
     */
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

    /**
     * Crée le panneau latéral gauche permettant de sélectionner les critères,
     * notamment les domaines thématiques des musées à analyser.
     * Un maximum de 5 domaines peut être sélectionné.
     *
     * @return un {@code JPanel} contenant les options de filtrage par domaine
     */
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

    /**
     * Récupère les domaines thématiques sélectionnés par l’utilisateur
     * à partir des cases cochées dans l’interface.
     *
     * @return une liste des noms de domaines sélectionnés
     */
    private List<String> getSelectedDomaines() {
        List<String> selectedDomaines = new ArrayList<>();
        for (JCheckBox checkBox : domaineCheckBoxes) {
            if (checkBox.isSelected()) {
                selectedDomaines.add(checkBox.getText());
            }
        }
        return selectedDomaines;
    }

    /**
     * Crée le panneau latéral droit de l’interface destiné à la configuration
     * des statistiques à afficher (région/département, type de diagramme, etc.).
     *
     * @return un {@code JPanel} encadré avec les options statistiques
     */
    private JPanel createStatsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Statistiques"));

        /**
         * Initialise le panneau de sélection des statistiques, incluant :
         * Un sélecteur de niveau (France, Région, Département)
         * Un panneau dynamique de checkboxes correspondant aux zones
         * Des boutons permettant de générer les différents types de diagrammes
         *
         * @return un {@code JPanel} complet pour la configuration statistique
         */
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

    /**
     * Met à jour dynamiquement le panneau de cases à cocher selon le niveau
     * sélectionné
     * (France, Région ou Département). Affiche ou masque le panneau déroulant
     * associé.
     */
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

    /**
     * Méthode déclenchée lors d’un clic sur l’un des boutons de génération de
     * diagramme.
     * Elle récupère les domaines et zones sélectionnés, valide les choix, puis
     * prépare
     * l'affichage du diagramme correspondant.
     *
     * @param diagramType le type de diagramme à afficher ("Camembert", "Barres", ou
     *                    "Colonnes")
     */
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
            /**
             * Envoie les données sélectionnées à la méthode {@code construireDiagramme}
             * pour générer un
             * diagramme du type demandé, puis met à jour dynamiquement le panneau de
             * résultats pour l'afficher.
             *
             * Si une erreur survient lors de la génération, elle est capturée et un message
             * d'erreur est affiché à l'utilisateur.
             *
             * @param diagramType le type de diagramme à générer : "Camembert", "Barres" ou
             *                    "Colonnes"
             */
            IDataVisualiseur diagramme = generateurDiagramme.construireDiagramme(
                    diagramType,
                    "Repartition du nombre des musées correspondant au domaine séléctionner par rapport a le Zone géographique choisi",
                    domaines,
                    zones,
                    musees // Assurer que l'instance musees est bien transmise
            );

            // Affichage dans le panneau de résultats
            JPanel resultPanel = createSvgPanel(diagramme);
            getContentPane().remove(1); // Remove old result panel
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

    /**
     * Crée un panneau Swing contenant le diagramme généré, affiché en HTML
     * à partir du contenu SVG retourné par l'objet {@code IDataVisualiseur}.
     *
     * @param diagramme instance d'un visualiseur de données (camembert, colonnes,
     *                  barres...)
     * @return un {@code JPanel} affichant visuellement le SVG dans l'interface
     *         graphique
     */
    private JPanel createSvgPanel(IDataVisualiseur diagramme) {
        JPanel svgPanel = new JPanel();

        // Ici, on suppose que diagramme générera le SVG sous forme de chaîne
        String svgContent = diagramme.enSVG();
        App.svgView(svgContent, "quoiquoibeh");

        // Crée un JLabel avec l'SVG et l'ajoute à un panneau
        JLabel label = new JLabel("<html>" + svgContent + "</html>");
        svgPanel.add(label);

        return svgPanel;
    }

    /**
     * Récupère la liste des éléments cochés parmi les checkboxes affichées dans
     * l’interface.
     * Cela inclut les domaines thématiques (déjà gérés ailleurs) et les zones
     * géographiques
     * (régions ou départements) sélectionnées par l’utilisateur.
     *
     * Les domaines déjà sélectionnés sont retirés pour ne conserver que les zones.
     *
     * @return une liste de chaînes représentant les zones sélectionnées (hors
     *         domaines)
     */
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

    /**
     * Crée un panneau vide destiné à accueillir ultérieurement les résultats
     * (diagrammes SVG).
     *
     * @return un {@code JPanel} initialisé avec un {@code BorderLayout}
     */
    // Panneau des résultats (vide pour l'instant)
    private JPanel createResultPanel() {
        return new JPanel(new BorderLayout());
    }

    /**
     * Crée le panneau de génération de rapport.
     * Ce panneau contient deux boutons :
     * Un bouton pour générer un diagramme
     * Un bouton pour générer un rapport
     *
     * @return un {@code JPanel} avec les actions liées aux résultats
     */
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

    /**
     * Crée le panneau contenant un bouton permettant de réinitialiser
     * toutes les sélections faites par l’utilisateur (domaines et zones).
     *
     * @return un {@code JPanel} avec un bouton de réinitialisation
     */
    // Panneau pour reinitialiser les slections de l'utilisateur
    private JPanel createResetPanel() {
        JPanel resetPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton buttonReset = new JButton("Réinitialiser");
        buttonReset.addActionListener(e -> resetSelections());
        resetPanel.add(buttonReset);
        return resetPanel;
    }

    /**
     * Réinitialise toutes les sélections de l’interface utilisateur :
     * Décoche toutes les cases à cocher de domaines
     * Réinitialise le combo box au niveau "France"
     * Vide le panneau de zones géographiques
     *
     * Affiche ensuite une boîte de dialogue pour confirmer l’action.
     */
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
        List<String> zones = getSelectedItems();
        List<Musee> museesFiltres = musees.getMuseesParDomaines(domaines, zones);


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