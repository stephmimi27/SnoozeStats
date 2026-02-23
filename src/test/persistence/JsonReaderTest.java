package persistence;

// Referenced
//              - JsonSerializationDemo

import com.sun.corba.se.spi.orbutil.threadpool.Work;
import model.Entry;
import model.UserAccount;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;import org.junit.jupiter.api.Test;

class JsonReaderTest extends JsonTest {

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            UserAccount ua = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testReaderEmptyWorkroom() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyWorkRoom.json");
        try {
            UserAccount ua = reader.read();
            assertEquals("steph", ua.getName());
            assertEquals(0, ua.length());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralWorkRoom() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralWorkRoom.json");
        try {
            UserAccount ua = reader.read();
            assertEquals("steph", ua.getName());
            List<Entry> entries = ua.getEntries();
            assertEquals(2, ua.length());
            checkEntry("01/08/22", entries.get(0));
            checkEntry("02/08/22", entries.get(1));

        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }
}