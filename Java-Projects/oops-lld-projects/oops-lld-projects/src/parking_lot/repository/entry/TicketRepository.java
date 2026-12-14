package parking_lot.repository.entry;

import parking_lot.domain.entry.Ticket;

import java.util.*;

public class TicketRepository {

    private Map<UUID,Ticket> tickets = new HashMap<>();


    // Insert Query
    public Ticket saveTicket(Ticket ticket){
        tickets.put(ticket.getId(),ticket);
        System.out.println("[REPOSITORY] Saved ticket " + ticket.getId() + " active=" + ticket.isActive());
        return ticket;
    }

    // Select Query with Id
    public Optional<Ticket> findById(UUID ticketId) {
        return Optional.ofNullable(tickets.get(ticketId));
    }

    // Select Query with Active
    public List<Ticket> findActiveTickets() {
        List<Ticket> activeTickets = new ArrayList<>();
        for (Ticket ticket : tickets.values()) {
            if (ticket.isActive()) {
                activeTickets.add(ticket);
            }
        }

        return activeTickets;
    }


    // Update Query
    public void deactivateTicket(UUID ticketId){
        Ticket ticket = tickets.get(ticketId);
        if (ticket != null) {
            ticket.setActive(false);
        }
    }


    // Delete table
    public void clear(){
        tickets.clear();
    }

}
