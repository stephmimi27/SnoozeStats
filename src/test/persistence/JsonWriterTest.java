package persistence;

import model.Entry;
import model.UserAccount;
import org.junit.jupiter.api.Test;

// Referenced
//              - JsonSerializationDemo

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class JsonWriterTest extends JsonTest {

    @Test
    void testWriterInvalidFile() {
        try {
            UserAccount ua = new UserAccount("steph");
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testWriterEmptyWorkroom() {
        try {
            UserAccount ua = new UserAccount("steph");
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyWorkroom.json");
            writer.open();
            writer.write(ua);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyWorkroom.json");
            ua = reader.read();
            assertEquals("steph", ua.getName());
            assertEquals(0, ua.length());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralWorkroom() {
        try {
            UserAccount ua = new UserAccount("steph");
            ua.addEntry(new Entry(12, "01/08/22", 3));
            ua.addEntry(new Entry(2, "02/08/22", 2));
            JsonWriter writer = new JsonWriter("./data/testWriterGeneralWorkroom.json");
            writer.open();
            writer.write(ua);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralWorkroom.json");
            ua = reader.read();
            assertEquals("steph", ua.getName());
            List<Entry> entries = ua.getEntries();
            assertEquals(2, entries.size());
            checkEntry("01/08/22", entries.get(0));
            checkEntry("02/08/22", entries.get(1));

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

}

