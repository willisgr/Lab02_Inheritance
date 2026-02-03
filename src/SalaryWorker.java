public class SalaryWorker extends Worker {
    double annualSalary;
    // constructors
    public SalaryWorker(String firstName,
                        String lastName,
                        String ID,
                        String title,
                        int birthYear,
                        double hourlyPayRate,
                        double annualSalary) {
        super(firstName, lastName, ID, title, birthYear, hourlyPayRate);
        this.annualSalary = annualSalary;
    }
    public SalaryWorker(Worker worker, double annualSalary) {
        super(worker.getFirstName(),
                worker.getLastName(),
                worker.getID(),
                worker.getTitle(),
                worker.getBirthYear(),
                worker.getHourlyPayRate());
        this.annualSalary = annualSalary;
    }
    // getters
    public double getAnnualSalary() {return this.annualSalary;}
    // setters
    public void setAnnualSalary(double newSalary) {this.annualSalary = newSalary;}
    // methods
    @Override
    public String toCSV() {
        return this.firstName + ", "
                + this.lastName + ", "
                + this.ID + ", "
                + this.title + ", "
                + this.birthYear + ", "
                + this.annualSalary;
    }
    /**
     * @return the worker variables as an XML string
     */
    @Override
    public String toXML() {
        return "<person>" +
                "<firstName>" + this.firstName + "</firstName>" +
                "<lastName>" + this.lastName + "</lastName>" +
                "<ID>" + this.ID + "</ID>" +
                "<title>" + this.title + "</title>" +
                "<YOB>" + this.birthYear + "</YOB>" +
                "<annualSalary>" + this.annualSalary + "</annualSalary>" +
                "</person>";
    }

    /**
     * @return the worker data in a JSON string
     */
    @Override
    public String toJSON() {
        return "{\"firstName\": " + "\"" + this.firstName + "\", " +
                "\"lastName\": " + "\"" + this.lastName + "\", " +
                "\"ID\": " + "\"" + this.ID + "\", " +
                "\"title\": " + "\"" + this.title + "\", " +
                "\"YOB\": " + this.birthYear + ", " +
                "\"annualSalary\": " + this.annualSalary + "}";
    }
    @Override
    public String toString() {
        return super.toString() + ", " + this.hourlyPayRate;
    }
    @Override
    public double calculateWeeklyPay(double hoursWorked) {
        return annualSalary / 52;
    }
    @Override
    public void displayWeeklyPay(double hoursWorked) {
        System.out.println("Weekly pay (1/52 of salary): " + annualSalary / 52);
    }
}
