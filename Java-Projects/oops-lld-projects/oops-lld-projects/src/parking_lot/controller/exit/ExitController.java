package parking_lot.controller.exit;

import parking_lot.domain.entry.Ticket;
import parking_lot.domain.exit.Receipt;
import parking_lot.service.entry.SlotService;
import parking_lot.service.entry.TicketService;
import parking_lot.service.exit.PaymentService;
import parking_lot.service.exit.PricingService;
import parking_lot.service.exit.ReceiptService;

import java.util.Optional;
import java.util.UUID;

public class ExitController {
    private TicketService ticketService;
    private PricingService pricingService;
    private PaymentService paymentService;
    private ReceiptService receiptService;
    private SlotService slotService;

    public ExitController(TicketService ticketService, PricingService pricingService,
                          PaymentService paymentService, ReceiptService receiptService,
                          SlotService slotService) {
        this.ticketService = ticketService;
        this.pricingService = pricingService;
        this.paymentService = paymentService;
        this.receiptService = receiptService;
        this.slotService = slotService;
        System.out.println("[CONTROLLER] ExitController initialized");
    }


    public ExitResult exitVehicle(UUID ticketId){
        System.out.println("[CONTROLLER] Vehicle exit request - Ticket: " + ticketId);
        ExitResult exitResult = new ExitResult();

        try {
            // Retrieve ticket
            Optional<Ticket> ticketOpt = ticketService.getTicket(ticketId);
            if (ticketOpt.isEmpty()) {
                exitResult.setSuccess(false);
                exitResult.setReceiptId(null);
                exitResult.setFee(0.0);
                exitResult.setMessage("Ticket not found");
                return exitResult;
            }

            Ticket ticket = ticketOpt.get();
            if (!ticket.isActive()) {
                exitResult.setSuccess(false);
                exitResult.setReceiptId(null);
                exitResult.setFee(0.0);
                exitResult.setMessage("Ticket has been activated");
                return exitResult;
            }

            // Calculate fee
            double fee = pricingService.calculateFee(ticket);
            System.out.println("[CONTROLLER] Fee calculated: " + fee);

            // Process payment with retry
            boolean paymentSuccess = paymentService.processPaymentWithRetries(ticketId, fee, 3);
            if (!paymentSuccess) {
                exitResult.setSuccess(false);
                exitResult.setReceiptId(null);
                exitResult.setFee(fee);
                exitResult.setMessage("Payment failed");
                return exitResult;
            }

            // Generate receipt
            Receipt receipt = receiptService.generateReceipt(ticket, fee);
            receiptService.markReceiptAsPaid(receipt);

            // Release slot
            slotService.releaseSlot(ticket.getSlotId());

            // Deactivate ticket
            ticketService.deactivateTicket(ticketId);

            System.out.println("[CONTROLLER] Vehicle exit successful - Receipt: " + receipt.getId());
            exitResult.setSuccess(true);
            exitResult.setReceiptId(receipt.getId());
            exitResult.setFee(fee);
            exitResult.setMessage("Vehicle exit successful");
            return exitResult;

        } catch (Exception e) {
            System.out.println("[CONTROLLER] Vehicle exit failed: " + e.getMessage());
            exitResult.setSuccess(false);
            exitResult.setReceiptId(null);
            exitResult.setFee(0.0);
            exitResult.setMessage(e.getMessage());
            return exitResult;
        }
    }

    public String generateReceiptText(UUID ticketId) {
        System.out.println("[CONTROLLER] Generating receipt text for ticket: " + ticketId);

        try {
            Optional<Ticket> ticketOpt = ticketService.getTicket(ticketId);
            if (ticketOpt.isEmpty()) {
                return "Ticket not found";
            }

            Ticket ticket = ticketOpt.get();
            double fee = pricingService.calculateFee(ticket);
            Receipt receipt = receiptService.generateReceipt(ticket, fee);

            String receiptText = receiptService.generateReceiptText(receipt, ticket);
            System.out.println("[CONTROLLER] Receipt text generated successfully");
            return receiptText;

        } catch (Exception e) {
            System.out.println("[CONTROLLER] Receipt text generation failed: " + e.getMessage());
            return "Error generating receipt: " + e.getMessage();
        }
    }


    public static class ExitResult{
        private final UUID id;
        private boolean success;
        private UUID receiptId;
        private double fee;
        private String message;


        public ExitResult() {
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

        public UUID getReceiptId() {
            return receiptId;
        }

        public void setReceiptId(UUID receiptId) {
            this.receiptId = receiptId;
        }

        public double getFee() {
            return fee;
        }

        public void setFee(double fee) {
            this.fee = fee;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }
    }
}
