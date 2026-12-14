package parking_lot.domain.entry;

import parking_lot.enums.VehicleType;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Floor {
    private final UUID id;
    private int floorNumber;
    private List<ParkingSlot> slots;

    public Floor(){
        this.id = UUID.randomUUID();
        this.slots = new ArrayList<>();
    }

    public UUID getId() {
        return id;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public void setFloorNumber(int floorNumber) {
        this.floorNumber = floorNumber;
    }




    /*
     Business Logic - helper methods ->
            -to create floor
            -to get available slots in that particular floor no
            -to get the total slots in that particular floor no
            -to get the total available slots in that particular floor no for that particular vehicle.
    */
    public void addSlot(ParkingSlot slot){
        slots.add(slot);
    }



    public int getTotalSlots(){
        return slots.size();
    }




    @Override
    public String toString() {
        return "Floor{" +
                "id=" + id +
                ", floorNumber=" + floorNumber +
                ", totalSlots=" + getTotalSlots() +
                '}';
    }
}
