package persistence;

import model.Entry;

// Referenced
//              - JsonSerializationDemo

import static org.junit.jupiter.api.Assertions.assertEquals;

public class JsonTest {
    protected void checkEntry(String date, Entry entry) {
        assertEquals(date, entry.getDateAsleep());
    }
}