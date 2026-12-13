-- scrapyard.sql
-- Kjør dette scriptet i MySQL Workbench før du starter Java-programmet.

CREATE DATABASE IF NOT EXISTS scrapyard;
USE scrapyard;

-- Tabell: skraphandlersteder
CREATE TABLE IF NOT EXISTS scrapyard (
    id    INT PRIMARY KEY,
    name    VARCHAR(100) NOT NULL,
    address VARCHAR(200) NOT NULL,
    phone   VARCHAR(30)  NOT NULL
);

-- Tabell: kjøretøy (felles egenskaper)
CREATE TABLE IF NOT EXISTS vehicle (
    id                  INT PRIMARY KEY,
    scrapyard_id        INT NOT NULL,
    type                ENUM('FossilCar', 'ElectricCar', 'Motorcycle') NOT NULL,
    brand               VARCHAR(100) NOT NULL,
    model               VARCHAR(100) NOT NULL,
    year                INT          NOT NULL,
    registration_number VARCHAR(20)  NOT NULL,
    chassis_number      VARCHAR(50)  NOT NULL,
    drivable            BOOLEAN      NOT NULL,
    sellable_wheels     INT          NOT NULL,
    FOREIGN KEY (scrapyard_id) REFERENCES scrapyard(id)
);

-- Tabell: fossile biler (særegne egenskaper)
CREATE TABLE IF NOT EXISTS fossil_car (
    vehicle_id  INT PRIMARY KEY,
    fuel_type   VARCHAR(50)    NOT NULL,
    fuel_liters DECIMAL(6, 2)  NOT NULL,
    FOREIGN KEY (vehicle_id) REFERENCES vehicle(id)
);

-- Tabell: elektriske biler (særegne egenskaper)
CREATE TABLE IF NOT EXISTS electric_car (
    vehicle_id       INT PRIMARY KEY,
    battery_capacity INT NOT NULL,
    charge_level     INT NOT NULL,
    FOREIGN KEY (vehicle_id) REFERENCES vehicle(id)
);

-- Tabell: motorsykler (særegne egenskaper)
CREATE TABLE IF NOT EXISTS motorcycle (
    vehicle_id       INT PRIMARY KEY,
    has_sidecar      BOOLEAN NOT NULL,
    engine_capacity  INT     NOT NULL,
    is_modified      BOOLEAN NOT NULL,
    number_of_wheels INT     NOT NULL,
    FOREIGN KEY (vehicle_id) REFERENCES vehicle(id)
);
