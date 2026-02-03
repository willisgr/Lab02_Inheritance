import java.util.ArrayList;

public class InheritanceDemo {
    public static void main(String[] args) {
        Worker worker1 = new Worker("Joe", "Smith", "000001", "Mr.", 1990, 21.00);
        Worker worker2 = new Worker("Jane", "Doe", "000002", "Mrs.", 1995, 22.50);
        Worker worker3 = new Worker("Grant", "Willis", "000003", "Mr.", 2004, 22.00);
        SalaryWorker worker4 = new SalaryWorker("Terry", "Davis", "000004", "Mr.", 1969, 0, 50000);
        SalaryWorker worker5 = new SalaryWorker("Jeff", "Jeffreys", "000005", "Mr", 2000, 0, 65000);
        SalaryWorker worker6 = new SalaryWorker("Emily", "Andrews", "000006", "Mrs.", 1999, 0, 70000);
        ArrayList<Worker> workers = new ArrayList<>();
        workers.add(worker1);
        workers.add(worker2);
        workers.add(worker3);
        workers.add(worker4);
        workers.add(worker5);
        workers.add(worker6);

        for (int i = 0; i < 3; i++) {
            System.out.println("Week: " + (i + 1));
            if (i == 1) {
                double hoursWorked = 50;
                for (Worker worker : workers) {
                    System.out.println(worker.getFirstName() + " " + worker.getLastName() + " | " + worker.calculateWeeklyPay(hoursWorked));
                }

            } else {
                double hoursWorked = 40;
                for (Worker worker : workers) {
                    System.out.println(worker.getFirstName() + " " + worker.getLastName() + " | " + worker.calculateWeeklyPay(hoursWorked));
                }
            }
        }
    }
}
