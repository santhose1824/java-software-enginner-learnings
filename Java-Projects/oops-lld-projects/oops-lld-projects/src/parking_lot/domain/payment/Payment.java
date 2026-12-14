package parking_lot.domain.payment;

import parking_lot.enums.PaymentGateway;
import parking_lot.enums.PaymentStatus;

import java.util.UUID;

public class Payment {
    private final UUID id;
    private UUID ticketId;
    private double amount;
    private PaymentGateway paymentGateway;
    private PaymentStatus paymentStatus;

    public Payment(){
        this.id = UUID.randomUUID();
    }

    public UUID getId() {
        return id;
    }

    public UUID getTicketId() {
        return ticketId;
    }

    public void setTicketId(UUID ticketId) {
        this.ticketId = ticketId;
    }


    public void setAmount(double amount) {
        this.amount = amount;
    }


    public void setPaymentGateway(PaymentGateway paymentGateway) {
        this.paymentGateway = paymentGateway;
    }


    public void setPaymentStatus(PaymentStatus paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    @Override
    public String toString() {
        return "Payment{" +
                "id=" + id +
                ", ticketId=" + ticketId +
                ", amount=" + amount +
                ", paymentGateway=" + paymentGateway +
                ", paymentStatus=" + paymentStatus +
                '}';
    }
}
