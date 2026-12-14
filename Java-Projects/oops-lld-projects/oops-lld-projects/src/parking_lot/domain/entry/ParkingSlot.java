package parking_lot.domain.entry;

import parking_lot.enums.VehicleType;

import java.util.UUID;

public class ParkingSlot {
    private final UUID id;
    private VehicleType slotType;
    private boolean  isOccupied;
    private int floorNumber;

    public ParkingSlot(){
        this.id = UUID.randomUUID();
    }

    public UUID getId() {
        return id;
    }

    public VehicleType getSlotType() {
        return slotType;
    }

    public void setSlotType(VehicleType slotType) {
        this.slotType = slotType;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public void setOccupied(boolean occupied) {
        isOccupied = occupied;
    }


    public void setFloorNumber(int floorNumber) {
        this.floorNumber = floorNumber;
    }


    @Override
    public String toString() {
        return "ParkingSlot{" +
                "id=" + id +
                ", slotType=" + slotType +
                ", isOccupied=" + isOccupied +
                ", floorNumber=" + floorNumber +
                '}';
    }
}
