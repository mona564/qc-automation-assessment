package com.assessment.api.services;

import com.assessment.api.config.ConfigReader;
import com.assessment.api.models.Book;
import io.restassured.response.Response;

/**
 * Service object for /api/v1/Books. One method per endpoint.
 * Tests call these methods and never build HTTP requests themselves.
 */
public class BooksService extends BaseService {

    private static final String ID_PATH = "/{id}";
    private final String booksPath = ConfigReader.getBooksPath();

    public Response getAllBooks() {
        return request().get(booksPath);
    }

    public Response getBookById(int id) {
        return request().pathParam("id", id).get(booksPath + ID_PATH);
    }

    public Response createBook(Book book) {
        return request().body(book).post(booksPath);
    }

    public Response updateBook(int id, Book book) {
        return request().pathParam("id", id).body(book).put(booksPath + ID_PATH);
    }

    public Response deleteBook(int id) {
        return request().pathParam("id", id).delete(booksPath + ID_PATH);
    }
}
