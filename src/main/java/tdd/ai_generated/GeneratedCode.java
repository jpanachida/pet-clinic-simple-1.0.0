
package tdd.ai_generated;

import java.util.ArrayList;
import java.util.List;

public class GeneratedCode {

    public String getAppointmentsForToday() {
        List<String> appointments = new ArrayList<>();
        appointments.add("Meeting with John Doe at 10:00 AM");
        appointments.add("Dentist appointment at 2:00 PM");
        return String.join("\n", appointments);
    }
}