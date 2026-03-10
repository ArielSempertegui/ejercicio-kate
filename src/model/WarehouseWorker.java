package model;

import java.time.LocalDate;

public class WarehouseWorker extends Worker {
    
    private boolean hasHandlingLicense;
    private boolean hasForkliftLicense;

    public WarehouseWorker(String firstName, String lastName, LocalDate dateOfBirth, Shift shift, boolean hasHandling, boolean hasForklift) {
        super(firstName, lastName, dateOfBirth, "warehouse worker", shift);
        this.hasHandlingLicense = hasHandling;
        this.hasForkliftLicense = hasForklift;
    }

    @Override
    public String toString() {
        return super.toString() + "has handling license = " + hasHandlingLicense + ", has forklift license = " + hasForkliftLicense;
    }
}
