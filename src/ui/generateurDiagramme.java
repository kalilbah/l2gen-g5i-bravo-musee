package ui;

import java.util.List;
import java.util.Map;
import fr.univrennes.istic.l2gen.geometrie.*;
import fr.univrennes.istic.l2gen.visustats.IDataVisualiseur;
import fr.univrennes.istic.l2gen.visustats.DiagCamemberts;
import fr.univrennes.istic.l2gen.visustats.DiagColonnes;
import fr.univrennes.istic.l2gen.visustats.DiagBarres;


public class generateurDiagramme {

    public static IDataVisualiseur construireDiagramme(
            String type,
            String titre,
            List<String> legendes,
            Map<String, double[]> donnees,
            String... options
    ) {
        IDataVisualiseur diagramme;

        // Sélection du type
        switch (type.toLowerCase()) {
            case "camembert":
                diagramme = new DiagCamemberts(titre,5);
                break;
            case "colonnes":
                diagramme = new DiagColonnes(titre,5);
                break;
            case "barres":
                diagramme = new DiagBarres(titre,5);
                break;
            default:
                throw new IllegalArgumentException("Type de diagramme inconnu : " + type);
        }

        // Ajout des données
        for (Map.Entry<String, double[]> entry : donnees.entrySet()) {
            diagramme.ajouterDonnees(entry.getKey(), entry.getValue());
        }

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
}
