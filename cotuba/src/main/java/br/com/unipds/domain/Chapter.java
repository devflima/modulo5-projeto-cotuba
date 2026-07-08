package br.com.unipds.domain;

import java.nio.file.Path;

public class Chapter {

    private final String title;
    private final String contentMarkdown;
    private final String contentHtml;
    private final Path originalFile;

    public Chapter(String title, String contentMarkdown, String contentHtml, Path originalFile) {
        this.title = title;
        this.contentMarkdown = contentMarkdown;
        this.contentHtml = contentHtml;
        this.originalFile = originalFile;
    }

    public String getTitle() {
        return title;
    }

    public String getContentMarkdown() {
        return contentMarkdown;
    }

    public String getContentHtml() {
        return contentHtml;
    }

    public Path getOriginalFile() {
        return originalFile;
    }

}
