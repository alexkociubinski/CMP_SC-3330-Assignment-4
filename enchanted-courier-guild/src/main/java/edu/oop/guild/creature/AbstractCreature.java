package edu.oop.guild.creature;

import edu.oop.guild.model.DeliveryRequest;
import edu.oop.guild.model.RealmType;

import java.util.Objects;

/**
 * Shared state and carrying rules for all courier creatures.
 * Subclasses only supply their name, capacity, and native realm.
 */
public abstract class AbstractCreature implements Creature {
    private final String name;
    private final int carryingCapacityKg;
    private final RealmType nativeRealm;

    protected AbstractCreature(String name, int carryingCapacityKg, RealmType nativeRealm) {
        this.name = name;
        this.carryingCapacityKg = carryingCapacityKg;
        this.nativeRealm = nativeRealm;
    }

    @Override
    public String name() {
        return name;
    }

    @Override
    public int carryingCapacityKg() {
        return carryingCapacityKg;
    }

    @Override
    public RealmType nativeRealm() {
        return nativeRealm;
    }

    /**
     * A creature can carry a request only inside its own realm and within its weight limit.
     */
    @Override
    public boolean canCarry(DeliveryRequest request) {
        Objects.requireNonNull(request, "request must not be null");
        return request.getDestinationRealm() == nativeRealm
                && request.getWeightKg() <= carryingCapacityKg;
    }
}
