import com.mysql.cj.jdbc.MysqlDataSource;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DBProvider {

    private static final String INSERT_SCRAPYARD_SQL =
            "INSERT INTO Scrapyard (ScrapyardID, Name, Address, PhoneNumber) VALUES (?,?,?,?)";
    private static final String INSERT_FOSSILCAR_SQL =
            "INSERT INTO FossilCar (VehicleID, Brand, Model, YearModel, RegistrationNumber, ChassisNumber, Driveable, NumberOfSellableWheels, ScrapyardID, FuelType, FuelAmount) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
    private static final String INSERT_ELECTRICCAR_SQL =
            "INSERT INTO ElectricCar (VehicleID, Brand, Model, YearModel, RegistrationNumber, ChassisNumber, Driveable, NumberOfSellableWheels, ScrapyardID, BatteryCapacity, ChargeLevel) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
    private static final String INSERT_MOTORCYCLE_SQL =
            "INSERT INTO Motorcycle (VehicleID, Brand, Model, YearModel, RegistrationNumber, ChassisNumber, Driveable, NumberOfSellableWheels, ScrapyardID, HasSidecar, EngineCapacity, IsModified, NumberOfWheels) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";

    private static final String GET_ALL_FOSSILCARS_SQL =
            "SELECT * FROM FossilCar";
    private static final String GET_ALL_ELECTRICCARS_SQL =
            "SELECT * FROM ElectricCar";
    private static final String GET_ALL_MOTORCYCLES_SQL =
            "SELECT * FROM Motorcycle";
    private static final String GET_TOTAL_FUEL_SQL =
            "SELECT SUM(FuelAmount) AS totalFuel FROM FossilCar";
    private static final String GET_DRIVEABLE_FOSSILCARS_SQL =
            "SELECT * FROM FossilCar WHERE Driveable = TRUE";
    private static final String GET_DRIVEABLE_ELECTRICCARS_SQL =
            "SELECT * FROM ElectricCar WHERE Driveable = TRUE";
    private static final String GET_DRIVEABLE_MOTORCYCLES_SQL =
            "SELECT * FROM Motorcycle WHERE Driveable = TRUE";
    private static final String GET_FOSSILCARS_BY_SCRAPYARD_SQL =
            "SELECT * FROM FossilCar WHERE ScrapyardID = ?";
    private static final String GET_ELECTRICCARS_BY_SCRAPYARD_SQL =
            "SELECT * FROM ElectricCar WHERE ScrapyardID = ?";
    private static final String GET_MOTORCYCLES_BY_SCRAPYARD_SQL =
            "SELECT * FROM Motorcycle WHERE ScrapyardID = ?";

    private final MysqlDataSource scrapyardDS;

    public DBProvider() {
        this.scrapyardDS = new MysqlDataSource();
        scrapyardDS.setServerName(PropertiesProvider.PROPS.getProperty("host"));
        scrapyardDS.setPortNumber(Integer.parseInt(PropertiesProvider.PROPS.getProperty("port")));
        scrapyardDS.setDatabaseName(PropertiesProvider.PROPS.getProperty("db_name"));
        scrapyardDS.setUser(PropertiesProvider.PROPS.getProperty("uname"));
        scrapyardDS.setPassword(PropertiesProvider.PROPS.getProperty("pwd"));
    }

    // ---- INSERT ----

    public void insertScrapyards(List<String[]> scrapyards) throws SQLException {
        try (Connection con = scrapyardDS.getConnection();
             PreparedStatement stmt = con.prepareStatement(INSERT_SCRAPYARD_SQL)) {
            for (String[] s : scrapyards) {
                stmt.setInt(1, Integer.parseInt(s[0]));
                stmt.setString(2, s[1]);
                stmt.setString(3, s[2]);
                stmt.setString(4, s[3]);
                stmt.executeUpdate();
            }
        }
    }

    public void insertVehicles(List<Vehicle> vehicles) throws SQLException {
        for (Vehicle v : vehicles) {
            if (v instanceof FossilCar fc) {
                insertFossilCar(fc);
            } else if (v instanceof ElectricCar ec) {
                insertElectricCar(ec);
            } else if (v instanceof Motorcycle m) {
                insertMotorcycle(m);
            }
        }
    }

    private void insertFossilCar(FossilCar fc) throws SQLException {
        try (Connection con = scrapyardDS.getConnection();
             PreparedStatement stmt = con.prepareStatement(INSERT_FOSSILCAR_SQL)) {
            stmt.setInt(1, fc.getVehicleID());
            stmt.setString(2, fc.getBrand());
            stmt.setString(3, fc.getModel());
            stmt.setInt(4, fc.getYearModel());
            stmt.setString(5, fc.getRegistrationNumber());
            stmt.setString(6, fc.getChassisNumber());
            stmt.setBoolean(7, fc.isDriveable());
            stmt.setInt(8, fc.getNumberOfSellableWheels());
            stmt.setInt(9, fc.getScrapyardID());
            stmt.setString(10, fc.getFuelType());
            stmt.setInt(11, fc.getFuelAmount());
            stmt.executeUpdate();
        }
    }

    private void insertElectricCar(ElectricCar ec) throws SQLException {
        try (Connection con = scrapyardDS.getConnection();
             PreparedStatement stmt = con.prepareStatement(INSERT_ELECTRICCAR_SQL)) {
            stmt.setInt(1, ec.getVehicleID());
            stmt.setString(2, ec.getBrand());
            stmt.setString(3, ec.getModel());
            stmt.setInt(4, ec.getYearModel());
            stmt.setString(5, ec.getRegistrationNumber());
            stmt.setString(6, ec.getChassisNumber());
            stmt.setBoolean(7, ec.isDriveable());
            stmt.setInt(8, ec.getNumberOfSellableWheels());
            stmt.setInt(9, ec.getScrapyardID());
            stmt.setInt(10, ec.getBatteryCapacity());
            stmt.setInt(11, ec.getChargeLevel());
            stmt.executeUpdate();
        }
    }

    private void insertMotorcycle(Motorcycle m) throws SQLException {
        try (Connection con = scrapyardDS.getConnection();
             PreparedStatement stmt = con.prepareStatement(INSERT_MOTORCYCLE_SQL)) {
            stmt.setInt(1, m.getVehicleID());
            stmt.setString(2, m.getBrand());
            stmt.setString(3, m.getModel());
            stmt.setInt(4, m.getYearModel());
            stmt.setString(5, m.getRegistrationNumber());
            stmt.setString(6, m.getChassisNumber());
            stmt.setBoolean(7, m.isDriveable());
            stmt.setInt(8, m.getNumberOfSellableWheels());
            stmt.setInt(9, m.getScrapyardID());
            stmt.setBoolean(10, m.isHasSidecar());
            stmt.setInt(11, m.getEngineCapacity());
            stmt.setBoolean(12, m.isModified());
            stmt.setInt(13, m.getNumberOfWheels());
            stmt.executeUpdate();
        }
    }

    // ---- GET ALL ----

    public List<Vehicle> getAllVehicles() throws SQLException {
        List<Vehicle> all = new ArrayList<>();
        all.addAll(getAllFossilCars());
        all.addAll(getAllElectricCars());
        all.addAll(getAllMotorcycles());
        return all;
    }

    private List<FossilCar> getAllFossilCars() throws SQLException {
        List<FossilCar> list = new ArrayList<>();
        try (Connection con = scrapyardDS.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(GET_ALL_FOSSILCARS_SQL)) {
            while (rs.next()) {
                list.add(new FossilCar(
                        rs.getInt("VehicleID"), rs.getString("Brand"), rs.getString("Model"),
                        rs.getInt("YearModel"), rs.getString("RegistrationNumber"),
                        rs.getString("ChassisNumber"), rs.getBoolean("Driveable"),
                        rs.getInt("NumberOfSellableWheels"), rs.getInt("ScrapyardID"),
                        rs.getString("FuelType"), rs.getInt("FuelAmount")));
            }
        }
        return list;
    }

    private List<ElectricCar> getAllElectricCars() throws SQLException {
        List<ElectricCar> list = new ArrayList<>();
        try (Connection con = scrapyardDS.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(GET_ALL_ELECTRICCARS_SQL)) {
            while (rs.next()) {
                list.add(new ElectricCar(
                        rs.getInt("VehicleID"), rs.getString("Brand"), rs.getString("Model"),
                        rs.getInt("YearModel"), rs.getString("RegistrationNumber"),
                        rs.getString("ChassisNumber"), rs.getBoolean("Driveable"),
                        rs.getInt("NumberOfSellableWheels"), rs.getInt("ScrapyardID"),
                        rs.getInt("BatteryCapacity"), rs.getInt("ChargeLevel")));
            }
        }
        return list;
    }

    private List<Motorcycle> getAllMotorcycles() throws SQLException {
        List<Motorcycle> list = new ArrayList<>();
        try (Connection con = scrapyardDS.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(GET_ALL_MOTORCYCLES_SQL)) {
            while (rs.next()) {
                list.add(new Motorcycle(
                        rs.getInt("VehicleID"), rs.getString("Brand"), rs.getString("Model"),
                        rs.getInt("YearModel"), rs.getString("RegistrationNumber"),
                        rs.getString("ChassisNumber"), rs.getBoolean("Driveable"),
                        rs.getInt("NumberOfSellableWheels"), rs.getInt("ScrapyardID"),
                        rs.getBoolean("HasSidecar"), rs.getInt("EngineCapacity"),
                        rs.getBoolean("IsModified"), rs.getInt("NumberOfWheels")));
            }
        }
        return list;
    }

    // ---- TOTAL FUEL ----

    public int getTotalFuel() throws SQLException {
        try (Connection con = scrapyardDS.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(GET_TOTAL_FUEL_SQL)) {
            if (rs.next()) {
                return rs.getInt("totalFuel");
            }
        }
        return 0;
    }

    // ---- DRIVEABLE ----

    public List<Vehicle> getDriveableVehicles() throws SQLException {
        List<Vehicle> all = new ArrayList<>();
        try (Connection con = scrapyardDS.getConnection()) {
            try (Statement stmt = con.createStatement();
                 ResultSet rs = stmt.executeQuery(GET_DRIVEABLE_FOSSILCARS_SQL)) {
                while (rs.next()) {
                    all.add(new FossilCar(
                            rs.getInt("VehicleID"), rs.getString("Brand"), rs.getString("Model"),
                            rs.getInt("YearModel"), rs.getString("RegistrationNumber"),
                            rs.getString("ChassisNumber"), rs.getBoolean("Driveable"),
                            rs.getInt("NumberOfSellableWheels"), rs.getInt("ScrapyardID"),
                            rs.getString("FuelType"), rs.getInt("FuelAmount")));
                }
            }
            try (Statement stmt = con.createStatement();
                 ResultSet rs = stmt.executeQuery(GET_DRIVEABLE_ELECTRICCARS_SQL)) {
                while (rs.next()) {
                    all.add(new ElectricCar(
                            rs.getInt("VehicleID"), rs.getString("Brand"), rs.getString("Model"),
                            rs.getInt("YearModel"), rs.getString("RegistrationNumber"),
                            rs.getString("ChassisNumber"), rs.getBoolean("Driveable"),
                            rs.getInt("NumberOfSellableWheels"), rs.getInt("ScrapyardID"),
                            rs.getInt("BatteryCapacity"), rs.getInt("ChargeLevel")));
                }
            }
            try (Statement stmt = con.createStatement();
                 ResultSet rs = stmt.executeQuery(GET_DRIVEABLE_MOTORCYCLES_SQL)) {
                while (rs.next()) {
                    all.add(new Motorcycle(
                            rs.getInt("VehicleID"), rs.getString("Brand"), rs.getString("Model"),
                            rs.getInt("YearModel"), rs.getString("RegistrationNumber"),
                            rs.getString("ChassisNumber"), rs.getBoolean("Driveable"),
                            rs.getInt("NumberOfSellableWheels"), rs.getInt("ScrapyardID"),
                            rs.getBoolean("HasSidecar"), rs.getInt("EngineCapacity"),
                            rs.getBoolean("IsModified"), rs.getInt("NumberOfWheels")));
                }
            }
        }
        return all;
    }

    // ---- BY SCRAPYARD (valgfri funksjonalitet) ----

    public List<Vehicle> getVehiclesByScrapyard(int scrapyardID) throws SQLException {
        List<Vehicle> all = new ArrayList<>();
        try (Connection con = scrapyardDS.getConnection()) {
            try (PreparedStatement stmt = con.prepareStatement(GET_FOSSILCARS_BY_SCRAPYARD_SQL)) {
                stmt.setInt(1, scrapyardID);
                ResultSet rs = stmt.executeQuery();
                while (rs.next()) {
                    all.add(new FossilCar(
                            rs.getInt("VehicleID"), rs.getString("Brand"), rs.getString("Model"),
                            rs.getInt("YearModel"), rs.getString("RegistrationNumber"),
                            rs.getString("ChassisNumber"), rs.getBoolean("Driveable"),
                            rs.getInt("NumberOfSellableWheels"), rs.getInt("ScrapyardID"),
                            rs.getString("FuelType"), rs.getInt("FuelAmount")));
                }
            }
            try (PreparedStatement stmt = con.prepareStatement(GET_ELECTRICCARS_BY_SCRAPYARD_SQL)) {
                stmt.setInt(1, scrapyardID);
                ResultSet rs = stmt.executeQuery();
                while (rs.next()) {
                    all.add(new ElectricCar(
                            rs.getInt("VehicleID"), rs.getString("Brand"), rs.getString("Model"),
                            rs.getInt("YearModel"), rs.getString("RegistrationNumber"),
                            rs.getString("ChassisNumber"), rs.getBoolean("Driveable"),
                            rs.getInt("NumberOfSellableWheels"), rs.getInt("ScrapyardID"),
                            rs.getInt("BatteryCapacity"), rs.getInt("ChargeLevel")));
                }
            }
            try (PreparedStatement stmt = con.prepareStatement(GET_MOTORCYCLES_BY_SCRAPYARD_SQL)) {
                stmt.setInt(1, scrapyardID);
                ResultSet rs = stmt.executeQuery();
                while (rs.next()) {
                    all.add(new Motorcycle(
                            rs.getInt("VehicleID"), rs.getString("Brand"), rs.getString("Model"),
                            rs.getInt("YearModel"), rs.getString("RegistrationNumber"),
                            rs.getString("ChassisNumber"), rs.getBoolean("Driveable"),
                            rs.getInt("NumberOfSellableWheels"), rs.getInt("ScrapyardID"),
                            rs.getBoolean("HasSidecar"), rs.getInt("EngineCapacity"),
                            rs.getBoolean("IsModified"), rs.getInt("NumberOfWheels")));
                }
            }
        }
        return all;
    }
}
