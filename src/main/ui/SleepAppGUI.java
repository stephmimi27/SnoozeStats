package ui;

import model.Entry;
import model.Event;
import model.EventLog;
import model.UserAccount;
import persistence.JsonReader;
import persistence.JsonWriter;
import java.awt.event.WindowAdapter;

// Referenced
//              - B02-SpaceInvadersBase
//              - SimpleDrawingPlayer-Starter
//              - AlarmSystem
//              - https://www.javatpoint.com/java-jbutton
//              - https://www.youtube.com/watch?v=5o3fMLPY7qY&t=486s&ab_channel=AlexLee
//              - https://www.youtube.com/watch?v=iE8tZ0hn2Ws&ab_channel=AlexLee
//              - https://stackoverflow.com/questions/9778621/how-to-make-a-jmenu-item-do-something-when-its-clicked
//              - https://stackhowto.com/how-to-change-font-size-and-font-style-of-a-jlabel/
//              - https://examples.javacodegeeks.com/desktop-java/swing/jlabel/set-background-color-in-jlabel/
//              - https://www.javatpoint.com/java-jbutton - https://javapointers.com/java/java-se/actionlistener/#:
//                ~:text=ActionListener%20in%20Java%20is%20a,keyword%20to%20the%20class%20definition.
//              - https://stackoverflow.com/questions/29062013/how-do-i-add-multiple-buttons-to-jframe
//              - https://www.flaticon.com/search?word=sleeping%20bear
//              - https://docs.oracle.com/javase/tutorial/uiswing/examples/components/index.html
//

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

// The main GUI
public class SleepAppGUI implements ActionListener {
    private static final String JSON_STORE = "./data/workroom.json";
    private UserAccount user1;
    private Entry entry;
    private Scanner input;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    private static final int WIDTH = 500;
    private static final int HEIGHT = 500;

    private JFrame mainFrame;
    private JFrame newEntryFrame;
    private JFrame newEditFrame;
    private JFrame printFrame;
    private JFrame pictureFrame;

    private JPanel titlePanel;
    private JPanel buttonPanel;
    private JPanel newEntryPanel;
    private JPanel newEditPanel;
    private JPanel printPanel;
    private JPanel picturePanel;

    private JLabel title;
    private JLabel sub;
    private JLabel hours;
    private JLabel date;
    private JLabel quality;
    private JLabel entered;
    private JLabel editHours;
    private JLabel confirmed;
    private JLabel editQuality;
    private JLabel printed;
    private JLabel pictured;

    private JButton create;
    private JButton edit;
    private JButton print;
    private JButton save;
    private JButton load;
    private JButton enter;
    private JButton confirm;
    private JButton picture;

    private JTextField userHours;
    private JTextField userDate;
    private JTextField userQuality;
    private JTextField editUserHours;
    private JTextField editUserQuality;

    private ImageIcon image;



    // EFFECTS: sets up the main screen
    public SleepAppGUI() throws FileNotFoundException {

        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        init();
        initE();
        buttons();

        mainFrame = new JFrame();

        mainFrame.setSize(WIDTH, HEIGHT);
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setUndecorated(false);

        addTitlePanel();
        addButtonPanel();


        mainFrame.setVisible(true);
        mainFrame.add(titlePanel);
        mainFrame.add(buttonPanel);
        mainFrame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                printLog(EventLog.getInstance());
                System.exit(0);
            }
        });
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


    // MODIFIES: this
    // EFFECTS: loads title
    public void addTitlePanel() {
        titlePanel = new JPanel();
        titlePanel.setBackground(new Color(174, 220, 207));
        titlePanel.setPreferredSize(new Dimension(1000, 300));
        titlePanel.setLayout(new FlowLayout(1));

        // loads the title on
        title = new JLabel("My Sleep Tracker");
        title.setFont(new Font("Serif", Font.BOLD, 50));
        title.setPreferredSize(new Dimension(1000, 300));
        titlePanel.add(title);

        // loads subheading on
        sub = new JLabel("What would you like to do?");
        sub.setFont(new Font("Serif", Font.ITALIC, 30));
        sub.setPreferredSize(new Dimension(500, 300));
        titlePanel.add(sub);
    }

    // MODIFIES: this
    // EFFECTS: loads the buttons panel
    public void addButtonPanel() {
        buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(255, 255, 255));
        buttonPanel.setPreferredSize(new Dimension(1000, 800));
        buttonPanel.setLayout(new FlowLayout(1));
        buttonPanel.add(create);
        buttonPanel.add(edit);
        buttonPanel.add(print);
        buttonPanel.add(picture);
        buttonPanel.add(load);
        buttonPanel.add(save);

    }

    // MODIFIES: this
    // EFFECTS: loads the buttons
    private void buttons() {
        create = new JButton("create");
        create.addActionListener(this);

        edit = new JButton("edit");
        edit.addActionListener(this);

        print = new JButton("print");
        print.addActionListener(this);

        load = new JButton("load");
        load.setHorizontalAlignment(JButton.CENTER);
        load.setVerticalTextPosition(JButton.TOP);
        load.addActionListener(this);

        save = new JButton("save");
        save.setHorizontalAlignment(JButton.CENTER);
        save.setVerticalTextPosition(JButton.TOP);
        save.addActionListener(this);

        picture = new JButton("picture");
        picture.setHorizontalAlignment(JButton.CENTER);
        picture.setVerticalTextPosition(JButton.TOP);
        picture.addActionListener(this);
    }

    // MODIFIES: this
    // EFFECTS: initiates whatever happens when each button is pressed
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == create) {
            setNewEntry();
        } else if (e.getSource() == edit) {
            setEditEntry();
        } else if (e.getSource() == print) {
            printConsole();
        } else if (e.getSource() == load) {
            loadUserAccount();
        } else if (e.getSource() == save) {
            saveUserAccount();
        } else if (e.getSource() == enter) {
            hitEnter();
        } else if (e.getSource() == confirm) {
            hitConfirm();
        } else if (e.getSource() == picture) {
            loadPicture();
        }
    }

    // MODIFIES: this, entry and user account
    // EFFECTS: adds to the list and saves it
    private void hitEnter() {
        initE();
        user1.addEntry(entry);
        entry.addHours(Integer.parseInt(userHours.getText()));
        entry.addDate(userDate.getText());
        entry.addQuality(Integer.parseInt(userQuality.getText()));
        entered.setText("On " + entry.getDateAsleep()
                + " you slept " + entry.getHoursAsleep()
                + " hours at " + entry.getQuality() + " quality!");
        saveUserAccount();
       // System.out.println("You have entered " + user1.length() + " entries");
    }
    // MODIFIES: this, entry and useraccount
    // EFFECTS: edits the latest entry

    private void hitConfirm() {
        user1.editEntry(entry, "Hours", Integer.parseInt(editUserHours.getText()));
        user1.editEntry(entry, "Quality", Integer.parseInt(editUserQuality.getText()));
        confirmed.setText("On " + entry.getDateAsleep()
                + " you slept " + entry.getHoursAsleep()
                + " hours at " + entry.getQuality() + " quality!");
        saveUserAccount();
        //System.out.println("You have entered " + user1.length() + " entries");
    }

    // MODIFIES: this
    // EFFECTS: loads a new frame for adding entries
    private void setNewEntry() {
        newEntryFrame = new JFrame();

        newEntryFrame.setSize(WIDTH, HEIGHT);
        newEntryFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        newEntryFrame.setUndecorated(false);
        newEntryFrame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                printLog(EventLog.getInstance());
                System.exit(0);
            }
        });

        addNewEntryPanel();
        addNewEntryButton();


        newEntryFrame.setVisible(true);
        newEntryFrame.add(newEntryPanel);
    }

    // MODIFIES: this
    // EFFECTS: loads a new panel for adding entries
    public void addNewEntryPanel() {
        newEntryPanel = new JPanel();
        newEntryPanel.setLayout(null);
        //Hours
        hours = new JLabel("Hours Asleep");
        hours.setBounds(10, 20, 80, 25);
        userHours = new JTextField(20);
        userHours.setBounds(100, 20, 165, 25);
        newEntryPanel.add(hours);
        newEntryPanel.add(userHours);

        //Date
        date = new JLabel("Date Asleep");
        date.setBounds(10, 50, 80, 25);
        userDate = new JTextField(20);
        userDate.setBounds(100, 50, 165, 25);
        newEntryPanel.add(date);
        newEntryPanel.add(userDate);

        //Quality
        quality = new JLabel("Quality of Sleep");
        quality.setBounds(10, 80, 80, 25);
        userQuality = new JTextField(20);
        userQuality.setBounds(100, 80, 165, 25);
        newEntryPanel.add(quality);
        newEntryPanel.add(userQuality);
    }

    // MODIFIES: this
    // EFFECTS: adds a new button for when an entry is done
    public void addNewEntryButton() {
        //Success Button
        enter = new JButton("Enter");
        enter.setBounds(10, 160, 80, 25);
        enter.addActionListener(this);
        newEntryPanel.add(enter);

        entered = new JLabel("");
        entered.setBounds(10, 200, 300, 25);
        newEntryPanel.add(entered);
    }

    // MODIFIES: this
    // EFFECTS: loads a new frame for edit entries
    private void setEditEntry() {
        newEditFrame = new JFrame();

        newEditFrame.setSize(WIDTH, HEIGHT);
        newEditFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        newEditFrame.setUndecorated(false);
        newEditFrame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                printLog(EventLog.getInstance());
                System.exit(0);
            }
        });


        addEditPanel();
        addEditButton();


        newEditFrame.setVisible(true);
        newEditFrame.add(newEditPanel);
    }
    // MODIFIES: this
    // EFFECTS: loads a new panel for edit entries

    public void addEditPanel() {
        newEditPanel = new JPanel();
        newEditPanel.setLayout(null);
        //Hours
        editHours = new JLabel("New Hours Asleep");
        editHours.setBounds(10, 20, 80, 25);
        editUserHours = new JTextField(20);
        editUserHours.setBounds(100, 20, 165, 25);
        newEditPanel.add(editHours);
        newEditPanel.add(editUserHours);

        //Date
        editQuality = new JLabel("New Quality");
        editQuality.setBounds(10, 50, 80, 25);
        editUserQuality = new JTextField(20);
        editUserQuality.setBounds(100, 50, 165, 25);
        newEditPanel.add(editQuality);
        newEditPanel.add(editUserQuality);
    }

    // MODIFIES: this
    // EFFECTS: adds a button for editing entries
    public void addEditButton() {
        //Success Button
        confirm = new JButton("confirm");
        confirm.setBounds(10, 160, 80, 25);
        confirm.addActionListener(this);
        newEditPanel.add(confirm);

        confirmed = new JLabel("");
        confirmed.setBounds(10, 200, 300, 25);
        newEditPanel.add(confirmed);
    }

    // MODIFIES: this
    // EFFECTS: loads a new frame for printing entries
    private void printConsole() {
        printFrame = new JFrame();
        printFrame.setSize(WIDTH, HEIGHT);
        printFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        printFrame.setUndecorated(false);


        printPanel = new JPanel();

        printed = new JLabel("You have entered " + user1.length() + " entries");

        DefaultListModel<Entry> modelEntries = new DefaultListModel<>();
        JList<Entry> listEntries = new JList<>();
        List<Entry> entries = user1.getEntries();
        for (Entry e : entries) {
            modelEntries.addElement(e);
        }
        listEntries.setModel(modelEntries);
        printPanel.add(listEntries);

        printPanel.add(printed);

        printFrame.setVisible(true);
        printFrame.add(printPanel);


    }
    // MODIFIES: this
    // EFFECTS: loads a new frame for printing photo

    private void loadPicture() {
        pictureFrame = new JFrame();
        pictureFrame.setSize(WIDTH, HEIGHT);
        pictureFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pictureFrame.setUndecorated(false);
        pictureFrame.setVisible(true);

        picturePanel = new JPanel();

        image = new ImageIcon(getClass().getResource("bearImage.png"));
        pictured = new JLabel(image);
        pictureFrame.add(pictured);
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

    // MODIFIES: this
    // EFFECTS: method for logging and printing the log into console
    private void printLog(EventLog el) {
        for (Event e : el) {
            System.out.print(e.toString());
        }
    }

}
