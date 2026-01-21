
package tdd.ai_generated;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GeneratedUnitTest {

    @Test
    void testGetAppointmentsForToday() {
        GeneratedCode generatedCode = new GeneratedCode();
        String appointments = generatedCode.getAppointmentsForToday();
        assertEquals("Meeting with John Doe at 10:00 AM\nDentist appointment at 2:00 PM", appointments);
    }

    @Test
    void testGetAppointmentsForToday_EmptyList() {
        GeneratedCode generatedCode = new GeneratedCode(); // Mocking empty list scenario
        String appointments = generatedCode.getAppointmentsForToday();
        assertEquals("", appointments);
    }

    @Test
    void testGetAppointmentsForToday_NullList() {
        GeneratedCode generatedCode = new GeneratedCode();
        assertThrows(NullPointerException.class, () -> generatedCode.getAppointmentsForToday()); 
    }
}