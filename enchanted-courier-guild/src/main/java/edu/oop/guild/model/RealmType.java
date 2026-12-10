package edu.oop.guild.model;

// create available delivery desinations
public enum RealmType{
    SKY("Sky Kingdom"),
    UNDERGROUND("Underground Market");

    private final String displayName; // stores the displayname associated with each enum

    RealmType(String displayName){ // enum constructor
        this.displayName = displayName;
    }

    public String displayName(){ // return the name of destination
        return displayName;
    }
}