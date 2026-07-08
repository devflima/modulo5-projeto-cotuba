package br.com.unipds.repository;

import br.com.unipds.domain.ChapterDTO;

import java.nio.file.Path;
import java.util.List;

public interface ChapterRepository {
    List<ChapterDTO> findByDirectory(Path diretorioDosMD);
}
