package parking_lot.domain.entry;

import parking_lot.enums.VehicleType;

import java.util.UUID;

public class Vehicle {
    private final UUID id;
    private String licensePlate;
    private VehicleType vehicleType;


    public Vehicle(){
        this.id = UUID.randomUUID();
    }

    public UUID getId() {
        return id;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "id=" + id +
                ", licensePlate='" + licensePlate + '\'' +
                ", vehicleType=" + vehicleType +
                '}';
    }
}
