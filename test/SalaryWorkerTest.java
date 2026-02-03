import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SalaryWorkerTest {

    SalaryWorker p1;

    @BeforeEach
    void setUp() {
        p1 = new SalaryWorker("Grant", "Willis", "000001", "Mr.", 2004, 0, 52000);
    }
    @Test
    void testWorker() {
        assertEquals("Grant", p1.firstName);
        assertEquals("Willis", p1.lastName);
        assertEquals("000001", p1.ID);
        assertEquals("Mr.", p1.title);
        assertEquals(2004, p1.birthYear);
        assertEquals(52000, p1.annualSalary);
    }
    @Test
    void setFirstName() {
        p1.setFirstName("Steve");
        assertEquals("Steve", p1.firstName);
    }

    @Test
    void setLastName() {
        p1.setLastName("Smith");
        assertEquals("Smith", p1.lastName);
    }

    @Test
    void setTitle() {
        p1.setTitle("Dr.");
        assertEquals("Dr.", p1.title);
    }

    @Test
    void fullName() {
        assertEquals("Grant Willis", p1.fullName());
    }

    @Test
    void formalName() {
        assertEquals("Mr.Grant Willis", p1.formalName());
    }

    @Test
    void getAge() {
        assertEquals("22", p1.getAge());
    }

    @Test
    void testGetAge() {
        assertEquals("21", p1.getAge(2025));
    }
    @Test
    void setAnnualSalary() {
        p1.setAnnualSalary(65000);
        assertEquals(65000, p1.annualSalary);
    }

    @Test
    void calculateWeeklyPay() {
        assertEquals(1000, p1.calculateWeeklyPay(40));
    }
    @Test
    void toCSV() {
        assertEquals("Grant, Willis, 000001, Mr., 2004, 52000.0", p1.toCSV());
    }

    @Test
    void toXML() {
        assertEquals("<person><firstName>Grant</firstName><lastName>Willis</lastName><ID>000001</ID><title>Mr.</title><YOB>2004</YOB><annualSalary>52000.0</annualSalary></person>", p1.toXML());
    }

    @Test
    void toJSON() {
        assertEquals("{\"firstName\": \"Grant\", \"lastName\": \"Willis\", \"ID\": \"000001\", \"title\": \"Mr.\", \"YOB\": 2004, \"annualSalary\": 52000.0}", p1.toJSON());
    }
}