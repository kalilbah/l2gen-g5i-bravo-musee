package musee;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toList;
import musee.*;

public class Musees {

    public List<Musee> musees;
    private HashMap<String, List<String>> regionsByDepartement;
    
    private List<String> domainesThematiques; 
    protected Map<String, List<String>> map;


    public Musees(String pathName) {
        this.map = new HashMap<>();
        try {
            //musees = new ArrayList<Musee>();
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
    public void Musees(List<Musee> musees) {
        this.musees = musees;
        init_regionsDepartement();
    }
    public void init_regionsDepartement(){
        List<String> listeRegion = musees.stream().map(e-> e.getRegion()).distinct().collect(toList());
        this.regionsByDepartement= new HashMap<String,List<String>>();
        for (String region : listeRegion){
            List<String> listeDepartements = musees.stream()
                    .filter(e-> e.getRegion().equals(region)).map(e-> e.getDepartement()).distinct().collect(toList());
            this.regionsByDepartement.put(region,listeDepartements);
        }
        //init_regionsDepartement();
    }
    public List<String> getDepartementsByRegions(String region){
        return this.regionsByDepartement.get(region);
    }
    public List<String> getRegions(){
        return this.regionsByDepartement.keySet().stream().collect(toList());
    }
    public List<String> getDepartements() {
        List<String> listeDepartements = this.getRegions().stream()
                .map(reg -> this.getDepartementsByRegions(reg)).flatMap(List::stream).distinct().collect(toList());
        return listeDepartements;

    }


    public List<Musee> getMusees() {
        return musees;
    }
    public Musees getMuseesById(String id) {
        Musee musee = new Musee();
       // List<Musee> musees =musees.stream().filter(e -> e.getIdentifiant().equals(id)).toList();
        //return new Musees().initByList()
        return new Musees("");

    }

    @Override
    public String toString() {
        return "Musees{" +
                "musees=" + musees +
                '}';
    }
    public void init_domaineThematiques() {
        if (musees == null) {
            this.domainesThematiques = new ArrayList<>(); // Évite les erreurs
            return;
        }
    
        this.domainesThematiques = musees.stream()
                .map(Musee::getDomaineThematique)// Récupère les domaines thématiques
                .filter(d -> d != null)
                // Supprime les valeurs nulles
                .flatMap(List::stream)// Déroule les listes en éléments uniques
                //.collect(Collectors.toList());
                //.stream().distinct()
                //.map(m-> m.split("[\s-\s]"))
                .flatMap(m->  Arrays.stream(m.split(" et | - ")))
                //.flatMap(List::stream);


                //.flatMap()
               // .reduce()
                //.flatMap(s-> (String) s.toString())
                .distinct()
                .collect(Collectors.toList());

    }
    
    
    public List<String> getDomainesThematiques() {
        return (domainesThematiques != null) ? domainesThematiques : new ArrayList<>();
    }
    
    public void filtre(){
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
}
