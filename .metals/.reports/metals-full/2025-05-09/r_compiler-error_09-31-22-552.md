file://<WORKSPACE>/src/app/App.java
### java.util.NoSuchElementException: next on empty iterator

occurred in the presentation compiler.

presentation compiler configuration:
Scala version: 3.3.3
Classpath:
<HOME>/.cache/coursier/v1/https/repo1.maven.org/maven2/org/scala-lang/scala3-library_3/3.3.3/scala3-library_3-3.3.3.jar [exists ], <HOME>/.cache/coursier/v1/https/repo1.maven.org/maven2/org/scala-lang/scala-library/2.13.12/scala-library-2.13.12.jar [exists ]
Options:



action parameters:
uri: file://<WORKSPACE>/src/app/App.java
text:
```scala
package app;

import javax.swing.SwingUtilities;
import fr.univrennes.istic.l2gen.geometrie.*;
import fr.univrennes.istic.l2gen.visustats.DiagBarres;
import musee.ensembleMusees;
import musee.ensembleMusees;
import ui.StatMuseeApp;

/**
 * Classe principale de l'application de statistiques sur les musées.
 * 
 * Cette classe initialise les données des musées à partir d'un fichier JSON
 * et lance l'interface graphique Swing permettant la visualisation
 * des statistiques.
 * 
 * L'application repose sur les classes du package
 * {@code fr.univrennes.istic.l2gen}
 * ainsi que sur les classes {@code Musees} pour la gestion des données et
 * {@code StatMuseeApp} pour l'affichage graphique.
 * 
 * @author (votre nom ici)
 */
public class App {

    /**
     * Méthode principale qui démarre l'application.
     * 
     * @param args les arguments de la ligne de commande (non utilisés ici)
     */
    public static void main(String[] args) {
        // Charge des données des musées à partir du fichier JSON
        ensembleMusees musees = new ensembleMusees("src/ressources/json/musees-de-france-base-museofile.json");

        // Lance l'interface graphique sur le thread de l'interface Swing
        SwingUtilities.invokeLater(() -> new StatMuseeApp("Repartition du nombre des musées correspondant au domaine séléctionner par rapport a le Zone géographique choisi", musees));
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