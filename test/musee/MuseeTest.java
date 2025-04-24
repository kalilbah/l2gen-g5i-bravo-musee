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

    }

    @Test
    void testGetIdentifiant() {

    }

    @Test
    void testGetInteret() {

    }

    @Test
    void testGetLieu() {

    }

    @Test
    void testGetNomOfficiel() {

    }

    @Test
    void testGetPersonnagePhare() {

    }

    @Test
    void testGetProtectionBatiment() {

    }

    @Test
    void testGetProtectionEspace() {

    }

    @Test
    void testGetRefmer() {

    }

    @Test
    void testGetRegion() {

    }

    @Test
    void testGetTelephone() {

    }

    @Test
    void testGetThemes() {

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
