package edu.oop.guild.seal;
import java.util.Objects;

public class SkyRibbonSeal implements PackageSeal {

    // apply the cloud sumbols
    @Override
    public String apply(String label) {
        Objects.requireNonNull(label, "label"); // null check
        return "☁ " + label + " ☁";
    }

    // Returns the durability rating
    @Override
    public int durability() {
        return 7;
    }
}
