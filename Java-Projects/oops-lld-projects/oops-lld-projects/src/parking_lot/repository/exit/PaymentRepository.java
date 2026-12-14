package parking_lot.repository.exit;

import parking_lot.domain.payment.Payment;

import java.util.*;

public class PaymentRepository {

    private Map<UUID, Payment> payments = new HashMap<>();
    private Map<UUID, List<UUID>> ticketToPayments = new HashMap<>();

    public Payment save(Payment payment) {
        payments.put(payment.getId(), payment);

        List<UUID> paymentIds = ticketToPayments.get(payment.getTicketId());
        if (paymentIds == null) {
            paymentIds = new ArrayList<>();
            ticketToPayments.put(payment.getTicketId(), paymentIds);
        }
        paymentIds.add(payment.getId());

        return payment;
    }

    public Optional<Payment> findById(UUID paymentId) {
        return Optional.ofNullable(payments.get(paymentId));
    }

    public List<Payment> findByTicketId(UUID ticketId) {
        List<Payment> result = new ArrayList<>();
        List<UUID> paymentIds = ticketToPayments.get(ticketId);
        if (paymentIds != null) {
            for (UUID paymentId : paymentIds) {
                Payment payment = payments.get(paymentId);
                if (payment != null) {
                    result.add(payment);
                }
            }
        }
        return result;
    }

    public List<Payment> findAll() {
        return new ArrayList<>(payments.values());
    }

    public void update(Payment payment) {
        if (payments.containsKey(payment.getId())) {
            payments.put(payment.getId(), payment);
        }
    }

    public void delete(UUID paymentId) {
        Payment payment = payments.remove(paymentId);
        if (payment != null) {
            List<UUID> ticketPayments = ticketToPayments.get(payment.getTicketId());
            if (ticketPayments != null) {
                ticketPayments.remove(paymentId);
            }
        }
    }

    public void clear() {
        payments.clear();
        ticketToPayments.clear();
    }
}