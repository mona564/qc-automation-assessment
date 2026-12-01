package com.assessment.api.data;

import com.assessment.api.models.Book;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/** Reads Books test data from testdata/books-test-data.json and turns it into objects. */
public final class BookDataFactory {

    private static final String DATA_FILE = "testdata/books-test-data.json";
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private static final JsonNode ROOT = load();

    private BookDataFactory() {
    }

    private static JsonNode load() {
        try (InputStream input = BookDataFactory.class.getClassLoader().getResourceAsStream(DATA_FILE)) {
            if (input == null) {
                throw new IllegalStateException("Test data file not found: " + DATA_FILE);
            }
            return MAPPER.readTree(input);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to read test data: " + DATA_FILE, e);
        }
    }

    public static List<Book> newBooks() {
        return books("newBooks");
    }

    public static List<Book> updatedBooks() {
        return books("updatedBooks");
    }

    public static List<Integer> existingBookIds() {
        return ids("existingBookIds");
    }

    public static List<Integer> nonExistingBookIds() {
        return ids("nonExistingBookIds");
    }

    private static List<Book> books(String key) {
        List<Book> books = new ArrayList<>();
        for (JsonNode node : ROOT.path(key)) {
            books.add(Book.builder()
                    .id(node.path("id").asInt())
                    .title(node.path("title").asText())
                    .description(node.path("description").asText())
                    .pageCount(node.path("pageCount").asInt())
                    .excerpt(node.path("excerpt").asText())
                    .publishDate(node.path("publishDate").asText())
                    .build());
        }
        return books;
    }

    private static List<Integer> ids(String key) {
        List<Integer> ids = new ArrayList<>();
        ROOT.path(key).forEach(node -> ids.add(node.asInt()));
        return ids;
    }
}
