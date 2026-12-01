package com.assessment.gui.utils;

import java.io.File;
import java.net.URISyntaxException;
import java.net.URL;

/** Resolves classpath resources to absolute paths so tests run on any machine/OS. */
public final class FileUtils {

    private FileUtils() {
    }

    public static String getAbsolutePathFromResources(String resourcePath) {
        URL url = FileUtils.class.getClassLoader().getResource(resourcePath);
        if (url == null) {
            throw new IllegalStateException("Resource not found: " + resourcePath);
        }
        try {
            return new File(url.toURI()).getAbsolutePath();
        } catch (URISyntaxException e) {
            throw new IllegalStateException("Invalid resource path: " + resourcePath, e);
        }
    }
}
