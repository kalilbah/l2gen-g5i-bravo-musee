package ui;

import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import fr.univrennes.istic.l2gen.geometrie.*;
import fr.univrennes.istic.l2gen.visustats.IDataVisualiseur;
import fr.univrennes.istic.l2gen.visustats.DiagCamemberts;
import fr.univrennes.istic.l2gen.visustats.DiagColonnes;
import fr.univrennes.istic.l2gen.visustats.DiagBarres;

import musee.ensembleMusees;
import java.util.stream.Collectors;

/**
 * La classe {@code generateurDiagramme} permet de construire différents types
 * de diagrammes
 * à partir d’un ensemble de musées, selon des critères définis par
 * l’utilisateur comme le domaine
 * thématique, la zone géographique et les options d’affichage.
 *
 * Elle utilise les visualiseurs de données du package {@code visustats} pour
 * générer des représentations
 * graphiques des statistiques calculées.
 */
public class generateurDiagramme {
    private ensembleMusees musees;

    /**
     * Constructeur du générateur de diagrammes.
     *
     * @param musees l’ensemble de musées à partir duquel les statistiques seront
     *               calculées
     */
    public generateurDiagramme(ensembleMusees musees) {
        this.musees = musees;
    }

    /**
     * Méthode statique principale qui construit un diagramme en fonction des
     * paramètres spécifiés.
     *
     * @param type     le type de diagramme souhaité (camembert, colonnes, barres)
     * @param titre    le titre du diagramme
     * @param legendes la liste des domaines thématiques à représenter
     * @param zones    la liste des zones (régions ou départements) à prendre en
     *                 compte
     * @param musees   l’instance contenant les musées
     * @param options  les options supplémentaires de configuration du diagramme
     * @return l’instance du diagramme généré implémentant {@code IDataVisualiseur}
     * @throws IllegalArgumentException si le type de diagramme est inconnu
     */
    public static IDataVisualiseur construireDiagramme(
            String type,
            String titre,
            List<String> legendes,
            List<String> zones,
            ensembleMusees musees,
            String... options) {
        IDataVisualiseur diagramme;

        System.out.println("type : " + type);
        System.out.println("titre : " + titre);
        System.out.print("legende :");
        for (String s : legendes) {
            System.out.print(s + ", ");
        }
        System.out.println();
        System.out.print("zone :");
        for (String s : zones) {
            System.out.print(s + ", ");
        }
        System.out.println();
        System.out.print("option :");
        for (String s : options) {
            System.out.print(s + ", ");
        }
        System.out.println();

        switch (type.toLowerCase()) {
            case "camembert":
                diagramme = new DiagCamemberts(titre, 20);
                break;
            case "colonnes":
                diagramme = new DiagColonnes(titre, 20);
                break;
            case "barres":
                diagramme = new DiagBarres(titre, 20);
                break;
            default:
                throw new IllegalArgumentException("Type de diagramme inconnu : " + type);
        }

        generateurDiagramme generateur = new generateurDiagramme(musees);

        double[] valeurs = new double[legendes.size()];
        for (int i = 0; i < legendes.size(); i++) {
            String domaine = legendes.get(i);
            int total = 0;
            for (String zone : zones) {
                total += generateur.calculerNombreMusees(zone, domaine);
            }
            valeurs[i] = total;
        }
        System.out.println(" valeurs");
        for (double t : valeurs) {
            System.out.println(t);
        }
        double somme = 0;
        for (double i : valeurs) {
            somme += i;
        }
        String s = String.valueOf(somme);

        diagramme.ajouterDonnees("sur " + s, valeurs);

        if (legendes != null && !legendes.isEmpty()) {
            diagramme.legender(legendes.toArray(new String[0]));
        }

        if (options != null && options.length > 0) {
            diagramme.setOptions(options);
        }

        List<String> listeDeCouleur = new ArrayList<>();
        listeDeCouleur.add("red");
        listeDeCouleur.add("blue");
        listeDeCouleur.add("green");
        listeDeCouleur.add("yellow");
        listeDeCouleur.add("pink");
        String[] couleurAUtiliser = new String[legendes.size()];
        for (int i = 0; i < legendes.size(); i++) {
            couleurAUtiliser[i] = listeDeCouleur.get(i);
        }
        diagramme.colorier(couleurAUtiliser);
        diagramme.agencer();

        return diagramme;
    }

    /**
     * Calcule le nombre de musées dans une zone donnée appartenant à un domaine
     * thématique spécifique.
     *
     * @param zone    nom de la région ou du département
     * @param domaine domaine thématique des musées
     * @return le nombre de musées correspondant
     */
    private int calculerNombreMusees(String zone, String domaine) {
        return musees.getMusees().stream()
                .filter(m -> m.getRegion().equals(zone)
                        && m.getDomaineThematique() != null
                        && m.getDomaineThematique().contains(domaine))
                .collect(Collectors.toList())
                .size();
    }
}
