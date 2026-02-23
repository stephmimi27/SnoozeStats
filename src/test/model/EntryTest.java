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

class EntryTest {
    Entry e1;
    Entry e2;
    Entry e3;


    @BeforeEach
    void runBefore() {
        e1 = new Entry(0, "", 0);
        e2 = new Entry(0, "", 0);
        e3 = new Entry(0, "", 0);
    }

    @Test
    void testConstructor() {
        assertEquals(e1.getHoursAsleep(), 0);
        assertEquals(e1.getDateAsleep(), "");
        assertEquals(e1.getQuality(), 0);
    }

    @Test
    void testAddHours() {
        e1.addHours(10);
        assertEquals(e1.getHoursAsleep(), 10);
        assertEquals(e2.addHours(24), 24);
        e3.addHours(0);
        assertEquals(e3.getHoursAsleep(), 0);
    }

    @Test
    void testAddDate() {
        e1.addDate("Friday, October 17th");
        assertEquals(e1.getDateAsleep(), "Friday, October 17th");
    }

    @Test
    void testAddQuality() {
        e1.addQuality(5);
        assertEquals(e1.getQuality(), 5);
    }

    @Test
    void testChangeEntryHours() {
        e1.addHours(10);
        e1.changeEntryHours(20);
        assertEquals(e1.getHoursAsleep(), 20);
    }

    @Test
    void testChangeEntryQuality() {
        e1.addQuality(3);
        e1.changeEntryQuality(4);
        assertEquals(e1.getQuality(), 4);
    }

    @Test
    void testToString() {
        e1.addHours(10);
        e1.addDate("01/01/01");
        e1.addQuality(10);
        assertEquals(e1.toString(), "10.0 hours asleep on 01/01/01 at quality 10.0");
    }
}