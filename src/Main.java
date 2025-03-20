import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
//import com.fasterxml.jackson.*;
import musee.Musee;
import musee.Musees;

import java.awt.*;
import java.io.File;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;


public class Main {
    public static void main(String[] args) {

        Musees musees = new Musees("src/ressources/json/musees-de-france-base-museofile.json");
        //System.out.println(musees.getMuseesById("M0047");
        List<Musee> test = musees.musees.stream().filter(e -> e.getIdentifiant().equals("M0047")).collect(Collectors.toList());
        System.out.println(test);


    }
}