package model;

// Referenced
//              - JsonSerializationDemo
//              - Lab5-HelpDesk-Starter
//              - TellerApp
//              - control-and-data-flow-lecture-starters
//              - A1-HelpingHand-Starter
//              - FoodServicesCard-Starter

import java.awt.event.ActionEvent;
import java.util.List;
import model.Event;
import model.EventLog;


import com.sun.javafx.UnmodifiableArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
import persistence.JsonReader;
import persistence.Writable;

import javax.swing.*;
import java.util.*;

// Represents the list of entries that will be made into summaries
public class UserAccount implements Writable {
    private String name;
    private final List<Entry> entries;

    // EFFECTS: constructs a new UserAccount
    public UserAccount(String name) {
        this.name = name;
        entries = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    // MODIFIES: this
    // EFFECTS: adds an entry to the user account
    public void addEntry(Entry entry) {
        entries.add(entry);
        EventLog.getInstance().logEvent(new Event("An entry was added to Steph at "));
    }

    //REQUIRES: userAccount to not be empty
    // EFFECTS: returns the entry with said index
    public Entry getEntry(int index) {
        return entries.get(index);
    }

    // MODIFIES: this
    // EFFECTS: returns unmodified list of entries in the user account
    public List<Entry> getEntries() {
        return Collections.unmodifiableList(entries);
    }


    // EFFECTS: returns number of entries in queue
    public int length() {
        return entries.size();
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("entries", entriesToJson());
        return json;
    }

    // EFFECTS: returns entries in this workroom as a JSON array
    private JSONArray entriesToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Entry e : entries) {
            jsonArray.put(e.toJson());
        }

        return jsonArray;
    }



    // MODIFIES: this and Entry
    // EFFECTS: edits entry in user account
    public boolean editEntry(Entry entry, String type, int number) {
        if (type == "Quality") {
            entry.changeEntryQuality(number);
            return true;
        } else if (type == "Hours") {
            entry.changeEntryHours(number);
            return true;
        } else {
            return false;
        }
    }



    //REQUIRES: userAccount to not be empty
    // EFFECTS: returns the entry index with the matching dateAsleep
    public int getEntryIndex(String date) {
        int index = 0;
        for (Entry cn : entries) {
            if (cn.getDateAsleep() == date) {
                return index;
            }
            index = index + 1;
        }
        return -1;
    }




}

