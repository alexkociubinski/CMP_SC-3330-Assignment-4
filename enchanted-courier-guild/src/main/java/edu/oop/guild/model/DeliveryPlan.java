package edu.oop.guild.model;

import edu.oop.guild.creature.Creature;
import java.util.Objects;

public class DeliveryPlan {

    private final DeliveryRequest request;
    private final Creature courier;
    private final String sealedLabel;
    private final int priceInCoins;

    // constructor initializes and checks delivery plan
    public DeliveryPlan(DeliveryRequest request, Creature courier, String sealedLabel, int priceInCoins) {

        // null checks
        Objects.requireNonNull(request, "request");
        Objects.requireNonNull(courier, "courier");
        Objects.requireNonNull(sealedLabel, "sealedLabel");

        // make sure the price is right (not negative)
        if (priceInCoins < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }

        // assign parameters to the object's fields.
        this.request = request;
        this.courier = courier;
        this.sealedLabel = sealedLabel;
        this.priceInCoins = priceInCoins;
    }

    // returns original delivery request
    public DeliveryRequest getRequest() {
        return request;
    }

    // returns the selected courier
    public Creature getCourier() {
        return courier;
    }

    // returns the sealed package label
    public String getSealedLabel() {
        return sealedLabel;
    }

    // returns the delivery price in coins
    public int getPriceInCoins() {
        return priceInCoins;
    }

    // create a summary of the delivery plan
    public String summary() {
        return courier.name() + " delivers " + sealedLabel
                + " for " + priceInCoins + " coins";
    }
}
