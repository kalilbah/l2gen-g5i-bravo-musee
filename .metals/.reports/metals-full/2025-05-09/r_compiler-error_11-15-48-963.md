file://<WORKSPACE>/src/musee/ensembleMusees.java
### java.util.NoSuchElementException: next on empty iterator

occurred in the presentation compiler.

presentation compiler configuration:
Scala version: 3.3.3
Classpath:
<HOME>/.cache/coursier/v1/https/repo1.maven.org/maven2/org/scala-lang/scala3-library_3/3.3.3/scala3-library_3-3.3.3.jar [exists ], <HOME>/.cache/coursier/v1/https/repo1.maven.org/maven2/org/scala-lang/scala-library/2.13.12/scala-library-2.13.12.jar [exists ]
Options:



action parameters:
uri: file://<WORKSPACE>/src/musee/ensembleMusees.java
text:
```scala

package musee;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.*;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toList;
import musee.*;

/**
 * La classe {@code Musees} permet de gérer une collection de musées à partir
 * d’un fichier JSON.
 * 
 */

// import org.apache.commons.lang3.StringUtils;
public class ensembleMusees {

    /**
     * Liste des musées chargés depuis le fichier JSON.
     */
    public List<Musee> musees;

    /**
     * Structure de correspondance entre régions et départements.
     * <p>
     * La clé est le nom d'un département, et la valeur est la liste des régions
     * associées.
     * </p>
     */
    private HashMap<String, List<String>> regionsByDepartement;

    /**
     * Liste des domaines thématiques présents dans l’ensemble des musées.
     */
    private List<String> domainesThematiques;

    /**
     * Structure de données générale utilisée pour des extensions ou traitements
     * supplémentaires.
     */
    protected Map<String, List<String>> map;

    /**
     * Constructeur principal : charge les musées à partir du fichier JSON.
     *
     * @param pathName chemin d'accès au fichier JSON contenant la liste des musées
     * @throws RuntimeException en cas d'erreur lors de la lecture ou du parsing du
     *                          fichier JSON
     */
    public ensembleMusees(String pathName) {
        this.map = new HashMap<>();
        try {
            ObjectMapper mapper = new ObjectMapper();
            File jsonFile = new File(pathName);
            musees = mapper.readValue(jsonFile, new TypeReference<List<Musee>>() {
            });
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        init_regionsDepartement();
        init_domaineThematiques();
    }

    /**
     * Constructeur secondaire prenant une liste de musées.
     * <p>
     * Permet d'initialiser l'objet avec des données déjà chargées ou filtrées.
     * </p>
     *
     * @param musees liste de musées à utiliser pour initialisation
     */
    public ensembleMusees(List<Musee> musees) {
        this.musees = musees;
        init_regionsDepartement();
    }

    /**
     * Initialise la structure {@code regionsByDepartement}
     * qui associe à chaque région la liste des départements qui y sont présents.
     */
    public void init_regionsDepartement() {
        List<String> listeRegion = musees.stream().map(e -> e.getRegion()).distinct().collect(toList());
        this.regionsByDepartement = new HashMap<>();
        for (String region : listeRegion) {
            List<String> listeDepartements = musees.stream()
                    .filter(e -> e.getRegion().equals(region))
                    .map(e -> e.getDepartement()).distinct().collect(toList());
            this.regionsByDepartement.put(region, listeDepartements);
        }
    }

    /**
     * Retourne la liste des départements associés à une région donnée.
     * 
     * @param region le nom de la région
     * @return liste des départements de cette région
     */
    public List<String> getDepartementsByRegions(String region) {
        return this.regionsByDepartement.get(region);
    }

    /**
     * Retourne la liste des régions disponibles dans les données.
     * 
     * @return liste des régions
     */
    public List<String> getRegions() {
        return this.regionsByDepartement.keySet().stream().collect(toList());
    }

    /**
     * Retourne la liste unique de tous les départements présents dans toutes les
     * régions.
     * 
     * @return liste des départements
     */
    public List<String> getDepartements() {
        List<String> listeDepartements = this.getRegions().stream()
                .map(reg -> this.getDepartementsByRegions(reg))
                .flatMap(List::stream).distinct().collect(toList());
        return listeDepartements;
    }

    /**
     * Retourne la liste des musées chargés.
     * 
     * @return liste d'objets {@link Musee}
     */
    public List<Musee> getMusees() {
        return musees;
    }

    /**
     * Renvoie un nouvel objet {@code Musees} basé sur un identifiant donné.
     * 
     * @param id identifiant du musée
     * @return un objet {@code Musees} avec le musée correspondant
     */
    public Musee getMuseesById(String id) {
        Musee musee = new Musee();
        return new Musee(); // À compléter
    }

    /**
     * Retourne une représentation textuelle de l'objet {@code Musees}.
     * 
     * @return description sous forme de chaîne de caractères
     */
    @Override
    public String toString() {
        return "Musees{" +
                "musees=" + musees +
                '}';
    }

    /**
     * Initialise la liste des domaines thématiques à partir des musées chargés.
     */
    public void init_domaineThematiques() {
        if (musees == null) {
            this.domainesThematiques = new ArrayList<>();
            return;
        }
    
        this.domainesThematiques = musees.stream()
                .map(musee -> {
                    // Vérifie que le domaine thématique n'est pas null
                    List<String> domaine = musee.getDomaineThematique();
                    return domaine != null ? domaine : new ArrayList<String>();
                })
                .flatMap(List::stream)  // Déroule les listes en éléments uniques
                .flatMap(m -> Arrays.stream(m.toLowerCase().split(",")))  // Sépare les domaines
                .distinct()  // Élimine les doublons
                .collect(Collectors.toList());
    }
    

    /**
     * Retourne la liste des domaines thématiques extraits des musées.
     * 
     * @return liste des domaines thématiques
     */
    public List<String> getDomainesThematiques() {
        return (domainesThematiques != null) ? domainesThematiques : new ArrayList<>();
    }

    /**
     * Méthode pour effectuer un filtrage.
     * 
     * Cette méthode initialise la map interne {@code map} en associant à chaque
     * musée (via son nom officiel) une liste de chaînes contenant sa région, son
     * département et l'ensemble de ses domaines thématiques.
     * 
     * Elle permet de créer une structure clé-valeur utile pour des traitements ou
     * recherches ultérieures basés sur des critères régionaux, départementaux ou
     * thématiques.
     * 
     */
    public void filtre() {
        this.map = new HashMap<>();
        for (Musee m : this.musees) {
            String nom = m.getNomOfficiel();
            String region = m.getRegion();
            String departement = m.getDepartement();
            List<String> domaine = m.getDomaineThematique();

            List<String> autresAttributs = new ArrayList<>();
            autresAttributs.add(region);
            autresAttributs.add(departement);
            autresAttributs.addAll(domaine);

            this.map.put(nom, autresAttributs);
        }
    }

    public List<Musee> getMuseesParDomaines(List<String> domainesSelectionnes, List<String> zonesSelectionnees) {
        return musees.stream()
            .filter(m -> {
                List<String> domainesMusee = m.getDomaineThematique();
                String region = m.getRegion();
                String departement = m.getDepartement();
    
                boolean correspondZone = zonesSelectionnees.contains(region) || zonesSelectionnees.contains(departement);
                if (!correspondZone) return false;
    
                if (domainesMusee == null) return false;
    
                return domainesMusee.stream()
                    .map(String::toLowerCase)
                    .anyMatch(d -> domainesSelectionnes.stream()
                        .map(String::toLowerCase)
                        .anyMatch(d::contains));
            })
            .collect(Collectors.toList());
    }
    
    
    

    /**
    public Integer filtreTestExample(){
        return getMusees().stream()
                .filter(muse -> muse.getDepartement()=="quelquechose  " || muse.getDepartement()=="jsp") // les conditions
                .collect(Collectors.toList()).size();// compter le nombre d'occurence

    }

    public Object getIdentifiant() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getIdentifiant'");
    }*/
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