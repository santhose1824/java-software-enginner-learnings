package parking_lot.controller.entry;

import parking_lot.domain.entry.Ticket;
import parking_lot.domain.entry.Vehicle;
import parking_lot.enums.VehicleType;
import parking_lot.service.entry.SlotService;
import parking_lot.service.entry.TicketService;

import java.util.Optional;
import java.util.UUID;

public class EntryController {
    private TicketService ticketService;
    private SlotService slotService;

    public EntryController(TicketService ticketService, SlotService slotService) {
        this.ticketService = ticketService;
        this.slotService = slotService;
        System.out.println("[CONTROLLER] EntryController initialized");
    }

    public EntryResult enterVehicle(String licensePlate, VehicleType vehicleType) {
        System.out.println("[CONTROLLER] Vehicle entry request - License: " + licensePlate + ", Type: " + vehicleType);
        EntryResult entryResult = new EntryResult();
        try {
            // Create vehicle
            Vehicle vehicle = new Vehicle();
            vehicle.setLicensePlate(licensePlate);
            vehicle.setVehicleType(vehicleType);

            System.out.println("[CONTROLLER] Vehicle created: " + vehicle.getId());

            // Allocate slot
            Optional<UUID> slotId = slotService.allocateSlot(vehicleType)
                    .map(slot -> slot.getId());

            if (slotId.isEmpty()) {
                entryResult.setSuccess(false);
                entryResult.setSlotId(null);
                entryResult.setTicketId(null);
                entryResult.setMessage("No available slots for vehicle type: " + vehicleType);

                return entryResult;
            }

            // Generate ticket
            Ticket ticket = ticketService.generateTicket(vehicle, slotId.get());

            System.out.println("[CONTROLLER] Vehicle entry successful - Ticket: " + ticket.getId() + ", Slot: " + slotId.get());
            entryResult.setSuccess(true);
            entryResult.setTicketId(ticket.getId());
            entryResult.setSlotId(slotId.get());
            entryResult.setMessage("Entry successful");

            return entryResult;

        } catch (Exception e) {
            entryResult.setSuccess(false);
            entryResult.setSlotId(null);
            entryResult.setTicketId(null);
            entryResult.setMessage(e.getMessage());
            System.out.println("[CONTROLLER] Vehicle entry failed: " + e.getMessage());
            return entryResult;
        }
    }

    public static class EntryResult{
        private final UUID id;
        private boolean success;
        private UUID ticketId;
        private UUID slotId;
        private String message;

        public EntryResult(){
            this.id = UUID.randomUUID();
        }

        public UUID getId() {
            return id;
        }

        public boolean isSuccess() {
            return success;
        }

        public void setSuccess(boolean success) {
            this.success = success;
        }

        public UUID getTicketId() {
            return ticketId;
        }

        public void setTicketId(UUID ticketId) {
            this.ticketId = ticketId;
        }


        public void setSlotId(UUID slotId) {
            this.slotId = slotId;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }
    }
}
