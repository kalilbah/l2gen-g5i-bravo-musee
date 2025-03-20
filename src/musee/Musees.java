package musee;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

public class Musees {

    public List<Musee> musees;
   private HashMap<String, List<String>> regionsByDepartement;



    public Musees(String pathName) {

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
    }
    public void Musees(List<Musee> musees) {
        this.musees = musees;
    }
    public void init_regionsDepartement(){
        List<String> listeRegion = musees.stream().map(e-> e.getRegion()).distinct().collect(Collectors.toList());
        this.regionsByDepartement= new HashMap<String,List<String>>();
        for (String region : listeRegion){
            List<String> listeDepartements = musees.stream()
                    .filter(e-> e.getRegion().equals(region)).map(e-> e.getDepartement()).distinct().collect(Collectors.toList());
            this.regionsByDepartement.put(region,listeDepartements);
        }
        init_regionsDepartement();
    }
    public List<String> getDepartementsByRegions(String region){
        return this.regionsByDepartement.get(region);
    }
    public List<String> getRegions(){
        return this.regionsByDepartement.keySet().stream().collect(Collectors.toList());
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
}
