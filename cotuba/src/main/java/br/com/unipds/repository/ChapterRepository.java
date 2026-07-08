package br.com.unipds.repository;

import br.com.unipds.domain.Chapter;

import java.nio.file.Path;
import java.util.List;

public interface ChapterRepository {
    List<Chapter> findByDirectory(Path diretorioDosMD);
}
