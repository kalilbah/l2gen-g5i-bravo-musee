package ui;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import fr.univrennes.istic.l2gen.geometrie.*;
import fr.univrennes.istic.l2gen.visustats.IDataVisualiseur;
import fr.univrennes.istic.l2gen.visustats.DiagCamemberts;
import fr.univrennes.istic.l2gen.visustats.DiagColonnes;
import fr.univrennes.istic.l2gen.visustats.DiagBarres;
import musee.Musee;
import musee.Musees;
import java.util.stream.Collectors;

public class generateurDiagramme {
    private Musees musees;

    public generateurDiagramme(Musees musees) {
        this.musees = musees;
    }

    public static IDataVisualiseur construireDiagramme(
    String type,
    String titre,
    List<String> legendes,
    List<String> zones,  // Zones sélectionnées (régions/départements)
    Musees musees, // Passer l'instance de Musees
    String... options
) {
    IDataVisualiseur diagramme;

    // Sélection du type de diagramme
    switch (type.toLowerCase()) {
        case "camembert":
            diagramme = new DiagCamemberts(titre, 1);
            break;
        case "colonnes":
            diagramme = new DiagColonnes(titre, 1);
            break;
        case "barres":
            diagramme = new DiagBarres(titre, 1);
            break;
        default:
            throw new IllegalArgumentException("Type de diagramme inconnu : " + type);
    }

    // Créer une instance de generateurDiagramme
    generateurDiagramme generateur = new generateurDiagramme(musees);

    // Calcul du nombre de musées pour chaque zone et domaine
    Map<String, double[]> donnees = new HashMap<>();
    for (String zone : zones) {
        double[] valeurs = new double[legendes.size()];
        for (int i = 0; i < legendes.size(); i++) {
            String domaine = legendes.get(i);
            
            // Utiliser l'instance pour appeler la méthode non statique
            int count = generateur.calculerNombreMusees(zone, domaine);
            valeurs[i] = count;
        }
        donnees.put(zone, valeurs);
    }

    // Ajout des données et légendes au diagramme
    for (Map.Entry<String, double[]> entry : donnees.entrySet()) {
        diagramme.ajouterDonnees(entry.getKey(), entry.getValue());
    }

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
        // Utilisation de l'instance `musees` pour récupérer la liste des musées
        int count = 0;

        // On filtre les musées par région (zone) et domaine thématique
        List<Musee> museesFiltres = musees.getMusees().stream()
            .filter(m -> m.getRegion().equals(zone) && m.getDomaineThematique().contains(domaine))
            .collect(Collectors.toList());

        return museesFiltres.size();
    }
}
