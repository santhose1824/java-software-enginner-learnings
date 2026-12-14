package parking_lot;

import parking_lot.controller.admin.AdminController;
import parking_lot.controller.entry.EntryController;
import parking_lot.controller.exit.ExitController;
import parking_lot.domain.entry.Ticket;
import parking_lot.domain.exit.PricingRule;
import parking_lot.enums.VehicleType;
import parking_lot.repository.entry.FloorRepository;
import parking_lot.repository.entry.SlotRepository;
import parking_lot.repository.entry.TicketRepository;
import parking_lot.repository.exit.PaymentRepository;
import parking_lot.repository.exit.PricingRepository;
import parking_lot.service.admin.AdminService;
import parking_lot.service.entry.SlotService;
import parking_lot.service.entry.TicketService;
import parking_lot.service.exit.PaymentService;
import parking_lot.service.exit.PricingService;
import parking_lot.service.exit.ReceiptService;

import java.util.List;
import java.util.UUID;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== PARKING LOT LLD SIMULATION ===");
        System.out.println("This simulation demonstrates the complete parking lot system flow\n");

        TicketRepository ticketRepository = new TicketRepository();
        SlotRepository slotRepository = new SlotRepository();
        FloorRepository floorRepository = new FloorRepository();
        PricingRepository pricingRuleRepository = new PricingRepository();
        PaymentRepository paymentRepository = new PaymentRepository();


        TicketService ticketService = new TicketService(ticketRepository);
        SlotService slotService = new SlotService(slotRepository);
        PricingService pricingService = new PricingService(pricingRuleRepository);
        PaymentService paymentService = new PaymentService(paymentRepository);
        ReceiptService receiptService = new ReceiptService();
        AdminService adminService = new AdminService(floorRepository, slotRepository, pricingRuleRepository);


        EntryController entryController = new EntryController(ticketService, slotService);
        ExitController exitController = new ExitController(ticketService, pricingService, paymentService, receiptService, slotService);
        AdminController adminController = new AdminController(adminService);


        System.out.println("=== INITIALIZATION PHASE ===");
        adminController.initializeParkingLot();
        adminController.getParkingStatus();


        System.out.println("\n=== ENTRY FLOW SIMULATION ===");
        simulateVehicleEntry(entryController, "ABC123", VehicleType.CAR);
        simulateVehicleEntry(entryController, "XYZ789", VehicleType.BIKE);
        simulateVehicleEntry(entryController, "DEF456", VehicleType.TRUCK);

        System.out.println("\n=== EXIT FLOW SIMULATION ===");

        List<UUID> activeTickets = ticketRepository.findActiveTickets().stream()
                .map(Ticket::getId)
                .toList();

        System.out.println("[REPOSITORY] Found " + activeTickets.size() + " active tickets");

        for (UUID ticketId : activeTickets) {
            simulateVehicleExit(exitController, ticketId);
        }

        System.out.println("\n=== ADMIN OPERATIONS SIMULATION ===");
        simulateAdminOperations(adminController);


        System.out.println("\n=== FINAL STATUS ===");
        adminController.getParkingStatus();

        System.out.println("\n=== SIMULATION COMPLETED ===");

    }

    private static void simulateVehicleEntry(EntryController entryController, String licensePlate, VehicleType vehicleType) {
        System.out.println("\n--- Vehicle Entry Simulation ---");
        EntryController.EntryResult result = entryController.enterVehicle(licensePlate, vehicleType);

        if (result.isSuccess()) {
            System.out.println("✅ Entry successful - Ticket ID: " + result.getTicketId());
        } else {
            System.out.println("❌ Entry failed: " + result.getMessage());
        }
    }

    private static void simulateVehicleExit(ExitController exitController, UUID ticketId) {
        System.out.println("\n--- Vehicle Exit Simulation ---");
        ExitController.ExitResult result = exitController.exitVehicle(ticketId);

        if (result.isSuccess()) {
            System.out.println("✅ Exit successful - Receipt ID: " + result.getReceiptId());
            System.out.println("💰 Total Fee: $" + String.format("%.2f", result.getFee()));
            System.out.println("💳 Payment Status: SUCCESS");

            // Generate receipt text
            String receiptText = exitController.generateReceiptText(ticketId);
            System.out.println(receiptText);
        } else {
            System.out.println("❌ Exit failed: " + result.getMessage());
        }
    }

    private static void simulateAdminOperations(AdminController adminController) {
        System.out.println("\n--- Admin Operations Simulation ---");

        // Add a new floor
        adminController.addFloor(3);

        // Add slots to the new floor
        adminController.addSlotsToFloor(3, VehicleType.CAR, 10);
        adminController.addSlotsToFloor(3, VehicleType.EV, 5);

        // Update pricing for CAR
        adminController.updatePricingRule(VehicleType.CAR, 25.0, 60.0);

        // Update flat pricing for BIKE
        adminController.updateFlatPricing(VehicleType.BIKE, 35.0);

        // Update hourly pricing for TRUCK
        adminController.updateHourlyPricing(VehicleType.TRUCK, 40.0);

        // Add a new pricing rule for EV
        PricingRule newEvRule = new PricingRule();
        newEvRule.setVehicleType(VehicleType.EV);
        newEvRule.setRatePerHour(18.0);
        newEvRule.setFlatRate(50.0);

        adminController.addPricingRule(newEvRule);

        System.out.println("✅ Admin operations completed successfully");
    }
}
