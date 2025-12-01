
package tdd.ai_generated;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GeneratedUnitTest {

    @Test
    void testGetAppointmentsForToday() {
        GeneratedCode generatedCode = new GeneratedCode();
        String appointments = generatedCode.getAppointmentsForToday();
        assertEquals("Meeting with John\nDoctor's appointment", appointments);
    }
}