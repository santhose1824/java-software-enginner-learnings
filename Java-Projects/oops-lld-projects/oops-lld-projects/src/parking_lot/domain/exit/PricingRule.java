package parking_lot.domain.exit;

import parking_lot.enums.RuleType;
import parking_lot.enums.VehicleType;

import java.util.UUID;

public class PricingRule {
    private final UUID id;
    private VehicleType vehicleType;
    private double ratePerHour;
    private double flatRate;
    private RuleType ruleType;

    public PricingRule(){
        this.id = UUID.randomUUID();
    }

    public UUID getId() {
        return id;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    public double getRatePerHour() {
        return ratePerHour;
    }

    public void setRatePerHour(double ratePerHour) {
        this.ratePerHour = ratePerHour;
    }

    public double getFlatRate() {
        return flatRate;
    }

    public void setFlatRate(double flatRate) {
        this.flatRate = flatRate;
    }



    /*
        Business Logic helper methods
            -to update the rates
            -to update the flatRate
            -to update the hourlyRate
     */
    public void updateRates(double ratePerHour, double flatRate){
        this.ratePerHour = ratePerHour;
        this.flatRate = flatRate;
    }

    public void updateFlatRate(double flatRate){
        this.flatRate = flatRate;
    }

    public void updateHourRate(double ratePerHour){
        this.ratePerHour = ratePerHour;
    }

    @Override
    public String toString() {
        return "PricingRule{" +
                "id=" + id +
                ", vehicleType=" + vehicleType +
                ", ratePerHour=" + ratePerHour +
                ", flatRate=" + flatRate +
                ", ruleType=" + ruleType +
                '}';
    }
}
