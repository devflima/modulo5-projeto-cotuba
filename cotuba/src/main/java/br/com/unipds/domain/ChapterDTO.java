package br.com.unipds.domain;

import java.nio.file.Path;

public record ChapterDTO(Path originalFile, String contentMarkdown) {
}
