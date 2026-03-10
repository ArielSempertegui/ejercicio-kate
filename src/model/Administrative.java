package model;

import java.time.LocalDate;
import java.util.List;

public class Administrative extends Worker {

    List<String> programs;

    public Administrative(String firstName, String lastName, LocalDate dateOfBirth, List<String> programs) {
        super(firstName, lastName, dateOfBirth, "administrative", Shift.MORNING);
        this.programs = programs;
    }

    @Override
    public String toString() {
        return  super.toString() + "and knows how to use the following programs: " + this.programs;
    }
}
