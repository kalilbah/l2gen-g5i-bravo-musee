package musee;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import utils.Coordonnees;

import java.util.List;

/**
 * Représente un musée avec ses différentes informations décrites dans un
 * fichier JSON.
 * 
 * Cette classe est utilisée pour convertir les objets JSON décrivant des
 * musées de France.
 * 
 * Elle contient des métadonnées telles que l'adresse, les coordonnées
 * géographiques,
 * la thématique, l'année de création, les protections patrimoniales, etc.
 * 
 * Elle est compatible avec la bibliothèque Jackson grâce aux annotations
 * {@code @JsonProperty}
 * et {@code @JsonIgnoreProperties}.
 * 
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Musee {

    /** Identifiant unique du musée. */
    @JsonProperty("identifiant")
    private String identifiant;

    /** Nom officiel du musée. */
    @JsonProperty("nom_officiel")
    private String nomOfficiel;

    /** Adresse postale du musée. */
    @JsonProperty("adresse")
    private String adresse;

    /** Lieu-dit ou localité du musée. */
    @JsonProperty("lieu")
    private String lieu;

    /** Code postal du musée. */
    @JsonProperty("code_postal")
    private String codePostal;

    /** Ville où se situe le musée. */
    @JsonProperty("ville")
    private String ville;

    /** Région administrative du musée. */
    @JsonProperty("region")
    private String region;

    /** Département du musée. */
    @JsonProperty("departement")
    private String departement;

    /** URL du site web du musée. */
    @JsonProperty("url")
    private String url;

    /** Numéro de téléphone du musée. */
    @JsonProperty("telephone")
    private String telephone;

    /** Catégorie du musée (ex : Musée de France). */
    @JsonProperty("categorie")
    private String categorie;

    /** Liste des domaines thématiques abordés par le musée. */
    @JsonProperty("domaine_thematique")
    private List<String> domaineThematique;

    /** Histoire du musée. */
    @JsonProperty("histoire")
    private String histoire;

    /** Atouts majeurs du musée. */
    @JsonProperty("atout")
    private String atout;

    /** Thèmes abordés par le musée. */
    @JsonProperty("themes")
    private String themes;

    /** Artiste principal ou associé au musée. */
    @JsonProperty("artiste")
    private String artiste;

    /** Personnage phare mis en valeur par le musée. */
    @JsonProperty("personnage_phare")
    private String personnagePhare;

    /** Intérêt culturel ou touristique du musée. */
    @JsonProperty("interet")
    private String interet;

    /** Type de protection architecturale du bâtiment. */
    @JsonProperty("protection_batiment")
    private String protectionBatiment;

    /** Type de protection de l’espace naturel ou historique. */
    @JsonProperty("protection_espace")
    private String protectionEspace;

    /** Référence MER (base patrimoine). */
    @JsonProperty("refmer")
    private String refmer;

    /** Année de création du musée. */
    @JsonProperty("annee_creation")
    private String anneeCreation;

    /** Date de dernière mise à jour des données. */
    @JsonProperty("date_de_mise_a_jour")
    private String dateDeMiseAJour;

    /** Coordonnées géographiques du musée. */
    @JsonProperty("coordonnees")
    private Coordonnees coordonnees;

    // Getters et Setters avec leurs descriptions sont implicites via IDE/Javadoc
    // standard.

    /**
     * Représentation textuelle de l'objet Musee.
     * 
     * @return une chaîne décrivant toutes les propriétés du musée.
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
