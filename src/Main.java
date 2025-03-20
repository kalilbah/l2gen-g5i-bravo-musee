import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
//import com.fasterxml.jackson.*;
import musee.Musee;

import java.io.File;
import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {
        try {
            File jsonFile = new File("src/ressources/json/musees-de-france-base-museofile.json");
            ObjectMapper mapper = new ObjectMapper();
            //Musee musee = mapper.readValue(jsonFile, Musee.class);
            //LinkedList<Musee> musees = new LinkedList<Musee>();
            //musees.add(musee);
            //System.out.println(musee);

            JsonNode jsonNode = mapper.readTree(jsonFile);
            System.out.println(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(jsonNode));

           // System.out.println(jsonNode.get("identifiant"));

            //Musee musee = mapper.readValue(jsonFile, Musee.class);
            //System.out.println(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(musee));
        } catch(Exception e) {
            e.printStackTrace();
        }

    }
}