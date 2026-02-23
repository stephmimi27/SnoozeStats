package model;

// Referenced
//              - Lab5-HelpDesk-Starter
//              - TellerApp
//              - control-and-data-flow-lecture-starters
//              - A1-HelpingHand-Starter
//              - FoodServicesCard-Starter

import org.json.JSONObject;
import persistence.Writable;


// Entries for each day added
public class Entry implements Writable {
    private double hoursAsleep;        //tracks the hours asleep made during that entry
    private String dateAsleep;      //the date the user went to sleep and acts as an account id
    private double quality;            //quality of sleep on a 1-5 scale

    // REQUIRES:hoursAsleep >= 0
    //          hourAsleep <= 24
    //          dateAsleep does not repeat
    //          quality is between 1 and 5
    // EFFECTS: each entry has a note of how many hours asleep, date asleep, and quality
    public Entry(int hoursAsleep, String dateAsleep, int quality) {
        this.hoursAsleep = hoursAsleep;
        this.dateAsleep = dateAsleep;
        this.quality = quality;
    }

    // EFFECTS: returns hours asleep
    public double getHoursAsleep() {
        return hoursAsleep;
    }

    // EFFECTS: returns date asleep
    public String getDateAsleep() {
        return dateAsleep;
    }

    //EFFECTS: returns quality of sleep from 1-5
    public double getQuality() {
        return quality;
    }

    // EFFECTS: returns string representation of this entry
    public String toString() {
        return hoursAsleep + " hours asleep on " + dateAsleep + " at quality " + quality;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("hours", hoursAsleep);
        json.put("date", dateAsleep);
        json.put("quality", quality);
        return json;
    }

    // REQUIRES: hoursAsleep >= 0 and <=24
    // MODIFIES: this
    // EFFECTS: adds hours asleep
    public double addHours(double hours) {
        hoursAsleep = hoursAsleep + hours;
        return hoursAsleep;
    }

    // MODIFIES: this
    // EFFECTS: adds hours asleep
    public String addDate(String date) {
        dateAsleep = date;
        return dateAsleep;

    }

    // REQUIRES: quality remains between 1 and 5
    // MODIFIES: this
    // EFFECTS: adds hours asleep
    public double addQuality(double q) {
        quality = quality + q;
        return quality;
    }

    // MODIFIES: this
    // EFFECTS: changes hours or quality
    public double changeEntryHours(double newHours) {
        hoursAsleep = hoursAsleep * 0 + newHours;
        return hoursAsleep;
    }

    // MODIFIES: this
    // EFFECTS: changes hours or quality
    public double changeEntryQuality(double newQuality) {
        quality = quality * 0 + newQuality;
        return quality;
    }



}

