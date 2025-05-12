package app;

import javax.swing.SwingUtilities;
import fr.univrennes.istic.l2gen.geometrie.*;
import fr.univrennes.istic.l2gen.visustats.DiagBarres;
import musee.ensembleMusees;
import musee.ensembleMusees;
import ui.StatMuseeApp;

/**
 * Classe principale de l'application de statistiques sur les musées.
 * 
 * Cette classe initialise les données des musées à partir d'un fichier JSON
 * et lance l'interface graphique Swing permettant la visualisation
 * des statistiques.
 * 
 * L'application repose sur les classes du package
 * {@code fr.univrennes.istic.l2gen}
 * ainsi que sur les classes {@code Musees} pour la gestion des données et
 * {@code StatMuseeApp} pour l'affichage graphique.
 * 
 * @author (votre nom ici)
 */
public class App {

    /**
     * Méthode principale qui démarre l'application.
     * 
     * @param args les arguments de la ligne de commande (non utilisés ici)
     */
    public static void main(String[] args) {
        // Charge des données des musées à partir du fichier JSON
        ensembleMusees musees = new ensembleMusees("src/ressources/json/musees-de-france-base-museofile.json");

        // Lance l'interface graphique sur le thread de l'interface Swing
        SwingUtilities.invokeLater(() -> new StatMuseeApp("Repartition du nombre des musées correspondant au domaine séléctionner par rapport a la Zone géographique choisi", musees));
    }
}
