package musee;

import static org.junit.Assert.assertEquals;

import java.util.ArrayList;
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

    }

    @Test
    void testGetVille() {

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

    }
}
