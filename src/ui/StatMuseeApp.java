package ui;

import javax.swing.*;

import org.apache.batik.transcoder.TranscoderInput;
import org.apache.batik.transcoder.TranscoderOutput;
import org.apache.batik.transcoder.image.PNGTranscoder;

import fr.univrennes.istic.l2gen.visustats.IDataVisualiseur;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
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
     * Contient le type du dernier diagramme ayant été généré depuis l'interface
     */
    private String diagrammeTypeEnCache;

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
    
    private JPanel resultPanel;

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

        // Panneau de résultats
        resultPanel = createResultPanel();
        add(resultPanel, BorderLayout.CENTER);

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
        checkBoxPanel.removeAll();  // Vide le panneau
    
        String selectedOption = (String) regionOrDeptComboBox.getSelectedItem();
    
        switch (selectedOption) {
            case "Région" -> {
                List<String> regions = musees.getRegions();
                for (String region : regions) {
                    JCheckBox checkBox = new JCheckBox(region);
                    checkBoxPanel.add(checkBox);
                }
            }
            case "Département" -> {
                List<String> departements = musees.getDepartements();
                for (String dept : departements) {
                    JCheckBox checkBox = new JCheckBox(dept);
                    checkBoxPanel.add(checkBox);
                }
            }
            case "France" -> {
                JCheckBox checkBox = new JCheckBox("France");;
                
                checkBoxPanel.add(checkBox);
            }
            default -> {
                // Rien à faire
            }
        }
    
        checkBoxScrollPane.setVisible(true);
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
            // Génération du diagramme
            IDataVisualiseur diagramme = generateurDiagramme.construireDiagramme(
                    diagramType,
                    "Domaine Séléctionner par zone",
                    domaines,
                    zones,
                    musees
            );

            diagrammeTypeEnCache = diagramType;

            // Remplacer le panneau de résultats
            resultPanel.removeAll();
            JPanel diagramJPanel = createSvgPanel(diagramme);
            resultPanel.add(diagramJPanel, BorderLayout.CENTER);
            resultPanel.revalidate();
            resultPanel.repaint();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Une erreur est survenue lors de la génération du diagramme : " + e.getMessage(),
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    
    /**
     * Crée un panneau contenant une représentation visuelle d'un diagramme SVG.
     *
     * @param diagramme Une instance de {@link IDataVisualiseur} qui génère le contenu SVG du diagramme.
     * @return Un {@link JPanel} contenant soit une image générée à partir du SVG, soit un message d'erreur
     *         si la conversion en image échoue.
     *
     * <p>Le contenu SVG est d'abord récupéré via la méthode {@code enSVG()} de l'objet {@code diagramme}.
     * Si le contenu ne commence pas par une balise <svg>, une balise SVG de base est ajoutée autour du contenu.
     * Ensuite, le SVG est converti en une image {@link BufferedImage} pour être affiché dans un {@link JLabel}.
     * En cas d'échec de la conversion, un message d'erreur est affiché à la place.</p>
     */
    private JPanel createSvgPanel(IDataVisualiseur diagramme) {
        JPanel svgPanel = new JPanel(new BorderLayout());

        // Ici, on suppose que diagramme générera le SVG sous forme de chaîne
        String svgContent = diagramme.enSVG();
        //App.svgView(svgContent, "diagramme");
        
        if(!svgContent.trim().startsWith("<svg")) {
            svgContent = "<svg xmlns=\"http://www.w3.org/2000/svg\" width=\"800\" height=\"600\">" +
                     svgContent +
                     "</svg>";
        }

        // Convertir le contenu SVG en image
        BufferedImage diagramImage = convertSvgToImage(svgContent);

        if (diagramImage != null) {
            // Crée un JLabel avec l'image et l'ajoute au panneau
            JLabel imageLabel = new JLabel(new ImageIcon(diagramImage));
            svgPanel.add(imageLabel, BorderLayout.CENTER);
        } else {
            // Affiche un message d'erreur si la conversion échoue
            JLabel errorLabel = new JLabel("Erreur lors de la conversion du diagramme en image.");
            svgPanel.add(errorLabel, BorderLayout.CENTER);
        }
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
        
        JButton buttonRapport = new JButton("Générer rapport");

        buttonPanel.add(buttonRapport);
        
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

        // Réinitialise le panneau de zones
        checkBoxPanel.removeAll();
        checkBoxScrollPane.setVisible(false);
        checkBoxPanel.revalidate();
        checkBoxPanel.repaint();

        // Réinitialise le panneau de résultats
        resultPanel.removeAll();
        resultPanel.revalidate();
        resultPanel.repaint();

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
        // Générer le diagramme SVG
        IDataVisualiseur diagramme = generateurDiagramme.construireDiagramme(
               diagrammeTypeEnCache != null ? diagrammeTypeEnCache :  "Camembert", // ou "Barres", "Colonnes", selon votre choix
            "Diagramme pour le rapport",
            domaines,
            zones,
            museesPourRapport
        );
        // Convertir le diagramme en SVG
        String svgContent = diagramme.enSVG();
        if(!svgContent.trim().startsWith("<svg")) {
            svgContent = "<svg xmlns=\"http://www.w3.org/2000/svg\" width=\"800\" height=\"600\">" +
                     svgContent +
                     "</svg>";
        }

        // S'assurer que le dossier svg/ existe
        Path svgDir = Paths.get("svg");
        if (!Files.exists(svgDir)) {
            Files.createDirectories(svgDir);
        }

        // Sauvegarder le SVG dans le fichier attendu par le rapport
        Files.writeString(Paths.get("svg/diagramme.svg"), svgContent);
        // Génération du rapport
        Rapport.rapportAge(museesPourRapport, chemin);

        // Ouvre le rapport dans le navigateur par défaut
        File htmlFile = new File(chemin);
        if (Desktop.isDesktopSupported()) {
            Desktop.getDesktop().browse(htmlFile.toURI());
        } else {
            JOptionPane.showMessageDialog(this,
                    "Rapport généré, mais impossible d'ouvrir le navigateur automatiquement.",
                    "Info", JOptionPane.INFORMATION_MESSAGE);
        }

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

/**
 * Convertit un contenu SVG sous forme de chaîne de caractères en une image PNG.
 * Cette méthode utilise un transcodeur pour convertir le contenu SVG en un flux binaire
 * et le retourne sous forme d'objet `BufferedImage`.
 *
 * @param contenuSvg le contenu SVG sous forme de chaîne de caractères
 * @return une image `BufferedImage` correspondant au contenu SVG, ou `null` en cas d'erreur
 */
public static BufferedImage convertSvgToImage(String contenuSvg) {
        try {
            ByteArrayInputStream svgInputStream = new ByteArrayInputStream(contenuSvg.getBytes());
            PNGTranscoder transcoder = new PNGTranscoder();
            TranscoderInput input = new TranscoderInput(svgInputStream);
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            TranscoderOutput output = new TranscoderOutput(outputStream);
            transcoder.transcode(input, output);
            ByteArrayInputStream imageInputStream = new ByteArrayInputStream(outputStream.toByteArray());
            return javax.imageio.ImageIO.read(imageInputStream);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

}