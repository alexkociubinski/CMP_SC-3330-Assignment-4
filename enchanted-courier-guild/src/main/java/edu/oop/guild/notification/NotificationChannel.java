package edu.oop.guild.notification;

import edu.oop.guild.model.DeliveryPlan;

/**
 * The modern notification interface the rest of the application expects.
 */
public interface NotificationChannel {
    String send(DeliveryPlan plan);
}
