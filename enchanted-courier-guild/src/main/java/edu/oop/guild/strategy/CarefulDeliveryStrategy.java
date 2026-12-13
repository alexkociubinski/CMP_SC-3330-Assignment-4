package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;
import edu.oop.guild.model.PackageType;

import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;

/**
 * Careful pricing: every package is already handled as if fragile, so the price
 * depends on a per-package-type handling fee instead of the fragile flag.
 */
public class CarefulDeliveryStrategy implements DeliveryCostStrategy {
    private static final int BASE_FEE = 20;
    private static final int COINS_PER_KG = 2;
    private static final int COINS_PER_LEAGUE = 2;
    private static final Map<PackageType, Integer> HANDLING_FEES = new EnumMap<>(Map.of(
            PackageType.FOOD, 0,
            PackageType.POTION, 5,
            PackageType.ARTIFACT, 17));

    @Override
    public int estimateCoins(DeliveryRequest request) {
        Objects.requireNonNull(request, "request must not be null");
        return BASE_FEE
                + COINS_PER_KG * request.getWeightKg()
                + COINS_PER_LEAGUE * request.getDistanceLeagues()
                + HANDLING_FEES.get(request.getPackageType());
    }
}
