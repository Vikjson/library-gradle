package models;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class BookTest {

	//G
	@Test
	public void test2EqualBooks() {
    Book book1 = new Book(978, "Wind and Truth", "Brandon Sanderson", "9781399622028", "North Branch", 1440 );
    Book book2 = new Book(978, "Wind and Truth", "Brandon Sanderson", "9781399622028", "North Branch", 1440 );

    assertEquals(book1, book2, "Books should be identical");
	}

	//G
	@Test
	public void test2NonEqualBooks() {
        Book book1 = new Book(978, "Wind and Truth", "Brandon Sanderson", "9781399622028", "North Branch", 1440 );
        Book book3 = new Book(977, "Rhythm of War", "Brandon Sanderson", "9781399622097", "North Branch", 1408 );

        assertNotEquals(book1, book3, "Books should not be identical");
	}

}
