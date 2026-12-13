import java.io.FileNotFoundException;
import java.sql.SQLException;

public class Main {
    /*
     * Kjør scrapyard.sql i MySQL Workbench først!
     * Fyll inn riktig passord i files/scrapyard.properties
     *
     * Del 1: DBImporter leser vehicles.txt og skriver til databasen.
     * Kommenter ut importer.importAll() etter første kjøring.
     *
     * Del 2: Vehicles åpner menyen som kommuniserer med databasen.
     */
    public static void main(String[] args) {
        // --- DEL 1 ---
        DBImporter importer = new DBImporter();
        try {
            // Kommenter ut linjen under etter første kjøring!
            importer.importAll();
        } catch (FileNotFoundException e) {
            System.out.println("Fant ikke filen: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Databasefeil ved import: " + e.getMessage());
        }

        // --- DEL 2 ---
        Vehicles vehicles = new Vehicles();
        try {
            vehicles.openMenu();
        } catch (SQLException e) {
            System.out.println("Databasefeil: " + e.getMessage());
        }
    }
}
