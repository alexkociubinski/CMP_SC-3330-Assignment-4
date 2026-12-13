package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;

import java.util.Objects;

/**
 * Express pricing: higher base fee and per-unit rates, and a larger fragile surcharge.
 */
public class ExpressDeliveryStrategy implements DeliveryCostStrategy {
    private static final int BASE_FEE = 25;
    private static final int COINS_PER_KG = 2;
    private static final int COINS_PER_LEAGUE = 4;
    private static final int FRAGILE_SURCHARGE = 10;

    @Override
    public int estimateCoins(DeliveryRequest request) {
        Objects.requireNonNull(request, "request must not be null");
        int cost = BASE_FEE
                + COINS_PER_KG * request.getWeightKg()
                + COINS_PER_LEAGUE * request.getDistanceLeagues();
        return request.isFragile() ? cost + FRAGILE_SURCHARGE : cost;
    }
}
