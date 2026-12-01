package com.assessment.api.tests;

import com.assessment.api.base.BaseApiTest;
import com.assessment.api.data.BooksDataProvider;
import com.assessment.api.models.Book;
import org.testng.annotations.Test;

import java.util.List;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.lessThan;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;

/**
 * Covers all 5 Books endpoints.
 * Required by the assessment: 2 happy paths (GET all, POST) + 1 negative (GET non-existing id).
 * Additional coverage: PUT and DELETE, to validate the simulated update/delete behaviour.
 */
public class BooksTest extends BaseApiTest {

    private static final int OK = 200;
    private static final int NOT_FOUND = 404;
    private static final String BOOK_SCHEMA = "schemas/book-schema.json";
    private static final String BOOKS_LIST_SCHEMA = "schemas/books-list-schema.json";

    // ---------- Required: happy paths ----------

    @Test(priority = 1, description = "Happy path: GET /api/v1/Books returns a non-empty, valid list of books")
    public void shouldReturnAllBooks() {
        List<Book> books = booksService.getAllBooks()
                .then()
                .statusCode(OK)
                .time(lessThan(maxResponseTimeMs))
                .body(matchesJsonSchemaInClasspath(BOOKS_LIST_SCHEMA))
                .extract()
                .jsonPath()
                .getList("", Book.class);

        assertFalse(books.isEmpty(), "Books list should not be empty");
    }

    @Test(priority = 2, description = "Happy path: POST /api/v1/Books returns the created book with the sent data",
          dataProvider = "newBooks", dataProviderClass = BooksDataProvider.class)
    public void shouldCreateBook(Book newBook) {
        Book createdBook = booksService.createBook(newBook)
                .then()
                .statusCode(OK)
                .time(lessThan(maxResponseTimeMs))
                .body(matchesJsonSchemaInClasspath(BOOK_SCHEMA))
                .extract()
                .as(Book.class);

        assertBookMatches(createdBook, newBook);
    }

    // ---------- Required: negative ----------

    @Test(priority = 3, description = "Negative: GET /api/v1/Books/{id} with a non-existing id returns 404 Not Found",
          dataProvider = "nonExistingBookIds", dataProviderClass = BooksDataProvider.class)
    public void shouldReturnNotFoundForNonExistingBook(int bookId) {
        booksService.getBookById(bookId)
                .then()
                .statusCode(NOT_FOUND)
                .time(lessThan(maxResponseTimeMs))
                .body("status", equalTo(NOT_FOUND))
                .body("title", equalTo("Not Found"));
    }

    // ---------- Additional coverage ----------

    @Test(priority = 4, description = "Additional: PUT /api/v1/Books/{id} returns the updated book with the sent data",
          dataProvider = "updatedBooks", dataProviderClass = BooksDataProvider.class)
    public void shouldUpdateBook(Book updatedBook) {
        Book responseBook = booksService.updateBook(updatedBook.getId(), updatedBook)
                .then()
                .statusCode(OK)
                .time(lessThan(maxResponseTimeMs))
                .body(matchesJsonSchemaInClasspath(BOOK_SCHEMA))
                .extract()
                .as(Book.class);

        assertBookMatches(responseBook, updatedBook);
    }

    @Test(priority = 5, description = "Additional: DELETE /api/v1/Books/{id} for an existing book returns 200 OK",
          dataProvider = "existingBookIds", dataProviderClass = BooksDataProvider.class)
    public void shouldDeleteBook(int bookId) {
        booksService.deleteBook(bookId)
                .then()
                .statusCode(OK)
                .time(lessThan(maxResponseTimeMs));
    }

    /** Shared field-by-field check used by POST and PUT (avoids duplicated assertions). */
    private void assertBookMatches(Book actual, Book expected) {
        assertEquals(actual.getId(), expected.getId(), "id");
        assertEquals(actual.getTitle(), expected.getTitle(), "title");
        assertEquals(actual.getDescription(), expected.getDescription(), "description");
        assertEquals(actual.getPageCount(), expected.getPageCount(), "pageCount");
        assertEquals(actual.getExcerpt(), expected.getExcerpt(), "excerpt");
        // Compare the date part only: the server may normalise time/zone formatting.
        assertEquals(actual.getPublishDate().substring(0, 10),
                expected.getPublishDate().substring(0, 10), "publishDate");
    }
}
