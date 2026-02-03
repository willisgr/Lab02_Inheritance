public class Person {
    String firstName;
    String lastName;
    String ID;
    String title;
    int birthYear;
    // constructor
    public Person(String firstName, String lastName, String ID, String title, int birthYear) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.ID = ID;
        this.title = title;
        this.birthYear = birthYear;
    }
    // getters
    public String getFirstName() {
        return firstName;
    }
    public String getLastName() {
        return lastName;
    }
    public String getID() {
        return ID;
    }
    public String getTitle() {
        return title;
    }
    public int getBirthYear() {
        return birthYear;
    }
    // setters - shouldn't be able to change YOB or ID
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    // additional methods
    /**
     * @return the person object first and last name as one string
     */
    public String fullName() {
        return this.firstName + " " + this.lastName;
    }
    /**
     * @return the person object title and the full name as one string
     */
    public String formalName() {
        return this.title + fullName();
    }
    /**
     * @return the person object age as a string calculated using an assumed year
     */
    public String getAge() {
        return String.valueOf(2026 - this.birthYear);
    }
    /**
     * @param year the year int used to calculate the age
     * @return the person age using a year parameter as a string
     */
    public String getAge(int year) {
        return String.valueOf(year - this.birthYear);
    }
    /**
     * @return the person variables as a CSV string
     */
    public String toCSV() {
        return this.firstName + ", "
                + this.lastName + ", "
                + this.ID + ", "
                + this.title + ", "
                + this.birthYear;
    }
    /**
     * @return the person variables as an XML string
     */
    public String toXML() {
        return "<person>" +
                "<firstName>" + this.firstName + "</firstName>" +
                "<lastName>" + this.lastName + "</lastName>" +
                "<ID>" + this.ID + "</ID>" +
                "<title>" + this.title + "</title>" +
                "<YOB>" + this.birthYear + "</YOB>" +
                "</person>";
    }

    /**
     * @return the person data in a JSON string
     */
    public String toJSON() {
        return "{\"firstName\": " + "\"" + this.firstName + "\", " +
                "\"lastName\": " + "\"" + this.lastName + "\", " +
                "\"ID\": " + "\"" + this.ID + "\", " +
                "\"title\": " + "\"" + this.title + "\", " +
                "\"YOB\": " + this.birthYear + "}";
    }
    @Override
    public String toString() {
        return toCSV();
    }
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        if (birthYear != person.birthYear) return false;
        if (!firstName.equals(person.firstName)) return false;
        if (!lastName.equals(person.lastName)) return false;
        if (!ID.equals(person.ID)) return false;
        return title.equals(person.title);
    }
}
