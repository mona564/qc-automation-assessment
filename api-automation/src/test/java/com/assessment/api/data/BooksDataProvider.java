package com.assessment.api.data;

import org.testng.annotations.DataProvider;

import java.util.List;

/** TestNG data providers for the Books tests. Add a JSON row = add a test run. */
public final class BooksDataProvider {

    private BooksDataProvider() {
    }

    @DataProvider(name = "newBooks")
    public static Object[][] newBooks() {
        return toRows(BookDataFactory.newBooks());
    }

    @DataProvider(name = "updatedBooks")
    public static Object[][] updatedBooks() {
        return toRows(BookDataFactory.updatedBooks());
    }

    @DataProvider(name = "existingBookIds")
    public static Object[][] existingBookIds() {
        return toRows(BookDataFactory.existingBookIds());
    }

    @DataProvider(name = "nonExistingBookIds")
    public static Object[][] nonExistingBookIds() {
        return toRows(BookDataFactory.nonExistingBookIds());
    }

    private static Object[][] toRows(List<?> items) {
        Object[][] rows = new Object[items.size()][1];
        for (int i = 0; i < items.size(); i++) {
            rows[i][0] = items.get(i);
        }
        return rows;
    }
}
