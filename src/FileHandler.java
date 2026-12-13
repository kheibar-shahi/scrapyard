import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FileHandler {

    private String fileName;

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public List<String[]> readScrapyards() throws FileNotFoundException {
        List<String[]> scrapyards = new ArrayList<>();
        File file = new File(fileName);
        Scanner scanner = new Scanner(file);

        int count = Integer.parseInt(scanner.nextLine().trim());
        for (int i = 0; i < count; i++) {
            String id      = scanner.nextLine().trim();
            String name    = scanner.nextLine().trim();
            String address = scanner.nextLine().trim();
            String phone   = scanner.nextLine().trim();
            scrapyards.add(new String[]{id, name, address, phone});
            scanner.nextLine(); // swallow "---"
        }
        scanner.close();
        return scrapyards;
    }

    public List<Vehicle> readVehicles() throws FileNotFoundException {
        List<Vehicle> vehicles = new ArrayList<>();
        File file = new File(fileName);
        Scanner scanner = new Scanner(file);

        // Skip scrapyard section
        int scrapyardCount = Integer.parseInt(scanner.nextLine().trim());
        for (int i = 0; i < scrapyardCount; i++) {
            scanner.nextLine(); // id
            scanner.nextLine(); // name
            scanner.nextLine(); // address
            scanner.nextLine(); // phone
            scanner.nextLine(); // ---
        }

        int vehicleCount = Integer.parseInt(scanner.nextLine().trim());
        for (int i = 0; i < vehicleCount; i++) {
            int     vehicleID            = Integer.parseInt(scanner.nextLine().trim());
            int     scrapyardID          = Integer.parseInt(scanner.nextLine().trim());
            String  type                 = scanner.nextLine().trim();
            String  brand                = scanner.nextLine().trim();
            String  model                = scanner.nextLine().trim();
            int     yearModel            = Integer.parseInt(scanner.nextLine().trim());
            String  registrationNumber   = scanner.nextLine().trim();
            String  chassisNumber        = scanner.nextLine().trim();
            boolean driveable            = Boolean.parseBoolean(scanner.nextLine().trim());
            int     numberOfSellableWheels = Integer.parseInt(scanner.nextLine().trim());

            switch (type) {
                case "FossilCar" -> {
                    String fuelType   = scanner.nextLine().trim();
                    int    fuelAmount = Integer.parseInt(scanner.nextLine().trim());
                    vehicles.add(new FossilCar(vehicleID, brand, model, yearModel,
                            registrationNumber, chassisNumber, driveable,
                            numberOfSellableWheels, scrapyardID, fuelType, fuelAmount));
                }
                case "ElectricCar" -> {
                    int batteryCapacity = Integer.parseInt(scanner.nextLine().trim());
                    int chargeLevel     = Integer.parseInt(scanner.nextLine().trim());
                    vehicles.add(new ElectricCar(vehicleID, brand, model, yearModel,
                            registrationNumber, chassisNumber, driveable,
                            numberOfSellableWheels, scrapyardID, batteryCapacity, chargeLevel));
                }
                case "Motorcycle" -> {
                    boolean hasSidecar     = Boolean.parseBoolean(scanner.nextLine().trim());
                    int     engineCapacity = Integer.parseInt(scanner.nextLine().trim());
                    boolean isModified     = Boolean.parseBoolean(scanner.nextLine().trim());
                    int     numberOfWheels = Integer.parseInt(scanner.nextLine().trim());
                    vehicles.add(new Motorcycle(vehicleID, brand, model, yearModel,
                            registrationNumber, chassisNumber, driveable,
                            numberOfSellableWheels, scrapyardID, hasSidecar,
                            engineCapacity, isModified, numberOfWheels));
                }
                default -> System.out.println("Ukjent kjøretøytype: " + type);
            }

            if (scanner.hasNextLine()) {
                scanner.nextLine(); // swallow "---"
            }
        }
        scanner.close();
        return vehicles;
    }
}
