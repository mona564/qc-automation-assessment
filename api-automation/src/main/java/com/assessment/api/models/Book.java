package com.assessment.api.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Book resource as defined by the FakeRESTApi contract.
 * Jackson uses it to serialize request bodies and deserialize responses.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Book {

    private int id;
    private String title;
    private String description;
    private int pageCount;
    private String excerpt;
    private String publishDate;

    /** Required by Jackson. */
    public Book() {
    }

    private Book(Builder builder) {
        this.id = builder.id;
        this.title = builder.title;
        this.description = builder.description;
        this.pageCount = builder.pageCount;
        this.excerpt = builder.excerpt;
        this.publishDate = builder.publishDate;
    }

    public static Builder builder() {
        return new Builder();
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public int getPageCount() {
        return pageCount;
    }

    public String getExcerpt() {
        return excerpt;
    }

    public String getPublishDate() {
        return publishDate;
    }

    @Override
    public String toString() {
        return "Book{id=" + id + ", title='" + title + "', pageCount=" + pageCount + "}";
    }

    /** Fluent builder to create request bodies in a readable way. */
    public static final class Builder {
        private int id;
        private String title;
        private String description;
        private int pageCount;
        private String excerpt;
        private String publishDate;

        private Builder() {
        }

        public Builder id(int id) {
            this.id = id;
            return this;
        }

        public Builder title(String title) {
            this.title = title;
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public Builder pageCount(int pageCount) {
            this.pageCount = pageCount;
            return this;
        }

        public Builder excerpt(String excerpt) {
            this.excerpt = excerpt;
            return this;
        }

        public Builder publishDate(String publishDate) {
            this.publishDate = publishDate;
            return this;
        }

        public Book build() {
            return new Book(this);
        }
    }
}
