package parking_lot.repository.entry;

import parking_lot.domain.entry.ParkingSlot;
import parking_lot.enums.VehicleType;

import java.util.*;

public class SlotRepository {
    /*
       Maps to store floors and floorNumberToId
           - we know we are need to mimic the database flow repository is actually connecting to DB in real app.
           - here we are using maps to do that to handle relationships

            - parkingSlots map have the ID and ParkingSlot here ID acts like the primary Key in Database and ParkingSlot Object has all the details about particular ID ParkingSlot

   */
    private Map<UUID, ParkingSlot> parkingSlots = new HashMap<>();


    // This is similar to insert query
    public ParkingSlot saveSlot(ParkingSlot slot) {
        parkingSlots.put(slot.getId(), slot);
        return slot;
    }

    // This is similar to select query with Id
    public Optional<ParkingSlot> findById(UUID slotId) {
        return Optional.ofNullable(parkingSlots.get(slotId));
    }

    // This is similar to select query with vehicleType
    public List<ParkingSlot> findAvailableParkingSlots(VehicleType vehicleType) {
        List<ParkingSlot> availableParkingSlots = new ArrayList<>();
        for (ParkingSlot slot : parkingSlots.values()) {
            if (!slot.isOccupied() && slot.getSlotType() == vehicleType) {
                availableParkingSlots.add(slot);
            }
        }
        return availableParkingSlots;
    }

    // This is similar to update query based on vehicleType
    public Optional<ParkingSlot> allocateParkingSlot(VehicleType vehicleType) {
        for (ParkingSlot slot : parkingSlots.values()) {
            if (!slot.isOccupied() && slot.getSlotType() == vehicleType) {
                slot.setOccupied(true);
                return Optional.of(slot);
            }
        }
        return Optional.empty();
    }

    // This is similar to update query.
    public void releaseSlot(UUID parkingSlotId) {
        ParkingSlot slot = parkingSlots.get(parkingSlotId);
        if (slot != null) {
            slot.setOccupied(false);
        }
    }

    // This is similar to select query with aggregation like count,sum etc
    public Map<VehicleType, Long> getSlotStatics() {
        Map<VehicleType, Long> stats = new HashMap<>();
        for (ParkingSlot slot : parkingSlots.values()) {
            VehicleType type = slot.getSlotType();
            stats.put(type, stats.getOrDefault(type, 0L) + 1);
        }
        return stats;
    }

}