package br.com.unipds.domain;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Ebook {

    private final String title;
    private final String author;
    private final FormatEbook format;
    private final Path outputFile;
    private final List<Chapter> chapters;

    private Ebook(Builder builder) {
        this.title = builder.title;
        this.author = builder.author;
        this.format = builder.format;
        this.outputFile = builder.outputFile;
        this.chapters = Collections.unmodifiableList(new ArrayList<>(builder.chapters));
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public FormatEbook getFormat() {
        return format;
    }

    public Path getOutputFile() {
        return outputFile;
    }

    public List<Chapter> getChapters() {
        return Collections.unmodifiableList(chapters);
    }

    public static class Builder {
        private String title;
        private String author;
        private FormatEbook format;
        private Path outputFile;
        private final List<Chapter> chapters = new ArrayList<>();

        public Builder withFormat(FormatEbook format) {
            this.format = format;
            return this;
        }

        public Builder withOutputFile(Path outputFile) {
            this.outputFile = outputFile;
            return this;
        }

        public Builder withMetadata(String title, String author) {
            this.title = title;
            this.author = author;
            return this;
        }

        public Builder addChapter(Chapter chapter) {
            this.chapters.add(chapter);
            return this;
        }

        public Ebook build() {
            if(format == null || outputFile == null) {
                throw new IllegalStateException("Formato e Arquivo de Saída são obrigatórios para construir o Ebook.");
            }
            return new Ebook(this);
        }
    }
}
