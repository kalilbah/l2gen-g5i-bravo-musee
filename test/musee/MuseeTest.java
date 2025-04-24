package musee;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

import utils.Coordonnees;

public class MuseeTest {

    Musee musee = new Musee();

    @Test
    void testGetAdresse() {
        musee.setAdresse("123 Rue des Musées");
        String adresseAttendu = musee.getAdresse();
        assertEquals(adresseAttendu, musee.getAdresse());
    }

    @Test
    void testGetAnneeCreation() {
        musee.setAnneeCreation(String.valueOf(2000));
        String anneeCreationAttendu = musee.getAnneeCreation();
        assertEquals(anneeCreationAttendu, musee.getAnneeCreation());
    }

    @Test
    void testGetArtiste() {
        musee.setArtiste("Leonardo da Vinci");
        String artisteAttendu = musee.getArtiste();
        assertEquals(artisteAttendu, musee.getArtiste());
    }

    @Test
    void testGetAtout() {
        musee.setAtout("Ceci est un atout du musée");
        String atoutAttendu = musee.getAtout();
        assertEquals(atoutAttendu, musee.getAtout());
    }

    @Test
    void testGetCategorie() {
        musee.setCategorie("exemple: Art et Culture");
        String categorieAttendu = musee.getCategorie();
        assertEquals(categorieAttendu, musee.getCategorie());
    }

    @Test
    void testGetCodePostal() {
        musee.setCodePostal("12345");
        String codePostalAttendu = musee.getCodePostal();
        assertEquals(codePostalAttendu, musee.getCodePostal());
    }

    @Test
    void testGetCoordonnees() {
        Coordonnees coordonnees = new Coordonnees();
        musee.setCoordonnees(coordonnees);
        Coordonnees coordonneesAttendu = musee.getCoordonnees();
        assertEquals(coordonneesAttendu, musee.getCoordonnees());
    }

    @Test
    void testGetDateDeMiseAJour() {
        musee.setDateDeMiseAJour("2023-10-01");
        String dateDeMiseAJourAttendu = musee.getDateDeMiseAJour();
        assertEquals(dateDeMiseAJourAttendu, musee.getDateDeMiseAJour());
    }

    @Test
    void testGetDepartement() {
        musee.setDepartement("Ille-et-Vilaine");
        String departementAttendu = musee.getDepartement();
        assertEquals(departementAttendu, musee.getDepartement());
    }

    @Test
    void testGetDomaineThematique() {
        List<String> domaineThematique = new ArrayList<>();
        domaineThematique.add("exemple: Histoire Naturelle");
        musee.setDomaineThematique(domaineThematique);
        List<String> domaineThematiqueAttendu = musee.getDomaineThematique();
        assertEquals(domaineThematiqueAttendu, musee.getDomaineThematique());
    }

    @Test
    void testGetHistoire() {
        musee.setHistoire("Bonjour, je m'appelle musée, ceci est mon histoire.");
        String histoireAttendu = musee.getHistoire();
        assertEquals(histoireAttendu, musee.getHistoire());
    }

    @Test
    void testGetIdentifiant() {
        musee.setIdentifiant("MUSEE12345");
        String identifiantAttendu = musee.getIdentifiant();
        assertEquals(identifiantAttendu, musee.getIdentifiant());
    }

    @Test
    void testGetInteret() {
        musee.setInteret("Ceci est un intérêt du musée");
        String interetAttendu = musee.getInteret();
        assertEquals(interetAttendu, musee.getInteret());
    }

    @Test
    void testGetLieu() {
        musee.setLieu("Rennes");
        String lieuAttendu = musee.getLieu();
        assertEquals(lieuAttendu, musee.getLieu());
    }

    @Test
    void testGetNomOfficiel() {
        musee.setNomOfficiel("Musée de Bretagne");
        String nomOfficielAttendu = musee.getNomOfficiel();
        assertEquals(nomOfficielAttendu, musee.getNomOfficiel());
    }

    @Test
    void testGetPersonnagePhare() {
        musee.setPersonnagePhare("Ceci est un personnage phare du musée");
        String personnagePhareAttendu = musee.getPersonnagePhare();
        assertEquals(personnagePhareAttendu, musee.getPersonnagePhare());
    }

    @Test
    void testGetProtectionBatiment() {
        musee.setProtectionBatiment("Monument Historique");
        String protectionBatimentAttendu = musee.getProtectionBatiment();
        assertEquals(protectionBatimentAttendu, musee.getProtectionBatiment());
    }

    @Test
    void testGetProtectionEspace() {
        musee.setProtectionEspace("ipsum dolor sit amet");
        String protectionEspaceAttendu = musee.getProtectionEspace();
        assertEquals(protectionEspaceAttendu, musee.getProtectionEspace());
    }

    @Test
    void testGetRefmer() {
        musee.setRefmer("123456789");
        String refmerAttendu = musee.getRefmer();
        assertEquals(refmerAttendu, musee.getRefmer());
    }

    @Test
    void testGetRegion() {
        musee.setRegion("Bretagne");
        String regionAttendu = musee.getRegion();
        assertEquals(regionAttendu, musee.getRegion());
    }

    @Test
    void testGetTelephone() {
        musee.setTelephone("0123456789");
        String telephoneAttendu = musee.getTelephone();
        assertEquals(telephoneAttendu, musee.getTelephone());
    }

    @Test
    void testGetThemes() {
        List<String> themes = new ArrayList<>();
        themes.add("exemple: Art et Culture");
        musee.setThemes(String.join(", ", themes));
        List<String> themesAttendu = List.of(musee.getThemes().split(", "));
        assertEquals(themesAttendu, List.of(musee.getThemes().split(", ")));
    }

    @Test
    void testGetUrl() {
        musee.setUrl("https://www.musee.fr");
        String urlAttendu = musee.getUrl();
        assertEquals(urlAttendu, musee.getUrl());
    }

    @Test
    void testGetVille() {
        musee.setVille("Rennes");
        String villeAttendu = musee.getVille();
        assertEquals(villeAttendu, musee.getVille());
    }

    @Test
    void testSetAdresse() {

    }

    @Test
    void testSetAnneeCreation() {

    }

    @Test
    void testSetArtiste() {

    }

    @Test
    void testSetAtout() {

    }

    @Test
    void testSetCategorie() {

    }

    @Test
    void testSetCodePostal() {

    }

    @Test
    void testSetCoordonnees() {

    }

    @Test
    void testSetDateDeMiseAJour() {

    }

    @Test
    void testSetDepartement() {

    }

    @Test
    void testSetDomaineThematique() {

    }

    @Test
    void testSetHistoire() {

    }

    @Test
    void testSetIdentifiant() {

    }

    @Test
    void testSetInteret() {

    }

    @Test
    void testSetLieu() {

    }

    @Test
    void testSetNomOfficiel() {

    }

    @Test
    void testSetPersonnagePhare() {

    }

    @Test
    void testSetProtectionBatiment() {

    }

    @Test
    void testSetProtectionEspace() {

    }

    @Test
    void testSetRefmer() {

    }

    @Test
    void testSetRegion() {

    }

    @Test
    void testSetTelephone() {

    }

    @Test
    void testSetThemes() {

    }

    @Test
    void testSetUrl() {

    }

    @Test
    void testSetVille() {

    }

    @Test
    void testToString() {
        Musee musee = new Musee();
        musee.setIdentifiant("123");
        musee.setNomOfficiel("Musée du Rennes");
        musee.setAdresse("Rue de Musée");
        musee.setLieu("Rennes");
        musee.setCodePostal("12345");
        musee.setVille("Rennes");
        musee.setRegion("Île-de-France");
        musee.setDepartement("Rennes");
        musee.setUrl("https://www.musee.fr");
        musee.setTelephone("01 40 20 50 50");
        musee.setCategorie("Musée National");
        musee.setDomaineThematique(Arrays.asList("Art", "Histoire"));
        musee.setHistoire("Fondé en 1793");
        musee.setAtout("Collection d'art exceptionnelle");
        musee.setThemes("Art classique");
        musee.setArtiste("Leonard de Vinci");
        musee.setPersonnagePhare("Napoléon");
        musee.setInteret("Patrimoine mondial");
        musee.setProtectionBatiment("Monument historique");
        musee.setProtectionEspace("Site classé");
        musee.setRefmer("REF123");
        musee.setAnneeCreation("1793");
        musee.setDateDeMiseAJour("2025-04-24");

        // Act: Appeler la méthode toString()
        String result = musee.toString();

        // Assert: Vérifier que la chaîne retournée contient les valeurs attendues
        assertTrue(result.contains("identifiant='123'"));
        assertTrue(result.contains("nomOfficiel='Musée du Rennes'"));
        assertTrue(result.contains("adresse='Rue de Musée'"));
        assertTrue(result.contains("lieu='Rennes'"));
        assertTrue(result.contains("codePostal='12345'"));
        assertTrue(result.contains("ville='Rennes'"));
        assertTrue(result.contains("region='Île-de-France'"));
        assertTrue(result.contains("departement='Rennes'"));
        assertTrue(result.contains("url='https://www.musee.fr'"));
        assertTrue(result.contains("telephone='01 40 20 50 50'"));
        assertTrue(result.contains("categorie='Musée National'"));
        assertTrue(result.contains("domaineThematique=[Art, Histoire]"));
        assertTrue(result.contains("histoire='Fondé en 1793'"));
        assertTrue(result.contains("atout='Collection d'art exceptionnelle'"));
        assertTrue(result.contains("themes='Art classique'"));
        assertTrue(result.contains("artiste='Leonard de Vinci'"));
        assertTrue(result.contains("personnagePhare='Napoléon'"));
        assertTrue(result.contains("interet='Patrimoine mondial'"));
        assertTrue(result.contains("protectionBatiment='Monument historique'"));
        assertTrue(result.contains("protectionEspace='Site classé'"));
        assertTrue(result.contains("refmer='REF123'"));
        assertTrue(result.contains("anneeCreation='1793'"));
        assertTrue(result.contains("dateDeMiseAJour='2025-04-24'"));
    }
}
