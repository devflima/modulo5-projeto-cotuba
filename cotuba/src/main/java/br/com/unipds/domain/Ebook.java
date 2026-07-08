package br.com.unipds.domain;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Ebook {

    private String title;
    private String author;
    private FormatEbook format;
    private Path outputFile;
    private List<Chapter> chapters = new ArrayList<>();

    public Ebook(FormatEbook format, Path outputFile) {
        this.format = format;
        this.outputFile = outputFile;
    }

    public void addChapter(Chapter chapter) {
        this.chapters.add(chapter);
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public FormatEbook getFormat() {
        return format;
    }

    public void setFormat(FormatEbook format) {
        this.format = format;
    }

    public Path getOutputFile() {
        return outputFile;
    }

    public void setOutputFile(Path outputFile) {
        this.outputFile = outputFile;
    }

    public List<Chapter> getChapters() {
        return Collections.unmodifiableList(chapters);
    }
}
