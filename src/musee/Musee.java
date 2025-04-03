package musee;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import utils.Coordonnees;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Musee {

    @JsonProperty("identifiant")
    private String identifiant;

    @JsonProperty("nom_officiel")
    private String nomOfficiel;

    @JsonProperty("adresse")
    private String adresse;

    @JsonProperty("lieu")
    private String lieu;

    @JsonProperty("code_postal")
    private String codePostal;

    @JsonProperty("ville")
    private String ville;

    @JsonProperty("region")
    private String region;

    @JsonProperty("departement")
    private String departement;

    @JsonProperty("url")
    private String url;

    @JsonProperty("telephone")
    private String telephone;

    @JsonProperty("categorie")
    private String categorie;

    @JsonProperty("domaine_thematique")
    private List<String> domaineThematique;  // ⚡️ Changement en List<String>

    @JsonProperty("histoire")
    private String histoire;

    @JsonProperty("atout")
    private String atout;

    @JsonProperty("themes")
    private String themes;

    @JsonProperty("artiste")
    private String artiste;

    @JsonProperty("personnage_phare")
    private String personnagePhare;

    @JsonProperty("interet")
    private String interet;

    @JsonProperty("protection_batiment")
    private String protectionBatiment;

    @JsonProperty("protection_espace")
    private String protectionEspace;

    @JsonProperty("refmer")
    private String refmer;

    @JsonProperty("annee_creation")
    private String anneeCreation;

    @JsonProperty("date_de_mise_a_jour")
    private String dateDeMiseAJour;

    @JsonProperty("coordonnees")
    private Coordonnees coordonnees;  // ⚡️ Changement en double[] pour plus d'efficacité

    // ✅ Getters et Setters
    public String getIdentifiant() { return identifiant; }
    public void setIdentifiant(String identifiant) { this.identifiant = identifiant; }

    public String getNomOfficiel() { return nomOfficiel; }
    public void setNomOfficiel(String nomOfficiel) { this.nomOfficiel = nomOfficiel; }

    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }

    public String getLieu() { return lieu; }
    public void setLieu(String lieu) { this.lieu = lieu; }

    public String getCodePostal() { return codePostal; }
    public void setCodePostal(String codePostal) { this.codePostal = codePostal; }

    public String getVille() { return ville; }
    public void setVille(String ville) { this.ville = ville; }

    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }

    public String getDepartement() { return departement; }
    public void setDepartement(String departement) { this.departement = departement; }

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public String getCategorie() { return categorie; }
    public void setCategorie(String categorie) { this.categorie = categorie; }

    public List<String> getDomaineThematique() { return domaineThematique; }
    public void setDomaineThematique(List<String> domaineThematique) { this.domaineThematique = domaineThematique; }

    public String getHistoire() { return histoire; }
    public void setHistoire(String histoire) { this.histoire = histoire; }

    public String getAtout() { return atout; }
    public void setAtout(String atout) { this.atout = atout; }

    public String getThemes() { return themes; }
    public void setThemes(String themes) { this.themes = themes; }

    public String getArtiste() { return artiste; }
    public void setArtiste(String artiste) { this.artiste = artiste; }

    public String getPersonnagePhare() { return personnagePhare; }
    public void setPersonnagePhare(String personnagePhare) { this.personnagePhare = personnagePhare; }

    public String getInteret() { return interet; }
    public void setInteret(String interet) { this.interet = interet; }

    public String getProtectionBatiment() { return protectionBatiment; }
    public void setProtectionBatiment(String protectionBatiment) { this.protectionBatiment = protectionBatiment; }

    public String getProtectionEspace() { return protectionEspace; }
    public void setProtectionEspace(String protectionEspace) { this.protectionEspace = protectionEspace; }

    public String getRefmer() { return refmer; }
    public void setRefmer(String refmer) { this.refmer = refmer; }

    public String getAnneeCreation() { return anneeCreation; }
    public void setAnneeCreation(String anneeCreation) { this.anneeCreation = anneeCreation; }

    public String getDateDeMiseAJour() { return dateDeMiseAJour; }
    public void setDateDeMiseAJour(String dateDeMiseAJour) { this.dateDeMiseAJour = dateDeMiseAJour; }

    public Coordonnees getCoordonnees() {
        return coordonnees;
    }

    public void setCoordonnees(Coordonnees coordonnees) {
        this.coordonnees = coordonnees;
    }

    private Coordonnees coordonnees;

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

