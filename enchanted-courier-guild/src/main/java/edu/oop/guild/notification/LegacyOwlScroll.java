package edu.oop.guild.notification;

/**
 * The legacy owl-scroll API. Its method signature does not match NotificationChannel,
 * so the application talks to it through OwlScrollNotificationAdapter.
 */
public class LegacyOwlScroll {
    public String dispatchScroll(String recipient, String inscription) {
        requireText(recipient, "recipient");
        requireText(inscription, "inscription");
        return "Owl scroll sent to " + recipient + ": " + inscription;
    }

    private static void requireText(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " must not be blank");
        }
    }
}
