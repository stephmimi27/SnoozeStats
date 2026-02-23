package persistence;

// Referenced
//              - JsonSerializationDemo

import model.Entry;
import model.UserAccount;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.*;
import org.json.JSONObject;

// Represents a reader that reads SleepTracker from JSON data stored in file
public class JsonReader {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads UserAccount from file and returns it;
    // throws IOException if an error occurs reading data from file
    public UserAccount read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseUserAccount(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();

    }

    // EFFECTS: parses user account from JSON object and returns it
    private UserAccount parseUserAccount(JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        UserAccount ua = new UserAccount(name);
        addEntries(ua, jsonObject);
        return ua;

    }

    // MODIFIES: ua
    // EFFECTS: parses entries from JSON object and adds them to UserAccount
    private void addEntries(UserAccount ua, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("entries");
        for (Object json : jsonArray) {
            JSONObject nextEntry = (JSONObject) json;
            addEntry(ua, nextEntry);
        }
    }

    // MODIFIES: ua
    // EFFECTS: parses entry from JSON object and adds it to UserAccount
    private void addEntry(UserAccount ua, JSONObject jsonObject) {
        int hours = jsonObject.getInt("hours");
        String date = jsonObject.getString("date");
        int quality = jsonObject.getInt("quality");
        Entry entry = new Entry(hours, date, quality);
        ua.addEntry(entry);
    }
}

