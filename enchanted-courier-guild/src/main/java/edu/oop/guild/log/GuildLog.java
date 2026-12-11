package edu.oop.guild.log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;


public class GuildLog{

    // holds a single instance of Guildlog
    private static final GuildLog INSTANCE = new GuildLog();

    // Stores all the delivery entries
    private final List<String> entries = new ArrayList<>();

    // prevent other classes from creating instances
    private GuildLog(){}

    // returns the GuildLog instance
    public static GuildLog getInstance(){
        return INSTANCE;
    }

    // Records new entry
    public void record(String entry){
        Objects.requireNonNull(entry, "entry");
        entries.add(entry);
    }

    // returns number of recorded entries
    public int size() {
        return entries.size();
    }

    // returns an unmodifiable view of the recorded entries
    public List<String> entries(){
        return Collections.unmodifiableList(entries);
    }

    // removes all the entries
    public void clear(){
        entries.clear();
    }
}
