package edu.oop.guild.creature;

import edu.oop.guild.model.DeliveryRequest;
import edu.oop.guild.model.RealmType;

/**
 * A courier creature that can carry packages within its native realm.
 */
public interface Creature {
    String name();

    int carryingCapacityKg();

    RealmType nativeRealm();

    boolean canCarry(DeliveryRequest request);
}
