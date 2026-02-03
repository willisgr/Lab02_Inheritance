public class Worker extends Person {
    double hourlyPayRate;
    // constructors
    public Worker(String firstName,
            String lastName,
            String ID,
            String title,
            int birthYear,
            double hourlyPayRate) {
        super(firstName, lastName, ID, title, birthYear);
        this.hourlyPayRate = hourlyPayRate;
    }
    public Worker(Person person, int hourlyPayRate) {
        super(person.getFirstName(),
                person.getLastName(),
                person.getID(),
                person.getTitle(),
                person.getBirthYear());
        this.hourlyPayRate = hourlyPayRate;
    }
    // getters
    public double getHourlyPayRate() {
        return this.hourlyPayRate;
    }
    // setters
    public void setHourlyPayRate(double newPayRate) {
        this.hourlyPayRate = newPayRate;
    }
    // methods
    /**
     *
     * @param hoursWorked double used to calculate weekly pay with worker's hourly pay rate
     * @return the weekly pay as a double using the hours worked and worker pay rate
     */
    double calculateWeeklyPay(double hoursWorked) {
        if (hoursWorked <= 40) {
            return hoursWorked * hourlyPayRate;
        }
        double overtime = (hoursWorked - 40) * (hourlyPayRate * 1.5);
        return hourlyPayRate * 40 + overtime;
    }

    /**
     *
     * @param hoursWorked double used to calculate and display weely pay using worker's pay rate.
     */
    void displayWeeklyPay(double hoursWorked) {
        if (hoursWorked <= 40) {
            System.out.println("Hours worked: " + hoursWorked + "\nTotal earned: " + (hoursWorked * hourlyPayRate));
        } else {
            double base = hoursWorked * 40;
            double overtime = (hoursWorked - 40) * (hourlyPayRate * 1.5);
            System.out.println("Base pay: " + 40 * hourlyPayRate + "\nOvertime Pay: " + overtime + "\nTotal: " + base + overtime);
        }
    }
    /**
     * @return the worker variables as a CSV string
     */
    @Override
    public String toCSV() {
        return this.firstName + ", "
                + this.lastName + ", "
                + this.ID + ", "
                + this.title + ", "
                + this.birthYear + ", "
                + this.hourlyPayRate;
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
                "<payRate>" + this.hourlyPayRate + "</payRate>" +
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
                "\"payRate\": " + this.hourlyPayRate + "}";
    }
    @Override
    public String toString() {
        return super.toString() + ", " + this.hourlyPayRate;
    }
}
