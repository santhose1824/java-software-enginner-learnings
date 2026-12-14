package parking_lot.service.admin;

import parking_lot.domain.entry.Floor;
import parking_lot.domain.entry.ParkingSlot;
import parking_lot.domain.exit.PricingRule;
import parking_lot.enums.VehicleType;
import parking_lot.repository.entry.FloorRepository;
import parking_lot.repository.entry.SlotRepository;
import parking_lot.repository.exit.PricingRepository;

import java.util.List;
import java.util.Map;

public class AdminService {
    private FloorRepository floorRepository;
    private SlotRepository slotRepository;
    private PricingRepository pricingRepository;


    public AdminService(FloorRepository floorRepository, SlotRepository slotRepository,
                        PricingRepository pricingRuleRepository) {
        this.floorRepository = floorRepository;
        this.slotRepository = slotRepository;
        this.pricingRepository = pricingRuleRepository;
        System.out.println("[SERVICE] AdminService initialized");

    }

    public void initializeParkingLot() {
        System.out.println("[SERVICE] Initializing parking lot with default configuration");

        // Create 3 floors
        for (int i = 0; i < 3; i++) {
            addFloor(i);
        }

        // Add slots to floor 0
        addSlotsToFloor(0, VehicleType.BIKE, 20);
        addSlotsToFloor(0, VehicleType.CAR, 30);
        addSlotsToFloor(0, VehicleType.TRUCK, 5);

        // Add slots to floor 1
        addSlotsToFloor(1, VehicleType.CAR, 40);
        addSlotsToFloor(1, VehicleType.EV, 10);

        // Add slots to floor 2
        addSlotsToFloor(2, VehicleType.CAR, 35);
        addSlotsToFloor(2, VehicleType.EV, 15);

        // Initialize default pricing rules
        initializeDefaultPricingRules();

        System.out.println("[SERVICE] Parking lot initialization completed");
    }


    private void addFloor(int floorNumber){
        System.out.println("[SERVICE] Adding floor with number: " + floorNumber);
        if(floorRepository.existsByNumber(floorNumber)){
            System.out.println("[REPOSITORY] Floor number " + floorNumber + " exists: true");
            return;
        }
        Floor floor = new Floor();
        floor.setFloorNumber(floorNumber);
        floorRepository.save(floor);
        System.out.println("[SERVICE] Floor added successfully: " + floor.getId());
    }

    private void addSlotsToFloor(int floorNumber, VehicleType slotType,int count){
        System.out.println("[SERVICE] Adding " + count + " slots of type " + slotType + " to floor " + floorNumber);
        Floor floor = floorRepository.findByFloorNumber(floorNumber).orElseThrow(
                () -> new IllegalStateException("Floor " + floorNumber + " not found")
        );

        for (int i = 0; i < count; i++) {
            ParkingSlot slot = new ParkingSlot();
            slot.setSlotType(slotType);
            slot.setFloorNumber(floorNumber);
            floor.addSlot(slot);
            slotRepository.saveSlot(slot);   // add this line
        }
        System.out.println("[SERVICE] Added " + count + " slots to floor " + floorNumber);
    }


    private void initializeDefaultPricingRules() {
        System.out.println("[REPOSITORY] Initializing default pricing rules");

        PricingRule bikeRule = new PricingRule();
        bikeRule.setVehicleType(VehicleType.BIKE);
        bikeRule.setFlatRate(30.0);
        bikeRule.setRatePerHour(30.0);

        PricingRule carRule = new PricingRule();
        carRule.setVehicleType(VehicleType.CAR);
        carRule.setFlatRate(60.0);
        carRule.setRatePerHour(20.0);

        PricingRule truckRule = new PricingRule();
        truckRule.setVehicleType(VehicleType.TRUCK);
        truckRule.setFlatRate(90.0);
        truckRule.setRatePerHour(30.0);

        PricingRule evRule = new PricingRule();
        evRule.setVehicleType(VehicleType.EV);
        evRule.setFlatRate(45.0);
        evRule.setRatePerHour(15.0);

        pricingRepository.save(bikeRule);
        pricingRepository.save(carRule);
        pricingRepository.save(truckRule);
        pricingRepository.save(evRule);
    }

    public void addFloorPublic(int floorNumber) {
        addFloor(floorNumber);
    }

    public void addSlotsToFloorPublic(int floorNumber, VehicleType slotType, int count) {
        addSlotsToFloor(floorNumber, slotType, count);
    }

    public void updatePricingRule(VehicleType vehicleType, double ratePerHour, double flatRate) {
        System.out.println("[SERVICE] Updating pricing rule for " + vehicleType);

        PricingRule rule = pricingRepository.findByVehicleType(vehicleType)
                .orElseThrow(() -> new IllegalStateException("Pricing rule not found for " + vehicleType));

        rule.updateRates(ratePerHour, flatRate);
        pricingRepository.update(rule);
        System.out.println("[SERVICE] Pricing rule updated successfully");
    }


    public void updateFlatPricing(VehicleType vehicleType, double flatRate) {
        System.out.println("[SERVICE] Updating flat pricing for " + vehicleType + " to " + flatRate);

        PricingRule rule = pricingRepository.findByVehicleType(vehicleType)
                .orElseThrow(() -> new IllegalStateException("Pricing rule not found for " + vehicleType));

        rule.updateFlatRate(flatRate);
        pricingRepository.update(rule);
        System.out.println("[SERVICE] Flat pricing updated successfully");
    }

    public void updateHourlyPricing(VehicleType vehicleType, double ratePerHour) {
        System.out.println("[SERVICE] Updating hourly pricing for " + vehicleType + " to " + ratePerHour);

        PricingRule rule = pricingRepository.findByVehicleType(vehicleType)
                .orElseThrow(() -> new IllegalStateException("Pricing rule not found for " + vehicleType));

        rule.updateHourRate(ratePerHour);
        pricingRepository.update(rule);
        System.out.println("[SERVICE] Hourly pricing updated successfully");
    }

    public void addPricingRule(PricingRule rule) {
        System.out.println("[SERVICE] Adding new pricing rule for " + rule.getVehicleType());
        pricingRepository.save(rule);
        System.out.println("[SERVICE] Pricing rule added successfully");
    }

    public Map<String, Object> getParkingStatus() {
        System.out.println("[SERVICE] Getting parking lot status");

        List<Floor> floors = floorRepository.findAll();
        System.out.println("[SERVICE] Total floors: " + floors.size());

        for (Floor floor : floors) {
            System.out.println("[SERVICE] Floor " + floor.getFloorNumber() + " has " + floor.getTotalSlots() + " slots");
        }

        Map<VehicleType, Long> slotStats = slotRepository.getSlotStatics();
        System.out.println("[SERVICE] Slot statistics: " + slotStats);

        return Map.of(
                "totalFloors", floors.size(),
                "slotStatistics", slotStats
        );
    }
}
