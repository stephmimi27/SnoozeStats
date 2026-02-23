package ui;

import model.Entry;
import model.UserAccount;

// Referenced
//              - JsonSerializationDemo
//              - Lab5-HelpDesk-Starter
//              - TellerApp
//              - control-and-data-flow-lecture-starters
//              - A1-HelpingHand-Starter
//              - FoodServicesCard-Starter

import persistence.JsonReader;
import persistence.JsonWriter;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

// Sleep tracker application
public class SleepApp {
    private static final String JSON_STORE = "./data/workroom.json";
    private UserAccount user1;
    private Entry entry;
    private Scanner input;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;


    // EFFECTS: runs the sleep application
    public SleepApp() throws FileNotFoundException {
        input = new Scanner(System.in);
        user1 = new UserAccount("steph");
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        runSleep();
    }

    // MODIFIES: this
    // EFFECTS: process user input
    private void runSleep() {
        boolean keepGoing = true;
        String command = null;

        init();
        initE();

        while (keepGoing) {
            displayMenu();
            command = input.next();
            command = command.toLowerCase();

            if (command.equals("l")) {
                keepGoing = false;
            } else {
                processCommand(command);
            }
        }

        System.out.println("\nOk bye!");
    }

    // MODIFIES: this
    // EFFECTS: processes user command
    private void processCommand(String command) {
        if (command.equals("a")) {
            doAddHours();
        } else if (command.equals("e")) {
            doEdit();
        } else if (command.equals("o")) {
            doSummary();
        } else if (command.equals("c")) {
            printXEntry();
        } else if (command.equals("p")) {
            printEntries();
        } else if (command.equals("s")) {
            saveUserAccount();
        } else if (command.equals("w")) {
            loadUserAccount();
        } else {
            System.out.println("That's not an option");
        }
    }

    // MODIFIES: this and entry
    // EFFECTS: edits the latest entry
    private void doEdit1() {
        System.out.print("This will change your most recent entry");
        System.out.print("\nHow many hours did you actually sleep? ");
        user1.editEntry(entry, "Hours", input.nextInt());
        System.out.print("This will change your most recent entry");
        System.out.print("\nHow well did you actually sleep? ");
        user1.editEntry(entry, "Quality", input.nextInt());
    }


    // MODIFIES: this
    // EFFECTS: initializes user account
    private void init() {
        user1 = new UserAccount("Steph");
        input = new Scanner(System.in);
        input.useDelimiter("\n");
    }

    // MODIFIES: this
    // EFFECTS: initializes first entry
    private void initE() {
        entry = new Entry(0, "", 0);
        input = new Scanner(System.in);
        input.useDelimiter("\n");
    }

    //EFFECTS: display menu of options to user
    private void displayMenu() {
        System.out.println("Hello");
        System.out.println("What would you like to do?");
        System.out.println("\ta -> add");
        System.out.println("\te -> edit");
        System.out.println("\to -> overall summary");
        System.out.println("\tc -> check nth entry");
        System.out.println("\tp -> print entries");
        System.out.println("\ts -> save work room to file");
        System.out.println("\tw -> load work room from file");
        System.out.println("\tl -> leave");
    }

    // MODIFIES: this
    // EFFECTS: adds hours to entry
    private void doAddHours() {
        UserAccount selected = selectUser();
        System.out.print("\nHow many hours did you sleep? ");
        double hoursAsleep = input.nextDouble();
        initE();
        if (hoursAsleep < 0.0) {
            System.out.println("You cannot sleep less than 0 hours...\n");
        } else if (hoursAsleep > 24.0) {
            System.out.println("Sleep lasted longer than a full day? Please make a second entry...\n");
        } else {
            selected.addEntry(entry);
            entry.addHours(hoursAsleep);
            doAddDate();
        }
    }

    // MODIFIES: THIS
    // EFFECTS: adds date to entry
    private void doAddDate() {
        System.out.print("\nWhat day did you sleep in dd/mm/yy format? ");
        String dateAsleep = input.next();

        entry.addDate(dateAsleep);
        doAddQuality();
    }

    // MODIFIES: this
    // EFFECTS: adds quality to entry
    private void doAddQuality() {
        System.out.print("\nOn a scale of 1 to 5 how well did you sleep today? ");
        double quality = input.nextDouble();
        if (quality < 1) {
            System.out.println("Ratings are limited to 1-5\n");
        } else if (quality > 5) {
            System.out.println("Ratings are limited to 1-5\n");
        } else {
            entry.addQuality(quality);
        }
        printEntry(entry);


    }

    // MODIFIES: this and entry
    // EFFECTS: changes the entry
    private void doEdit() {
        UserAccount selected = selectUser();
        String edit = "";
        while (!(edit.equals("h") || edit.equals("q"))) {
            System.out.println("\nWould you like to change the hours or quality:");
            System.out.println("\th -> hours");
            System.out.println("\tq -> quality");
            edit = input.next();
            edit = edit.toLowerCase(Locale.ROOT);
        }

        if (edit.equals("h")) {
            System.out.print("This will change your most recent entry");
            System.out.print("\nHow many hours did you actually sleep? ");
            //entry.changeEntryHours(input.nextInt());
            user1.editEntry(entry, "Hours", input.nextInt());
        }
        if (edit.equals("q")) {
            System.out.print("This will change your most recent entry");
            System.out.print("\nHow well did you actually sleep? ");
            user1.editEntry(entry, "Quality", input.nextInt());

        }
        printEntry(entry);
    }

    //EFFECTS: shows the number of entries entered
    private void doSummary() {
        System.out.println("You have entered " + user1.length() + " entries");

    }


    //EFFECTS: prompts user to select r for a returning user and g for guest and returns it
    private UserAccount selectUser() {
        String selection = "";

        while (!(selection.equals("r") || selection.equals("g"))) {
            System.out.println("r for returning");
            System.out.println("g for guest");
            selection = input.next();
            selection = selection.toLowerCase(Locale.ROOT);
        }

        if (selection.equals("r")) {
            return user1;
        } else {
            return new UserAccount("Steph1");

        }

    }

    //EFFECTS: prints the entry to the screen
    private void printEntry(Entry entry) {
        System.out.println("Entry for " + entry.getDateAsleep());
        System.out.println("Hours Asleep\n" + entry.getHoursAsleep());
        System.out.println("Day Asleep\n" + entry.getDateAsleep());
        System.out.println("Quality of Sleep\n" + entry.getQuality());

    }

    //EFFECTS: print the nth entry to screen
    private void printXEntry() {
        UserAccount selected = selectUser();
        System.out.println(("Which entry number would you like to check?"));
        int num = input.nextInt() - 1;
        Entry ent = selected.getEntry(num);
        printEntry(ent);
    }

    // EFFECTS: prints all the entries in UserAccount to the console
    private void printEntries() {
        List<Entry> entries = user1.getEntries();

        for (Entry e : entries) {
            System.out.println(e);
        }
    }

    // EFFECTS: saves the UserAccount to file
    private void saveUserAccount() {
        try {
            jsonWriter.open();
            jsonWriter.write(user1);
            jsonWriter.close();
            System.out.println("Saved " + user1.getName() + " to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS: loads UserAccount from file
    private void loadUserAccount() {
        try {
            user1 = jsonReader.read();
            System.out.println("Loaded " + user1.getName() + " from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }
}