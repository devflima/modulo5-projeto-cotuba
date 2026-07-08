package br.com.unipds.domain;

import java.nio.file.Path;

public class Chapter {

    private String title;
    private String contentMarkdown;
    private String contentHtml;
    private Path originalFile;

    public Chapter(Path originalFile, String contentMarkdown) {
        this.originalFile = originalFile;
        this.contentMarkdown = contentMarkdown;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContentMarkdown() {
        return contentMarkdown;
    }

    public void setContentMarkdown(String contentMarkdown) {
        this.contentMarkdown = contentMarkdown;
    }

    public String getContentHtml() {
        return contentHtml;
    }

    public void setContentHtml(String contentHtml) {
        this.contentHtml = contentHtml;
    }

    public Path getOriginalFile() {
        return originalFile;
    }

    public void setOriginalFile(Path originalFile) {
        this.originalFile = originalFile;
    }
}
