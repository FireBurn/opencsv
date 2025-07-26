package integrationTest.Bug259;

import com.opencsv.CSVParser;
import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;
import com.opencsv.RFC4180Parser;
import com.opencsv.exceptions.CsvValidationException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.StringReader;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class DoubleNewLineTest {

    @Test
    @DisplayName("Test double new line issue with the RFC4180 Parser.")
    public void doubleNewLineWithRFCParser() throws CsvValidationException, IOException {
        CSVReader reader = new CSVReaderBuilder(new StringReader("Hello\n\nWorld"))
                .withCSVParser(new RFC4180Parser())
                .build();

        String[] line = null;
        line = reader.readNext();
        assertNotNull(line);
        assertEquals(1, line.length);

        line = reader.readNext();
        assertNotNull(line);
        assertEquals(1, line.length);

        line = reader.readNext();
        assertNotNull(line);
        assertEquals(1, line.length);
    }

    @Test
    @DisplayName("Test double new line issue with the CSVParser.")
    public void doubleNewLineWithCSVParser() throws CsvValidationException, IOException {
        CSVReader reader = new CSVReaderBuilder(new StringReader("Hello\n\nWorld"))
                .withCSVParser(new CSVParser())
                .build();

        String[] line = null;
        line = reader.readNext();
        assertNotNull(line);
        assertEquals(1, line.length);

        line = reader.readNext();
        assertNotNull(line);
        assertEquals(1, line.length);

        line = reader.readNext();
        assertNotNull(line);
        assertEquals(1, line.length);
    }

}
