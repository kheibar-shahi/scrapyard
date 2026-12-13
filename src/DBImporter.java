import java.io.FileNotFoundException;
import java.sql.SQLException;
import java.util.List;

public class DBImporter {
    private FileHandler fileHandler;
    private DBProvider dbProvider;

    public DBImporter() {
        this.fileHandler = new FileHandler();
        fileHandler.setFileName("files/vehicles.txt");
        this.dbProvider = new DBProvider();
    }

    public void importAll() throws FileNotFoundException, SQLException {
        List<String[]> scrapyards = fileHandler.readScrapyards();
        dbProvider.insertScrapyards(scrapyards);

        List<Vehicle> vehicles = fileHandler.readVehicles();
        dbProvider.insertVehicles(vehicles);

        System.out.println("Import fullført! " + scrapyards.size() +
                           " scrapyards og " + vehicles.size() + " kjøretøy lagt inn.");
    }
}
