package ui;

import java.util.HashMap;
import java.util.List;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Map;
import fr.univrennes.istic.l2gen.geometrie.*;
import fr.univrennes.istic.l2gen.visustats.IDataVisualiseur;
import fr.univrennes.istic.l2gen.visustats.DiagCamemberts;
import fr.univrennes.istic.l2gen.visustats.DiagColonnes;
import fr.univrennes.istic.l2gen.visustats.DiagBarres;
import musee.Musee;
import musee.ensembleMusees;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.awt.image.BufferedImage;
import org.apache.batik.transcoder.TranscoderInput;
import org.apache.batik.transcoder.TranscoderOutput;
import org.apache.batik.transcoder.image.PNGTranscoder;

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

    public generateurDiagramme(ensembleMusees musees) {
        this.musees = musees;
    }

    /**
     * Génère un diagramme en fonction du type sélectionné
     * 
     * @param type     type du diagramme
     * @param titre    donne un titre au diagramme
     * @param legendes ajoute des légendes au diagramme
     * @param zones    zones sélectionnées par l'utilisateur
     * @param musees   tous les musées enregistrés
     * @param options  options du diagramme
     * 
     * @return un diagramme correspondant aux recherches de l'utilisateur
     */
    public static IDataVisualiseur construireDiagramme(
            String type,
            String titre,
            List<String> legendes,
            List<String> zones,
            ensembleMusees musees) {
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

        // Sélection du type de diagramme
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

        // Création de l'instance du générateur
        generateurDiagramme generateur = new generateurDiagramme(musees);

        // Regroupement des données par domaine sur toutes les zones sélectionnées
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
        // Ajout d'une seule série au diagramme
        diagramme.ajouterDonnees("sur " + s, valeurs);

        // Ajout des légendes
        if (legendes != null && !legendes.isEmpty()) {
            diagramme.legender(legendes.toArray(new String[0]));
        }

        // Application des options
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
        // Organisation visuelle
        diagramme.agencer();

        return diagramme;
    }

    /**
     * 
     * @param zone zone(s) choisie(s) par l'utilisateur
     * @param domaine domaine(s) thématique choisi(s) par l'utilisateur
     * @return le nombre de musées filtrés par la zone et le domaine thématique
     */
    private int calculerNombreMusees(String zone, String domaine) {
        boolean estDepartement = musees.getDepartements().contains(zone);
        Stream<Musee> fluxMusees = musees.getMusees().stream();
    
        if (estDepartement) {
            fluxMusees = fluxMusees.filter(m -> m.getDepartement().equals(zone));
        } else {
            fluxMusees = fluxMusees.filter(m -> m.getRegion().equals(zone));
        }
        return (int) fluxMusees
                .filter(m -> m.getDomaineThematique() != null &&
                             m.getDomaineThematique().contains(domaine))
                .count();
    }
    

}
