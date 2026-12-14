package parking_lot.service.exit;

import parking_lot.domain.entry.Ticket;
import parking_lot.domain.exit.PricingRule;
import parking_lot.enums.VehicleType;
import parking_lot.repository.exit.PricingRepository;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Optional;

public class PricingService {
    private PricingRepository pricingRepository;

    public PricingService(PricingRepository pricingRepository) {
        this.pricingRepository = pricingRepository;
    }

    public double calculateFee(Ticket ticket){

        System.out.println("[SERVICE] Calculating fee for ticket : "+ticket.getId());

        VehicleType vehicleType = VehicleType.CAR;

        Optional<PricingRule> rule = pricingRepository.findByVehicleType(vehicleType);

        if(rule.isEmpty()){
            throw new IllegalStateException("No pricing rule found for vehicle type "+vehicleType);
        }

        PricingRule pricingRule = rule.get();

        double flatRate = pricingRule.getFlatRate();
        double ratePerHour = calculateRatePerHour(ticket,pricingRule.getRatePerHour());


        double finalFee = Math.min(flatRate, ratePerHour);

        System.out.println("[SERVICE] Flat fee: " + flatRate + ", Hourly fee: " + ratePerHour + ", Final fee: " + finalFee + " for vehicle type: " + vehicleType);

        return finalFee;
    }


    public double calculateRatePerHour(Ticket ticket, double ratePerHour){
        Duration duration = Duration.between(ticket.getEntryTime(), LocalDateTime.now());
        long hours = duration.toHours();

        if(hours < 1){
            hours = 1;
        }

        return hours * ratePerHour;
    }


}
