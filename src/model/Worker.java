package model;

import java.time.LocalDate;

public class Worker {
    
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private String position;
    private Shift shift;

    public Worker(String firstName, String lastName, LocalDate dateOfBirth, String position, Shift shift) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
        this.position = position;
        this.shift = shift;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public String getPosition() {
        return position;
    }

    public Shift getShift() {
        return shift;
    }

    @Override
    public String toString() {
        return this.firstName + " " + this.lastName + " was born on " + this.dateOfBirth + ", holds the position of " + this.position + ", works " + this.shift + " shift, ";
    }
}
