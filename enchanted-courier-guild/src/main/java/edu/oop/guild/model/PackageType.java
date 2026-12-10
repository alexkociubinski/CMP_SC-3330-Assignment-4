package edu.oop.guild.model;

// create labels
public enum PackageType{
    FOOD("Snack crate"),
    POTION("Potion case"),
    ARTIFACT("Ancient artifact");

    private final String label; // stores the label associated with each enum

    PackageType(String label){ // enum constructor
        this.label = label;
    }

    public String label(){ // return the description
        return label;
    }
}