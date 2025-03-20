package musee;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.LinkedList;


import com.fasterxml.jackson.databind.ObjectMapper;

public class Musee {
    private String identifiant;
    private String nom_officiel;
    private String adresse;
    private String lieu;
    private Integer code_postal;
    private String ville;
    private String region;
    private String departement;
    private String url;
    private String telephone;
    private String categorie;
    private LinkedList<String> domaine_thematique ;
    private String histoire;
    private String atout;
    private String themes;
    private String artiste;
    private String personnage_phare;
    private String interet;
    private String protection_batiment;
    private String protection_espace;
    private String refmer;
    private String annee_creation;
    private String date_de_mise_a_jour;
    private LinkedList<Double> coordonnees;

    public Musee(String identifiant, String nom_officiel, String adresse, String lieu, Integer code_postal, String ville, String region, String departement, String url, String telephone, String categorie, LinkedList<String> domaine_thematique, String histoire, String atout, String themes, String artiste, String personnage_phare, String interet, String protection_batiment, String protection_espace, String refmer, String annee_creation, String date_de_mise_a_jour, LinkedList<Double> coordonnees) {
        this.identifiant = identifiant;
        this.nom_officiel = nom_officiel;
        this.adresse = adresse;
        this.lieu = lieu;
        this.code_postal = code_postal;
        this.ville = ville;
        this.region = region;
        this.departement = departement;
        this.url = url;
        this.telephone = telephone;
        this.categorie = categorie;
        this.domaine_thematique = domaine_thematique;
        this.histoire = histoire;
        this.atout = atout;
        this.themes = themes;
        this.artiste = artiste;
        this.personnage_phare = personnage_phare;
        this.interet = interet;
        this.protection_batiment = protection_batiment;
        this.protection_espace = protection_espace;
        this.refmer = refmer;
        this.annee_creation = annee_creation;
        this.date_de_mise_a_jour = date_de_mise_a_jour;
        this.coordonnees = coordonnees;
    }

    public String getIdentifiant() {
        return identifiant;
    }

    public void setIdentifiant(String identifiant) {
        this.identifiant = identifiant;
    }

    public String getNom_officiel() {
        return nom_officiel;
    }

    public void setNom_officiel(String nom_officiel) {
        this.nom_officiel = nom_officiel;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getLieu() {
        return lieu;
    }

    public void setLieu(String lieu) {
        this.lieu = lieu;
    }

    public Integer getCode_postal() {
        return code_postal;
    }

    public void setCode_postal(Integer code_postal) {
        this.code_postal = code_postal;
    }

    public String getVille() {
        return ville;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getDepartement() {
        return departement;
    }

    public void setDepartement(String departement) {
        this.departement = departement;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getCategorie() {
        return categorie;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    public LinkedList<String> getDomaine_thematique() {
        return domaine_thematique;
    }

    public void setDomaine_thematique(LinkedList<String> domaine_thematique) {
        this.domaine_thematique = domaine_thematique;
    }

    public String getHistoire() {
        return histoire;
    }

    public void setHistoire(String histoire) {
        this.histoire = histoire;
    }

    public String getAtout() {
        return atout;
    }

    public void setAtout(String atout) {
        this.atout = atout;
    }

    public String getThemes() {
        return themes;
    }

    public void setThemes(String themes) {
        this.themes = themes;
    }

    public String getArtiste() {
        return artiste;
    }

    public void setArtiste(String artiste) {
        this.artiste = artiste;
    }

    public String getPersonnage_phare() {
        return personnage_phare;
    }

    public void setPersonnage_phare(String personnage_phare) {
        this.personnage_phare = personnage_phare;
    }

    public String getInteret() {
        return interet;
    }

    public void setInteret(String interet) {
        this.interet = interet;
    }

    public String getProtection_batiment() {
        return protection_batiment;
    }

    public void setProtection_batiment(String protection_batiment) {
        this.protection_batiment = protection_batiment;
    }

    public String getProtection_espace() {
        return protection_espace;
    }

    public void setProtection_espace(String protection_espace) {
        this.protection_espace = protection_espace;
    }

    public String getRefmer() {
        return refmer;
    }

    public void setRefmer(String refmer) {
        this.refmer = refmer;
    }

    public String getAnnee_creation() {
        return annee_creation;
    }

    public void setAnnee_creation(String annee_creation) {
        this.annee_creation = annee_creation;
    }

    public String getDate_de_mise_a_jour() {
        return date_de_mise_a_jour;
    }

    public void setDate_de_mise_a_jour(String date_de_mise_a_jour) {
        this.date_de_mise_a_jour = date_de_mise_a_jour;
    }

    public LinkedList<Double> getCoordonnees() {
        return coordonnees;
    }

    public void setCoordonnees(LinkedList<Double> coordonnees) {
        this.coordonnees = coordonnees;
    }





    public void init(){
        //Path chemin = Paths.get("src/resources/chemin.musees-de-france-base-museofile.json");

    }





}
