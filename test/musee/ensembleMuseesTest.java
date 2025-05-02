package musee;

import static org.junit.Assert.assertEquals;

import java.util.ArrayList;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

public class ensembleMuseesTest {

    ensembleMusees ensemblemusees;

    @BeforeEach
    public void setUp() {
        // Liste de musée fictifs pour les tests
        List<Musee> musees = new ArrayList<>();

        Musee musee1 = new Musee();
        musee1.setNomOfficiel("Musée de Rennes");
        musee1.setRegion("Bretagne");
        musee1.setDepartement("Ille-et-Vilaine");
        musee1.setDomaineThematique(List.of("Art", "Histoire"));

        Musee musee2 = new Musee();
        musee2.setNomOfficiel("Musée de Nantes");
        musee2.setRegion("Pays de la Loire");
        musee2.setDepartement("Loire-Atlantique");
        musee2.setDomaineThematique(List.of("Art", "Sciences"));

        musees.add(musee1);
        musees.add(musee2);

        // Initialisation de l'objet ensembleMusees avec la liste de musées fictive
        ensemblemusees = new ensembleMusees(musees);
    }

    @Test
    public void testFiltre() {

    }

    @Test
    public void testGetDepartements() {

    }

    @Test
    public void testGetDepartementsByRegions() {

    }

    @Test
    public void testGetDomainesThematiques() {

    }

    @Test
    public void testGetMusees() {

    }

    @Test
    public void testGetMuseesById() {

    }

    @Test
    public void testGetRegions() {

    }

    @Test
    public void testInit_domaineThematiques() {

    }

    @Test
    public void testInit_regionsDepartement() {

    }

    @Test
    public void testToString() {

    }
}
