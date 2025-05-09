file://<WORKSPACE>/src/ui/generateurDiagramme.java
### java.util.NoSuchElementException: next on empty iterator

occurred in the presentation compiler.

presentation compiler configuration:
Scala version: 3.3.3
Classpath:
<HOME>/.cache/coursier/v1/https/repo1.maven.org/maven2/org/scala-lang/scala3-library_3/3.3.3/scala3-library_3-3.3.3.jar [exists ], <HOME>/.cache/coursier/v1/https/repo1.maven.org/maven2/org/scala-lang/scala-library/2.13.12/scala-library-2.13.12.jar [exists ]
Options:



action parameters:
uri: file://<WORKSPACE>/src/ui/generateurDiagramme.java
text:
```scala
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
import musee.Musee;
import musee.ensembleMusees;
import java.util.stream.Collectors;
import java.util.stream.Stream;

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
        // Ajout d'une seule série au diagramme
        diagramme.ajouterDonnees("sur " + s, valeurs);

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
        // Vérifie si 'zone' est un département
        boolean estDepartement = musees.getDepartements().contains(zone);
        Stream<Musee> fluxMusees = musees.getMusees().stream();

        if (estDepartement) {
            fluxMusees = fluxMusees.filter(m -> m.getDepartement().equals(zone));
        } else {
            fluxMusees = fluxMusees.filter(m -> m.getRegion().equals(zone));
        }

        // Filtrage par domaine thématique
        return (int) fluxMusees
                .filter(m -> m.getDomaineThematique() != null &&
                            m.getDomaineThematique().contains(domaine))
                .count();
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