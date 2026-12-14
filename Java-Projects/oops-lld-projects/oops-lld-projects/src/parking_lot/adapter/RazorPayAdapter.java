package parking_lot.adapter;

import parking_lot.adapter.interfaces.PaymentGatewayAdapter;

import java.util.UUID;

public class RazorPayAdapter implements PaymentGatewayAdapter {
    @Override
    public boolean success(UUID ticketId, double amount) {
        return false;
    }
}
