package edu.oop.guild.notification;

import edu.oop.guild.model.DeliveryPlan;

import java.util.Objects;

/**
 * Adapter: presents the legacy owl-scroll API as a NotificationChannel by
 * translating a DeliveryPlan into a recipient and inscription.
 */
public class OwlScrollNotificationAdapter implements NotificationChannel {
    private final LegacyOwlScroll owlScroll;

    public OwlScrollNotificationAdapter(LegacyOwlScroll owlScroll) {
        this.owlScroll = Objects.requireNonNull(owlScroll, "owlScroll must not be null");
    }

    @Override
    public String send(DeliveryPlan plan) {
        Objects.requireNonNull(plan, "plan must not be null");
        String recipient = plan.getRequest().getDestinationRealm().displayName();
        return owlScroll.dispatchScroll(recipient, plan.summary());
    }
}
