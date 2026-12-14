package parking_lot.adapter.interfaces;

import java.util.UUID;

public interface PaymentGatewayAdapter {
    public  boolean success(UUID ticketId,double amount);
}
