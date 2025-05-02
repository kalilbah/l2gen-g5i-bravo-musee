package ui;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import fr.univrennes.istic.l2gen.geometrie.*;
import fr.univrennes.istic.l2gen.visustats.IDataVisualiseur;
import fr.univrennes.istic.l2gen.visustats.DiagCamemberts;
import fr.univrennes.istic.l2gen.visustats.DiagColonnes;
import fr.univrennes.istic.l2gen.visustats.DiagBarres;

import musee.ensembleMusees;
import musee.Musee;
import java.util.stream.Collectors;

public class generateurDiagramme {
    private ensembleMusees musees;

    public generateurDiagramme(ensembleMusees musees) {
        this.musees = musees;
    }

    public static IDataVisualiseur construireDiagramme(
        String type,
        String titre,
        List<String> legendes,
        List<String> zones,  // Zones sélectionnées (régions/départements)
        ensembleMusees musees, // Instance de musées
        String... options
    ) {
        IDataVisualiseur diagramme;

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

        // Ajout d'une seule série au diagramme
        diagramme.ajouterDonnees("Total", valeurs);

        // Ajout des légendes
        if (legendes != null && !legendes.isEmpty()) {
            diagramme.legender(legendes.toArray(new String[0]));
        }

        // Application des options
        if (options != null && options.length > 0) {
            diagramme.setOptions(options);
        }

        // Organisation visuelle
        diagramme.agencer();

        return diagramme;
    }

    // Méthode pour calculer le nombre de musées dans une zone pour un domaine donné
    private int calculerNombreMusees(String zone, String domaine) {
        return musees.getMusees().stream()
            .filter(m -> m.getRegion().equals(zone)
                && m.getDomaineThematique() != null
                && m.getDomaineThematique().contains(domaine))
            .collect(Collectors.toList())
            .size();
    }
}
