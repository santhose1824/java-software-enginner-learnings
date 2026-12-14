package parking_lot.service.exit;

import parking_lot.adapter.RazorPayAdapter;
import parking_lot.adapter.StripeAdapter;
import parking_lot.adapter.interfaces.PaymentGatewayAdapter;
import parking_lot.domain.payment.Payment;
import parking_lot.enums.PaymentGateway;
import parking_lot.enums.PaymentStatus;
import parking_lot.repository.exit.PaymentRepository;

import java.util.UUID;

public class PaymentService {
    PaymentRepository paymentRepository;
    PaymentGatewayAdapter paymentGatewayAdapter;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
        this.paymentGatewayAdapter = new RazorPayAdapter();
        System.out.println("[SERVICE] PaymentService initialized with default gateway: Razorpay");
    }

    public boolean processPayment(UUID ticketId, double amount){
        System.out.println("[SERVICE] Processing payment for ticket: " + ticketId + " amount: " + amount);
        Payment payment = new  Payment();
        payment.setTicketId(ticketId);
        payment.setAmount(amount);
        payment.setPaymentGateway(PaymentGateway.RAZORPAY);
        paymentRepository.save(payment);

        boolean success = paymentGatewayAdapter.success(ticketId, amount);

        if(success){
            payment.setPaymentStatus(PaymentStatus.SUCCESS);
        }else{
            payment.setPaymentStatus(PaymentStatus.FAILED);
        }

        paymentRepository.update(payment);
        System.out.println("[SERVICE] Payment processed with status: " + (success ? "SUCCESS" : "FAILED"));
        return success;
    }

    public boolean processPaymentWithRetries(UUID ticketId, double amount, int maxRetries){
        System.out.println("[SERVICE] Processing payment with retry for ticket: " + ticketId);

        for (int attempt = 1; attempt <= maxRetries; attempt++) {
            System.out.println("[SERVICE] Payment attempt " + attempt + " of " + maxRetries);

            boolean success = processPayment(ticketId, amount);
            if (success) {
                System.out.println("[SERVICE] Payment successful on attempt " + attempt);
                return true;
            }

            // Try different gateway on retry
            if (attempt > 1) {
                // Singleton pattern can be used here to avoid creating multiple instances of the same gateway.
                paymentGatewayAdapter = new StripeAdapter();
                System.out.println("[SERVICE] Switching to Stripe gateway for retry");
            }
        }

        System.out.println("[SERVICE] Payment failed after " + maxRetries + " attempts");
        return false;
    }


}
