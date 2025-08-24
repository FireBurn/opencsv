package integrationTest.FAQ.utfBOMhandling;

import com.opencsv.bean.CsvToBeanBuilder;
import org.apache.commons.io.ByteOrderMark;
import org.apache.commons.io.input.BOMInputStream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.Paths;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BomHandlingTest {

    private static final String UTF_FILE_NAME = "src/test/java/integrationTest/FAQ/utfBOMhandling/job_info.csv";

    @Test
    @DisplayName("Show how to handle a utf file with a bom character.")
    public void testBomHandling() throws IOException {
        BOMInputStream b = BOMInputStream.builder()
                .setPath(Paths.get(UTF_FILE_NAME))
                .setByteOrderMarks(ByteOrderMark.UTF_8)
                .setInclude(false)
                .get();

        InputStreamReader ff = new InputStreamReader(b);

        List<Job> jobs = new CsvToBeanBuilder(ff)
                .withType(Job.class).build().parse();

        assertEquals(40, jobs.size());
    }
}
