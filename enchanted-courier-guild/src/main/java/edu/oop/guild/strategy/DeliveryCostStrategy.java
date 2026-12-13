package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;

/**
 * Strategy interface: each implementation is one pricing algorithm.
 */
public interface DeliveryCostStrategy {
    int estimateCoins(DeliveryRequest request);
}
