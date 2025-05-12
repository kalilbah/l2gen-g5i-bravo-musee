import musee.ensembleMusees;
import java.util.List;


public class Main {
    public static void main(String[] args) {
        ensembleMusees musees = new ensembleMusees("src/ressources/json/musees-de-france-base-museofile.json");
        List<String> listDepartements = musees.getRegions();
        System.out.println(listDepartements);





    }
}