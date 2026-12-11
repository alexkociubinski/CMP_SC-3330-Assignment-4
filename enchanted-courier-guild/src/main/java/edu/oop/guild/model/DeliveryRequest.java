package edu.oop.guild.model;
import java.util.Objects;

public class DeliveryRequest{
        private final PackageType packageType;
        private final int weightKg;
        private final int distanceLeagues;
        private final RealmType destinationRealm;
        private final boolean fragile;

        public DeliveryRequest(PackageType packageType, int weightKg, int distanceLeagues, RealmType destinationRealm, boolean fragile){
            // null checks
            Objects.requireNonNull(packageType, "packageType");
            Objects.requireNonNull(destinationRealm, "destinationRealm");

            // make sure weight and distance leagues aren't negative
            if(weightKg <= 0){
                throw new IllegalArgumentException("Weight must be positive");
            }

            if(distanceLeagues <= 0){
                throw new IllegalArgumentException("DIstance must be positive");
            }

            // assign parameters to the object fields
            this.packageType = packageType;
            this.weightKg = weightKg;
            this.distanceLeagues = distanceLeagues;
            this.destinationRealm = destinationRealm;
            this.fragile = fragile;
        }

    // returns the package type
    public PackageType getPackageType() {
        return packageType;
    }

    // Returns the package weight in kilograms
    public int getWeightKg() {
        return weightKg;
    }

    // Returns the delivery distance in leagues
    public int getDistanceLeagues() {
        return distanceLeagues;
    }

    // Returns the destination realm
    public RealmType getDestinationRealm() {
        return destinationRealm;
    }

    // Returns if the package is fragile
    public boolean isFragile() {
        return fragile;
    }
}