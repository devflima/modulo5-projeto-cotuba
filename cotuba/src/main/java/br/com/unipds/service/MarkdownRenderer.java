package br.com.unipds.service;

import br.com.unipds.domain.Chapter;
import br.com.unipds.domain.ChapterDTO;

public interface MarkdownRenderer {
    Chapter renderer(ChapterDTO chapter);
}
