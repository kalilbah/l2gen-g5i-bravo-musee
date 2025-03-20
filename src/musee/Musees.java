package musee;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Musees {

    public List<Musee> musees;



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
    }
    public void Musees(List<Musee> musees) {
        this.musees = musees;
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
