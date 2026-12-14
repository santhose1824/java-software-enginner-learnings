package parking_lot.service.entry;

import parking_lot.domain.entry.ParkingSlot;
import parking_lot.enums.VehicleType;
import parking_lot.repository.entry.SlotRepository;

import java.util.Optional;
import java.util.UUID;

public class SlotService {

    private SlotRepository slotRepository;

    public SlotService(SlotRepository slotRepository) {
        this.slotRepository = slotRepository;
    }

    public Optional<ParkingSlot> allocateSlot(VehicleType vehicleType){

        System.out.println("[SERVICE] Allocating Slot for the vehicle  type : "+vehicleType);

        Optional<ParkingSlot> parkingSlot = slotRepository.allocateParkingSlot(vehicleType);

        if(parkingSlot.isPresent()){
            System.out.println("[SERVICE] Successfully allocated Slot for the vehicle : "+parkingSlot.get());
        }else{
            System.out.println("[SERVICE] Failed to allocate Slot for the vehicle : "+vehicleType);
        }
        return parkingSlot;
    }

    public void releaseSlot(UUID slotId){
        System.out.println("[SERVICE] Releasing Slot  : "+slotId);
        slotRepository.releaseSlot(slotId);
        System.out.println("[SERVICE] Successfully released Slot  : "+slotId);
    }

}
