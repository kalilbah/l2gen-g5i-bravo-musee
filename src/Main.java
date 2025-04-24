import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
//import com.fasterxml.jackson.*;
import musee.Musee;
import musee.ensembleMusees;
import musee.ensembleMusees;

import java.awt.*;
import java.io.File;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;


public class Main {
    public static void main(String[] args) {

        ensembleMusees musees = new ensembleMusees("src/ressources/json/musees-de-france-base-museofile.json");
        //System.out.println(musees.getMuseesById("M0047");
       // List<Musee> test = musees.musees.stream().filter(e -> e.getIdentifiant().equals("M0047")).collect(Collectors.toList());
        //22222220000000000000000000000000000000000000000000000000000000000000000000000000000000003.
        // System.out.println(test);

//        List<String> listeRegion = musees.musees.stream().map(e-> e.getRegion()).distinct().collect(Collectors.toList());
//        HashMap<String,List<String>> regions = new HashMap<String,List<String>>();
//        for (String region : listeRegion){
//            List<String> listeDepartements = musees.musees.stream()
//                            .filter(e-> e.getRegion().equals(region)).map(e-> e.getDepartement()).distinct().collect(Collectors.toList());
//            regions.put(region,listeDepartements);
//        }

        //System.out.println(regions.get("Grand Est"));

        List<String> listDepartements = musees.getRegions();

        System.out.println(listDepartements);





    }
}