package models;

import static org.junit.jupiter.api.Assertions.*;
import static utilities.GenderType.MALE;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

public class LoanTest {

	//VG
	@Test
	public void testDueDate() {
        Customer customer1 = new Customer("Mr",
                "Anders", "Andersson", "Adressgatan 12",
                "01234567", "anders@anders.se", 345, MALE);

        Book book1 = new Book(978, "Wind and Truth", "Brandon Sanderson", "9781399622028", "North Branch", 1440 );

        Loan today = new Loan(123, customer1, book1);
       LocalDate expectedDueDate = LocalDate.now().plusDays(14);

        assertEquals(expectedDueDate, today.getDueDate(), "Due date should be today's date +14 days");
   }
}