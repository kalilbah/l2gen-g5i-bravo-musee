file://<WORKSPACE>/src/musee/Rapport.java
### java.util.NoSuchElementException: next on empty iterator

occurred in the presentation compiler.

presentation compiler configuration:
Scala version: 3.3.3
Classpath:
<HOME>/.cache/coursier/v1/https/repo1.maven.org/maven2/org/scala-lang/scala3-library_3/3.3.3/scala3-library_3-3.3.3.jar [exists ], <HOME>/.cache/coursier/v1/https/repo1.maven.org/maven2/org/scala-lang/scala-library/2.13.12/scala-library-2.13.12.jar [exists ]
Options:



action parameters:
uri: file://<WORKSPACE>/src/musee/Rapport.java
text:
```scala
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

        String svgPath = "svg/quoiquoibeh.svg";
        if (Files.exists(Paths.get(svgPath))) {
            String svgContent = Files.readString(Paths.get(svgPath));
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