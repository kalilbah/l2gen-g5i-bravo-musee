package musee;

import java.io.FileWriter;
import java.io.IOException;

public class Rapport {
    
    /**
     * Génère un rapport HTML affichant uniquement les statistiques d’âge des musées.
     *
     * @param musees   Liste contenant les musees
     * @param fichierSortie  Nom du fichier HTML à générer
     * @throws IOException si une erreur d'écriture survient
     */

     public static void rapportAge(Musees musees, String fichierSortie) throws IOException {
        FileWriter writer = new FileWriter(fichierSortie);
    
        writer.write("<!DOCTYPE html>\n<html lang='fr'>\n<head>\n");
        writer.write("<meta charset='UTF-8'>\n<title>Âge des Musées</title>\n");
        writer.write("<style>body { font-family: Arial; margin: 20px; } h2 { color: #333; }</style>\n");
        writer.write("</head>\n<body>\n");
        writer.write("<h2>Liste des Musées et leur Année de Création</h2>\n<ul>\n");
    
        for (Musee m : musees.getMusees()) {
            String nom = m.getNomOfficiel();
            String annee = m.getAnneeCreation();
    
            if (annee != null && !annee.trim().isEmpty()) {
                writer.write("<li><b>" + nom + "</b> : créé en " + annee + "</li>\n");
            } else {
                writer.write("<li><b>" + nom + "</b> : année de création inconnue</li>\n");
            }
        }
    
        writer.write("</ul>\n</body>\n</html>");
        writer.close();
    }
    
}
