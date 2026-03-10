import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import model.Administrative;
import model.Shift;
import model.WarehouseWorker;
import model.Worker;

public class App {
    public static void main(String[] args) {

        List<Worker> totalWorkers = new ArrayList<>();
        totalWorkers.add(new WarehouseWorker("Francisco", "Martínez Gutierrez", LocalDate.of(2000, 1, 1), Shift.NIGHT, true, true));
        totalWorkers.add(new Administrative("Pedro", "Gómez Fernández", LocalDate.of(1970, 2, 17), Arrays.asList("Excel", "Word", "PowerPoint", "ContaPlus", "NominaPlus", "Teams", "Outlook", "Visual Basic")));
        totalWorkers.add(new WarehouseWorker("María", "Alfajores", LocalDate.of(1990, 11, 10), Shift.MORNING, false, true));
        totalWorkers.add(new WarehouseWorker("Pedro", "Gómez Hernández", LocalDate.of(1999, 3, 3), Shift.AFTERNOON, false, false));
        totalWorkers.add(new Administrative("Marta", "Sánchez García", LocalDate.of(1997, 7, 4), Arrays.asList("Excel", "Word", "PowerPoint", "ContaPlus", "NominaPlus", "Teams", "Outlook")));
        totalWorkers.add(new Worker("Allan", "McKenzie", LocalDate.of(1970, 9, 29), "Manager", Shift.MORNING));

        List<Administrative> allAdministrativeWorkers = new ArrayList<>();
        List<WarehouseWorker> allWarehouseWorkers = new ArrayList<>();

        System.out.println("------- ITERATING THROUGH ALL WORKERS -------");
        for(Worker w : totalWorkers) {
            if(w instanceof Administrative) {
                allAdministrativeWorkers.add((Administrative) w);
                System.out.println("The worker named " + w.getFirstName() + " " + w.getLastName() + " added to the list of " + w.getPosition() + " workers");
            } else if(w instanceof WarehouseWorker) {
                allWarehouseWorkers.add((WarehouseWorker) w);
                System.out.println("The worker named " + w.getFirstName() + " " + w.getLastName() + " added to the list of " + w.getPosition() + "s");
            } else {
                System.out.println("The worker named " + w.getFirstName() + " " + w.getLastName() + " does not belong to any work group because their position is: " + w.getPosition());
            }
        }

        System.out.println("\n------- ADMINISTRATIVE WORKERS -------");
        for(int i = 0; i < allAdministrativeWorkers.size(); i++) {
            System.out.println(allAdministrativeWorkers.get(i).toString());
        }

        System.out.println("\n------- WAREHOUSE WORKERS -------");
        Iterator<WarehouseWorker> iterator = allWarehouseWorkers.iterator();
        while(iterator.hasNext()) {
            System.out.println(iterator.next().toString());
        }
    }
}
