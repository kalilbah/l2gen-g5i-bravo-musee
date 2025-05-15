package musee;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Rapport {
    
    /**
     * Génère un rapport HTML affichant uniquement les statistiques d’âge des musées.
     *
     * @param musees   Liste contenant les musees
     * @param fichierSortie  Nom du fichier HTML à générer
     * @throws IOException si une erreur d'écriture survient
     */

     public static void rapportAge(ensembleMusees musees, String fichierSortie) throws IOException {
        FileWriter writer = new FileWriter(fichierSortie);
    
        writer.write("<!DOCTYPE html>\n<html lang='fr'>\n<head>\n");
        writer.write("<meta charset='UTF-8'>\n<title>Âge des Musées</title>\n");
        writer.write("<style>body { font-family: Arial; margin: 20px; } h2 { color: #333; }</style>\n");
        writer.write("</head>\n<body>\n");
        writer.write("<h2>Liste des Musées et leur Année de Création</h2>\n<ul>\n");
    
        for (Musee m : musees.getMusees()) {
            String nom = m.getNomOfficiel();
            String annee = m.getAnneeCreation();
            if ( annee == null || !annee.matches("\\d{1,4}")){
                annee = null;   
               }
    
            String url = m.getUrl();
            if (url != null && !url.isEmpty() && !url.startsWith("http")) {
                url = "http://" + url;
            }
            String urlHtml = (url != null && !url.isEmpty()) ? " - <a href='" + url + "' target='_blank'>Visiter le site</a>" : "";
            

            if (annee != null && !annee.trim().isEmpty()) {
                writer.write("<li><b>" + nom + "</b> : créé en " + annee + urlHtml + "</li>\n");
            } else {
                writer.write("<li><b>" + nom + "</b> : année de création inconnue" + urlHtml + "</li>\n");
            }

        }

        String svgPath = "svg/diagramme.svg";
        if (Files.exists(Paths.get(svgPath))) {
            String svgContent = Files.readString(Paths.get(svgPath))
            .replace("<svg xmlns=\"http://www.w3.org/2000/svg\">",
                     "<svg xmlns=\"http://www.w3.org/2000/svg\" width=\"600\" height=\"400\" style=\"border:1px solid #ccc;\">");
                    writer.write("<h2>Diagramme SVG</h2>\n");
            
            writer.write(svgContent);
        } else {
            writer.write("<p><i>Diagramme non trouvé (" + svgPath + ")</i></p>\n");
        }

        writer.write("<h2>Statistiques sur l'âge des musées</h2>\n<ul>\n");

        
         // Calcul des statistiques par tranche d'âge
         int moinsDe10 = 0;
         int entre10Et20 = 0;
         int entre20Et50 = 0;
         int plusDe50 = 0;
         int inconnu = 0;
 
         for (Musee m : musees.getMusees()) {
             String annee = m.getAnneeCreation();
             if ( annee == null || !annee.matches("\\d{1,4}")){
                annee = null;   
               }
 
             if (annee != null) {
                 int anneeCreation = Integer.parseInt(annee);
                 int age = 2025 - anneeCreation;
 
                 if (age < 10) {
                     moinsDe10++;
                 } else if (age >= 10 && age < 20) {
                     entre10Et20++;
                 } else if (age >= 20 && age < 50) {
                     entre20Et50++;
                 } else if (age >= 50) {
                     plusDe50++;
                 }
             } else {
                 inconnu++;
             }
         }
 
         // Affichage des statistiques
         writer.write("<p>Musées avec moins de 10 ans : " + moinsDe10 + "</p>\n");
         writer.write("<p>Musées entre 10 et 20 ans : " + entre10Et20 + "</p>\n");
         writer.write("<p>Musées entre 20 et 50 ans : " + entre20Et50 + "</p>\n");
         writer.write("<p>Musées avec plus de 50 ans : " + plusDe50 + "</p>\n");
         writer.write("<p>Musées avec année de création inconnue : " + inconnu + "</p>\n");
    
        writer.write("</ul>\n</body>\n</html>");
        writer.close();
    }
    
}
