package edu.oop.guild.seal;
import java.util.Objects;

public class GlowStoneSeal implements PackageSeal{

    //apply the diamond symbols
    @Override
    public String apply(String label){
        Objects.requireNonNull(label, "label");
        return "◆ " + label + " ◆";
    }

    //return the glowstone seal durability
    @Override
    public int durability(){
        return 12;
    }
}