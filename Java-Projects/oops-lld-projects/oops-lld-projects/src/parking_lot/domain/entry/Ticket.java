package parking_lot.domain.entry;

import java.time.LocalDateTime;
import java.util.UUID;

public class Ticket {
    private final UUID id;
    private UUID vehicleId;
    private UUID slotId;
    private LocalDateTime entryTime;
    private boolean isActive;


    public Ticket(){
        this.id = UUID.randomUUID();
        this.entryTime = LocalDateTime.now();
        this.isActive = true;
    }

    public UUID getId() {
        return id;
    }


    public void setVehicleId(UUID vehicleId) {
        this.vehicleId = vehicleId;
    }

    public UUID getSlotId() {
        return slotId;
    }

    public void setSlotId(UUID slotId) {
        this.slotId = slotId;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }


    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }





    @Override
    public String toString() {
        return "Ticket{" +
                "id=" + id +
                ", vehicleId=" + vehicleId +
                ", slotId=" + slotId +
                ", entryTime=" + entryTime +
                ", isActive=" + isActive +
                '}';
    }
}
