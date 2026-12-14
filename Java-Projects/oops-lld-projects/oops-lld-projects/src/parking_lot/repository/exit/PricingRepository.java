package parking_lot.repository.exit;

import parking_lot.domain.exit.PricingRule;
import parking_lot.enums.VehicleType;

import java.util.*;

public class PricingRepository {

    private Map<UUID, PricingRule> rules = new HashMap<>();
    private Map<VehicleType, UUID> vehicleTypeToRule = new HashMap<>();

    public PricingRule save(PricingRule rule) {
        rules.put(rule.getId(), rule);
        vehicleTypeToRule.put(rule.getVehicleType(), rule.getId());
        return rule;
    }

    public Optional<PricingRule> findById(UUID ruleId) {
        return Optional.ofNullable(rules.get(ruleId));
    }

    public Optional<PricingRule> findByVehicleType(VehicleType vehicleType) {
        UUID ruleId = vehicleTypeToRule.get(vehicleType);
        return ruleId != null ? Optional.ofNullable(rules.get(ruleId)) : Optional.empty();
    }

    public List<PricingRule> findAll() {
        return new ArrayList<>(rules.values());
    }

    public void update(PricingRule rule) {
        if (rules.containsKey(rule.getId())) {
            rules.put(rule.getId(), rule);
            vehicleTypeToRule.put(rule.getVehicleType(), rule.getId());
        }
    }

    public void delete(UUID ruleId) {
        PricingRule rule = rules.remove(ruleId);
        if (rule != null) {
            vehicleTypeToRule.remove(rule.getVehicleType());
        }
    }

    public void clear() {
        rules.clear();
        vehicleTypeToRule.clear();
    }
}
