package model;

// Referenced
//              - Lab5-HelpDesk-Starter
//              - TellerApp
//              - control-and-data-flow-lecture-starters
//              - A1-HelpingHand-Starter
//              - FoodServicesCard-Starter

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class UserAccountTest {
    UserAccount ua1;
    UserAccount ua2;
    UserAccount ua3;
    Entry e1;
    Entry e2;
    Entry e3;
    Entry e4;
    Entry e5;
    Entry e6;
    Entry e7;
    Entry e8;


    @BeforeEach
    void runBefore() {

        ua1 = new UserAccount("Steph");
        ua2 = new UserAccount("Steph1");
        ua3 = new UserAccount("Steph2");

        e1 = new Entry(1, "1/2/20", 2);
        e2 = new Entry(10, "20/12/21", 3);
        e3 = new Entry(12, "21/12/21", 4);
        e4 = new Entry(13, "21/12/12", 4);
        e5 = new Entry(12, "21/22/21", 4);
        e6 = new Entry(12, "21/13/21", 4);
        e7 = new Entry(12, "21/13/23", 4);
        e8 = new Entry(12, "22/13/21", 4);

    }

    @Test
    void testConstructor() {
        assertEquals(ua1.length(), 0);
        }

    @Test
    void testAddEntry() {
        ua1.addEntry(e1);
        assertEquals(ua1.length(),1);
        ua1.addEntry(e2);
        ua1.addEntry(e3);
        ua1.addEntry(e4);
        ua1.addEntry(e6);
        ua1.addEntry(e5);
        assertEquals(ua1.length(), 6);
    }

    @Test
    void testEditEntry() {
        ua1.addEntry(e1);
        ua1.addEntry(e2);
        ua1.addEntry(e3);

        ua1.editEntry(e2, "Quality", 5);
        assertEquals(e2.getHoursAsleep(),10);
        assertEquals(e2.getQuality(),5);

        ua2.addEntry(e5);
        assertEquals(ua2.editEntry(e5,"hello",5), false);

        ua1.editEntry(e2, "Hours", 12);
        assertEquals(e2.getHoursAsleep(),12);
        assertEquals(e2.getQuality(),5);

    }

    @Test
    void testLength() {
        ua1.addEntry(e1);
        ua1.addEntry(e2);
        assertEquals(ua1.length(), 2);
        assertEquals(ua2.length(), 0);
    }

    @Test
    void testGetEntryIndex() {
        ua1.addEntry(e1);
        ua1.addEntry(e2);
        ua1.addEntry(e3);
        assertEquals(ua1.getEntryIndex("1/2/20"), 0);
        assertEquals(ua1.getEntryIndex("21/12/21"), 2);
        assertEquals(ua1.getEntryIndex("22/13/21"), -1);

    }

    @Test
    void testGetEntry() {
        ua1.addEntry(e1);
        ua1.addEntry(e2);
        ua1.addEntry(e3);
        assertEquals(ua1.getEntry(0), e1);
        assertEquals(ua1.getEntry(2), e3);


    }
}
