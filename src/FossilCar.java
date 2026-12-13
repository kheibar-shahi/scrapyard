public class FossilCar extends Vehicle {
    private String fuelType;
    private int fuelAmount;

    public FossilCar(int vehicleID, String brand, String model, int yearModel,
                     String registrationNumber, String chassisNumber,
                     boolean driveable, int numberOfSellableWheels, int scrapyardID,
                     String fuelType, int fuelAmount) {
        super(vehicleID, brand, model, yearModel, registrationNumber, chassisNumber,
              driveable, numberOfSellableWheels, scrapyardID);
        this.fuelType = fuelType;
        this.fuelAmount = fuelAmount;
    }

    public String getFuelType() { return fuelType; }
    public int getFuelAmount() { return fuelAmount; }

    @Override
    public String toString() {
        return "FossilCar  | " + super.toString() +
               " | Drivstofftype: " + fuelType +
               " | Liter igjen: " + fuelAmount;
    }
}
