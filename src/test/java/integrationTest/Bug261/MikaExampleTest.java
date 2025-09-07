package integrationTest.Bug261;

import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;
import com.opencsv.exceptions.CsvValidationException;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.StringReader;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MikaExampleTest {
    @Test
    void test_whenValueIsMonoLine_andOnlyOneChar() throws CsvValidationException, IOException {
        final String csv = "a\r\nx\n";

        final CSVReader reader = new CSVReaderBuilder(new StringReader((csv)))
                .withKeepCarriageReturn(true)
                .build();
        final String firstCell = reader.readNext()[0];
        assertEquals("a", firstCell);
    }

    @Test
    void test_whenValueIsMonoLine_andOnlyOneCharAndDifferentNewline() throws CsvValidationException, IOException {
        final String csv = "\"a\"\r\nx\r\n";

        final CSVReader reader = new CSVReaderBuilder(new StringReader((csv)))
                .withKeepCarriageReturn(true)
                .build();
        final String firstCell = reader.readNext()[0];
        assertEquals("a", firstCell);
    }


    @Test
    void test_whenValueIsMonoLine_andMoreThanOneChar() throws CsvValidationException, IOException {
        final String csv = "ab\r\nx\n";

        final CSVReader reader = new CSVReaderBuilder(new StringReader((csv)))
                .withKeepCarriageReturn(true)
                .build();
        final String firstCell = reader.readNext()[0];
        assertEquals("ab", firstCell); // Fails because the value is "ab""
    }

    @Test
    void test_whenValueIsMultiLine_andTwoChars() throws CsvValidationException, IOException {
        final String csv = "a\rbc\r\nx";

        final CSVReader reader = new CSVReaderBuilder(new StringReader((csv)))
                .withKeepCarriageReturn(true)
                .build();
        final String firstCell = reader.readNext()[0];

        assertEquals("a\rbc", firstCell);
    }

    @Test
    void test_whenValueIsMultiLine_andMoreThanTwoChars() throws CsvValidationException, IOException {
        final String csv = "a\rbcd\r\nx";

        final CSVReader reader = new CSVReaderBuilder(new StringReader((csv)))
                .withKeepCarriageReturn(true)
                .build();
        final String firstCell = reader.readNext()[0];
        assertEquals("a\rbcd", firstCell); // Fails because the value is "a\r\nbcd""
    }
}
