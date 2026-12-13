import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Vehicles {
    private DBProvider dbProvider;

    public Vehicles() {
        this.dbProvider = new DBProvider();
    }

    public void openMenu() throws SQLException {
        Scanner scanner = new Scanner(System.in);
        int choice = 0;
        while (choice != 5) {
            System.out.println("\n========== MENY ==========");
            System.out.println("1: Se alle kjøretøy");
            System.out.println("2: Se total drivstoffmengde i fossile biler");
            System.out.println("3: Se alle kjørbare kjøretøy");
            System.out.println("4: Søk kjøretøy etter skraphandlersted");
            System.out.println("5: Avslutt");
            System.out.print("Velg: ");
            choice = Integer.parseInt(scanner.nextLine().trim());
            switch (choice) {
                case 1 -> seeAllVehicles();
                case 2 -> seeTotalFuel();
                case 3 -> seeDriveableVehicles();
                case 4 -> seeVehiclesByScrapyard(scanner);
                case 5 -> System.out.println("Ha det bra!");
                default -> System.out.println("Ugyldig valg, prøv igjen.");
            }
        }
    }

    private void seeAllVehicles() throws SQLException {
        List<Vehicle> all = dbProvider.getAllVehicles();
        System.out.println("\n--- Alle kjøretøy (" + all.size() + " stk) ---");
        for (Vehicle v : all) {
            System.out.println(v);
        }
    }

    private void seeTotalFuel() throws SQLException {
        int total = dbProvider.getTotalFuel();
        System.out.println("\n--- Total drivstoff i fossile biler ---");
        System.out.println("Totalt: " + total + " liter");
    }

    private void seeDriveableVehicles() throws SQLException {
        List<Vehicle> driveable = dbProvider.getDriveableVehicles();
        System.out.println("\n--- Kjørbare kjøretøy (" + driveable.size() + " stk) ---");
        for (Vehicle v : driveable) {
            System.out.println(v);
        }
    }

    private void seeVehiclesByScrapyard(Scanner scanner) throws SQLException {
        System.out.print("Skriv inn ScrapyardID (1, 2 eller 3): ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        List<Vehicle> result = dbProvider.getVehiclesByScrapyard(id);
        System.out.println("\n--- Kjøretøy på scrapyard " + id + " (" + result.size() + " stk) ---");
        for (Vehicle v : result) {
            System.out.println(v);
        }
    }
}
