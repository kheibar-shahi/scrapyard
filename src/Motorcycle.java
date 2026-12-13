public class Motorcycle extends Vehicle {
    private boolean hasSidecar;
    private int engineCapacity;
    private boolean isModified;
    private int numberOfWheels;

    public Motorcycle(int vehicleID, String brand, String model, int yearModel,
                      String registrationNumber, String chassisNumber,
                      boolean driveable, int numberOfSellableWheels, int scrapyardID,
                      boolean hasSidecar, int engineCapacity, boolean isModified, int numberOfWheels) {
        super(vehicleID, brand, model, yearModel, registrationNumber, chassisNumber,
              driveable, numberOfSellableWheels, scrapyardID);
        this.hasSidecar = hasSidecar;
        this.engineCapacity = engineCapacity;
        this.isModified = isModified;
        this.numberOfWheels = numberOfWheels;
    }

    public boolean isHasSidecar() { return hasSidecar; }
    public int getEngineCapacity() { return engineCapacity; }
    public boolean isModified() { return isModified; }
    public int getNumberOfWheels() { return numberOfWheels; }

    @Override
    public String toString() {
        return "Motorcycle | " + super.toString() +
               " | Sidevogn: " + hasSidecar +
               " | Motorkapasitet: " + engineCapacity + "cc" +
               " | Modifisert: " + isModified +
               " | Hjul: " + numberOfWheels;
    }
}
