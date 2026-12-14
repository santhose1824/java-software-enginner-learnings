package parking_lot.service.entry;

import parking_lot.domain.entry.ParkingSlot;
import parking_lot.domain.entry.Ticket;
import parking_lot.domain.entry.Vehicle;
import parking_lot.repository.entry.TicketRepository;

import java.util.Optional;
import java.util.UUID;

// We are writing actual business logic with the help of database
public class TicketService {
    /*
        I am going to write business logic for ticket, so I have declared the repository for ticket
    */
    private TicketRepository ticketRepository;

    // get the object of repository via constructor

    public TicketService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    public Ticket generateTicket(Vehicle vehicle, UUID parkingSlotId) {
        System.out.println("[SERVICE] Generate Ticket for the vehicle : "+vehicle.getLicensePlate());


        // get the details for ticket and then save it in the database;
        Ticket ticket = new Ticket();
        ticket.setVehicleId(vehicle.getId());
        ticket.setSlotId(parkingSlotId);
        ticketRepository.saveTicket(ticket);

        System.out.println("[SERVICE] Ticket generated successfully : "+ticket.getId());

        return ticket;
    }

    public Optional<Ticket> getTicket(UUID ticketId){
        System.out.println("[SERVICE] Retrieving Ticket : "+ticketId);
        return ticketRepository.findById(ticketId);
    }


    public void deactivateTicket(UUID ticketId){
        System.out.println("[SERVICE] Deactivating Ticket : "+ticketId);
        ticketRepository.deactivateTicket(ticketId);
    }


}
