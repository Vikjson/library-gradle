package models;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class BookCatalogTest {

    private BookCatalog bc;
    private Book book1;

    public BookCatalogTest() {
        bc = new BookCatalog();
        book1 = new Book(1,"Learning Java","","","",0);
        bc.addBook(book1);
    }

    //G
    @Test
    public void testAddABook() {
        assertEquals(1, bc.getNumberOfBooks(), "Result should be 1, there is 1 book");
    }

    //G
    @Test
    public void testFindBook() throws BookNotFoundException {
        Book bookIsFound = bc.findBook("Learning Java");
        assertEquals(book1, bookIsFound, "Should return the book that was added in the constructor");
    }

    //G
    @Test
    public void testFindBookIgnoringCase() throws BookNotFoundException {
        Book bookToUpperCase = bc.findBook("LEARNING JAVA");
        assertEquals(book1, bookToUpperCase, "Should return the same book, despite upper case");

        Book bookToLowerCase = bc.findBook("learning java") ;
        assertEquals(book1, bookToLowerCase, "Should return the same book, despite lower case");

        Book bookToMixedCase = bc.findBook("lEARniNg JaVA") ;
        assertEquals(book1, bookToMixedCase, "Should return the same book, despite mixed case");
    }

    //G
    @Test
    public void testFindBookWithExtraSpaces() throws BookNotFoundException {
        Book extraSpaces = bc.findBook("  Learning Java ");
        assertEquals(book1, extraSpaces, "Should return title without white space before and after.");
    }

    //VG
    // This test should throw BookNotFoundException in order to pass.
    @Test
    public void testFindBookThatDoesntExist()  {
       Exception ex = assertThrows(BookNotFoundException.class, () ->
           bc.findBook("Java is cool"),
           "Should throw BookNotFoundException, since book title is not in the BookCatalog");

    }

}
