file://<WORKSPACE>/src/musee/Musee.java
### java.util.NoSuchElementException: next on empty iterator

occurred in the presentation compiler.

presentation compiler configuration:
Scala version: 3.3.3
Classpath:
<HOME>/.cache/coursier/v1/https/repo1.maven.org/maven2/org/scala-lang/scala3-library_3/3.3.3/scala3-library_3-3.3.3.jar [exists ], <HOME>/.cache/coursier/v1/https/repo1.maven.org/maven2/org/scala-lang/scala-library/2.13.12/scala-library-2.13.12.jar [exists ]
Options:



action parameters:
uri: file://<WORKSPACE>/src/musee/Musee.java
text:
```scala
package musee;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import utils.Coordonnees;

import java.util.List;

/**
 * Représente un musée avec ses informations administratives et géographiques.
 * 
 * Cette classe est utilisée pour désérialiser les objets JSON représentant des
 * musées
 * à partir de la base de données Museofile. Les annotations Jackson permettent
 * de faire correspondre les champs JSON avec les attributs de la classe.
 * 
 * Les propriétés inconnues dans le JSON sont ignorées grâce à l'annotation
 * {@code @JsonIgnoreProperties(ignoreUnknown = true)}.
 * 
 * Les champs suivants sont inclus : identifiant, nom officiel, adresse, lieu,
 * code postal, ville, région, département, et URL du musée.
 * 
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Musee {

    /**
     * Identifiant unique du musée dans la base de données.
     */
    @JsonProperty("identifiant")
    private String identifiant;

    /**
     * Nom officiel du musée.
     */
    @JsonProperty("nom_officiel")
    private String nomOfficiel;

    /**
     * Adresse postale du musée.
     */
    @JsonProperty("adresse")
    private String adresse;

    /**
     * Lieu-dit ou localité complémentaire.
     */
    @JsonProperty("lieu")
    private String lieu;

    /**
     * Code postal du musée.
     */
    @JsonProperty("code_postal")
    private String codePostal;

    /**
     * Ville où se situe le musée.
     */
    @JsonProperty("ville")
    private String ville;

    /**
     * Région administrative du musée.
     */
    @JsonProperty("region")
    private String region;

    /**
     * Département du musée.
     */
    @JsonProperty("departement")
    private String departement;

    /**
     * Adresse URL du site internet du musée (s'il existe).
     */
    @JsonProperty("url")
    private String url;

    /**
     * Numéro de téléphone du musée.
     */
    @JsonProperty("telephone")
    private String telephone;

    /**
     * Catégorie administrative ou typologique du musée.
     */
    @JsonProperty("categorie")
    private String categorie;

    /**
     * Domaines thématiques abordés par le musée.
     * Il peut s'agir de plusieurs thèmes (liste de chaînes).
     */
    @JsonProperty("domaine_thematique")
    private List<String> domaineThematique; // ⚡️ Changement en List<String>

    /**
     * Informations historiques sur le musée (origine, création...).
     */
    @JsonProperty("histoire")
    private String histoire;

    /**
     * Atouts ou points forts du musée (expositions, collections...).
     */
    @JsonProperty("atout")
    private String atout;

    /**
     * Thèmes généraux représentés dans les collections du musée.
     */
    @JsonProperty("themes")
    private String themes;

    /**
     * Artiste majeur lié au musée ou aux œuvres exposées.
     */
    @JsonProperty("artiste")
    private String artiste;

    /**
     * Personnage historique ou emblématique associé au musée.
     */
    @JsonProperty("personnage_phare")
    private String personnagePhare;

    /**
     * Intérêt patrimonial, culturel ou scientifique du musée.
     */
    @JsonProperty("interet")
    private String interet;

    /**
     * Statut de protection du bâtiment hébergeant le musée (ex : Monument
     * historique).
     */
    @JsonProperty("protection_batiment")
    private String protectionBatiment;

    /**
     * Statut de protection de l’espace environnant (ex : site classé).
     */
    @JsonProperty("protection_espace")
    private String protectionEspace;

    /**
     * Référence dans la base MER (Médiathèque de l’architecture et du patrimoine),
     * si disponible.
     */
    @JsonProperty("refmer")
    private String refmer;

    /**
     * Année de création du musée.
     */
    @JsonProperty("annee_creation")
    private String anneeCreation;

    /**
     * Date de dernière mise à jour des informations du musée.
     */
    @JsonProperty("date_de_mise_a_jour")
    private String dateDeMiseAJour;

    /**
     * Coordonnées géographiques du musée (latitude, longitude).
     */
    @JsonProperty("coordonnees")
    private Coordonnees coordonnees; // ⚡️ Changement en double[] pour plus d'efficacité

    // Getters et Setters

    /**
     * Retourne l'identifiant du musée.
     *
     * @return l'identifiant
     */
    public String getIdentifiant() {
        return identifiant;
    }

    /**
     * Définit l'identifiant du musée.
     *
     * @param identifiant identifiant à affecter
     */
    public void setIdentifiant(String identifiant) {
        this.identifiant = identifiant;
    }

    /**
     * Retourne le nom officiel du musée.
     *
     * @return le nom officiel
     */
    public String getNomOfficiel() {
        return nomOfficiel;
    }

    /**
     * Définit le nom officiel du musée.
     *
     * @param nomOfficiel nom à affecter
     */
    public void setNomOfficiel(String nomOfficiel) {
        this.nomOfficiel = nomOfficiel;
    }

    /**
     * Retourne l'adresse du musée.
     *
     * @return l'adresse
     */
    public String getAdresse() {
        return adresse;
    }

    /**
     * Définit l'adresse du musée.
     *
     * @param adresse adresse à affecter
     */
    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    /**
     * Retourne le lieu-dit ou la localité complémentaire.
     *
     * @return le lieu
     */
    public String getLieu() {
        return lieu;
    }

    /**
     * Définit le lieu-dit ou la localité complémentaire du musée.
     *
     * @param lieu le lieu à affecter
     */
    public void setLieu(String lieu) {
        this.lieu = lieu;
    }

    /**
     * Retourne le code postal du musée.
     *
     * @return le code postal
     */
    public String getCodePostal() {
        return codePostal;
    }

    /**
     * Définit le code postal du musée.
     *
     * @param codePostal le code postal à affecter
     */
    public void setCodePostal(String codePostal) {
        this.codePostal = codePostal;
    }

    /**
     * Retourne la ville où se situe le musée.
     *
     * @return la ville
     */
    public String getVille() {
        return ville;
    }

    /**
     * Définit la ville où se situe le musée.
     *
     * @param ville la ville à affecter
     */
    public void setVille(String ville) {
        this.ville = ville;
    }

    /**
     * Retourne la région administrative du musée.
     *
     * @return la région
     */
    public String getRegion() {
        return region;
    }

    /**
     * Définit la région administrative du musée.
     *
     * @param region la région à affecter
     */
    public void setRegion(String region) {
        this.region = region;
    }

    /**
     * Retourne le département du musée.
     *
     * @return le département
     */
    public String getDepartement() {
        return departement;
    }

    /**
     * Définit le département du musée.
     *
     * @param departement le département à affecter
     */
    public void setDepartement(String departement) {
        this.departement = departement;
    }

    /**
     * Retourne l'URL du site internet du musée.
     *
     * @return l'URL du musée
     */
    public String getUrl() {
        return url;
    }

    /**
     * Définit l'URL du site internet du musée.
     *
     * @param url l'URL à affecter
     */
    public void setUrl(String url) {
        this.url = url;
    }

    /**
     * Retourne le numéro de téléphone du musée.
     *
     * @return le numéro de téléphone
     */
    public String getTelephone() {
        return telephone;
    }

    /**
     * Définit le numéro de téléphone du musée.
     *
     * @param telephone le numéro de téléphone à affecter
     */
    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    /**
     * Retourne la catégorie du musée.
     *
     * @return la catégorie
     */
    public String getCategorie() {
        return categorie;
    }

    /**
     * Définit la catégorie du musée.
     *
     * @param categorie la catégorie à affecter
     */
    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    /**
     * Retourne la liste des domaines thématiques du musée.
     *
     * @return les domaines thématiques
     */
    public List<String> getDomaineThematique() {
        return domaineThematique;
    }

    /**
     * Définit la liste des domaines thématiques du musée.
     *
     * @param domaineThematique la liste à affecter
     */
    public void setDomaineThematique(List<String> domaineThematique) {
        this.domaineThematique = domaineThematique;
    }

    /**
     * Retourne l'historique ou l'histoire du musée.
     *
     * @return l'histoire du musée
     */
    public String getHistoire() {
        return histoire;
    }

    /**
     * Définit l'histoire du musée.
     *
     * @param histoire l'histoire à affecter
     */
    public void setHistoire(String histoire) {
        this.histoire = histoire;
    }

    /**
     * Retourne les atouts ou points forts du musée.
     *
     * @return les atouts du musée
     */
    public String getAtout() {
        return atout;
    }

    /**
     * Définit les atouts ou points forts du musée.
     *
     * @param atout les atouts à affecter
     */
    public void setAtout(String atout) {
        this.atout = atout;
    }

    /**
     * Retourne les thèmes généraux représentés dans le musée.
     *
     * @return les thèmes
     */
    public String getThemes() {
        return themes;
    }

    /**
     * Définit les thèmes généraux représentés dans le musée.
     *
     * @param themes les thèmes à affecter
     */
    public void setThemes(String themes) {
        this.themes = themes;
    }

    /**
     * Retourne le nom de l'artiste majeur lié au musée.
     *
     * @return le nom de l'artiste
     */
    public String getArtiste() {
        return artiste;
    }

    /**
     * Définit le nom de l'artiste majeur lié au musée.
     *
     * @param artiste le nom de l'artiste à affecter
     */
    public void setArtiste(String artiste) {
        this.artiste = artiste;
    }

    /**
     * Retourne le personnage phare associé au musée.
     *
     * @return le personnage phare
     */
    public String getPersonnagePhare() {
        return personnagePhare;
    }

    /**
     * Définit le personnage phare associé au musée.
     *
     * @param personnagePhare le personnage à affecter
     */
    public void setPersonnagePhare(String personnagePhare) {
        this.personnagePhare = personnagePhare;
    }

    /**
     * Retourne l’intérêt patrimonial ou culturel du musée.
     *
     * @return l’intérêt du musée
     */
    public String getInteret() {
        return interet;
    }

    /**
     * Définit l’intérêt patrimonial ou culturel du musée.
     *
     * @param interet l’intérêt à affecter
     */
    public void setInteret(String interet) {
        this.interet = interet;
    }

    /**
     * Retourne le statut de protection du bâtiment du musée.
     *
     * @return la protection du bâtiment
     */
    public String getProtectionBatiment() {
        return protectionBatiment;
    }

    /**
     * Définit le statut de protection du bâtiment du musée.
     *
     * @param protectionBatiment la protection à affecter
     */
    public void setProtectionBatiment(String protectionBatiment) {
        this.protectionBatiment = protectionBatiment;
    }

    /**
     * Retourne le statut de protection de l'espace environnant du musée.
     *
     * @return la protection de l’espace
     */
    public String getProtectionEspace() {
        return protectionEspace;
    }

    /**
     * Définit le statut de protection de l'espace environnant du musée.
     *
     * @param protectionEspace la protection à affecter
     */
    public void setProtectionEspace(String protectionEspace) {
        this.protectionEspace = protectionEspace;
    }

    /**
     * Retourne la référence dans la base MER (Médiathèque de l'architecture et du
     * patrimoine).
     *
     * @return la référence MER
     */
    public String getRefmer() {
        return refmer;
    }

    /**
     * Définit la référence dans la base MER.
     *
     * @param refmer la référence à affecter
     */
    public void setRefmer(String refmer) {
        this.refmer = refmer;
    }

    /**
     * Retourne l'année de création du musée.
     *
     * @return l'année de création
     */
    public String getAnneeCreation() {
        return anneeCreation;
    }

    /**
     * Définit l'année de création du musée.
     *
     * @param anneeCreation l'année à affecter
     */
    public void setAnneeCreation(String anneeCreation) {
        this.anneeCreation = anneeCreation;
    }

    /**
     * Retourne la date de dernière mise à jour des informations du musée.
     *
     * @return la date de mise à jour
     */
    public String getDateDeMiseAJour() {
        return dateDeMiseAJour;
    }

    /**
     * Définit la date de dernière mise à jour des informations du musée.
     *
     * @param dateDeMiseAJour la date à affecter
     */
    public void setDateDeMiseAJour(String dateDeMiseAJour) {
        this.dateDeMiseAJour = dateDeMiseAJour;
    }

    /**
     * Retourne les coordonnées géographiques du musée.
     *
     * @return les coordonnées
     */
    public Coordonnees getCoordonnees() {
        return coordonnees;
    }

    /**
     * Définit les coordonnées géographiques du musée.
     *
     * @param coordonnees les coordonnées à affecter
     */
    public void setCoordonnees(Coordonnees coordonnees) {
        this.coordonnees = coordonnees;
    }

    /**
     * Retourne une représentation textuelle complète de l'objet {@code Musee}.
     *
     * @return chaîne de caractères représentant le musée et ses attributs
     */
    @Override
    public String toString() {
        return "Musee{" +
                "identifiant='" + identifiant + '\'' +
                ", nomOfficiel='" + nomOfficiel + '\'' +
                ", adresse='" + adresse + '\'' +
                ", lieu='" + lieu + '\'' +
                ", codePostal='" + codePostal + '\'' +
                ", ville='" + ville + '\'' +
                ", region='" + region + '\'' +
                ", departement='" + departement + '\'' +
                ", url='" + url + '\'' +
                ", telephone='" + telephone + '\'' +
                ", categorie='" + categorie + '\'' +
                ", domaineThematique=" + domaineThematique +
                ", histoire='" + histoire + '\'' +
                ", atout='" + atout + '\'' +
                ", themes='" + themes + '\'' +
                ", artiste='" + artiste + '\'' +
                ", personnagePhare='" + personnagePhare + '\'' +
                ", interet='" + interet + '\'' +
                ", protectionBatiment='" + protectionBatiment + '\'' +
                ", protectionEspace='" + protectionEspace + '\'' +
                ", refmer='" + refmer + '\'' +
                ", anneeCreation='" + anneeCreation + '\'' +
                ", dateDeMiseAJour='" + dateDeMiseAJour + '\'' +
                ", coordonnees=" + coordonnees +
                '}';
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