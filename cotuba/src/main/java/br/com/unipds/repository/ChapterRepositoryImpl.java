package br.com.unipds.repository;

import br.com.unipds.domain.ChapterDTO;
import jakarta.enterprise.context.ApplicationScoped;

import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.PathMatcher;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

@ApplicationScoped
public class ChapterRepositoryImpl implements ChapterRepository {

    @Override
    public List<ChapterDTO> findByDirectory(Path diretorioDosMD) {
        PathMatcher matcher = FileSystems.getDefault().getPathMatcher("glob:**/*.md");
        List<ChapterDTO> chapters = new ArrayList<>();

        try(Stream<Path> streamMDs = Files.list(diretorioDosMD)){
            List<Path> arquivosMD = streamMDs.filter(matcher::matches).sorted().toList();

            if(arquivosMD.isEmpty()) {
                throw new IllegalArgumentException("Não foram encotrados capítulos (.md) no diretório: " + diretorioDosMD.toAbsolutePath());
            }

            for(Path arquivo : arquivosMD) {
                String content = Files.readString(arquivo);
                chapters.add(new ChapterDTO(arquivo, content));
            }

            return chapters;
        } catch (IOException ex) {
            throw new IllegalArgumentException("Erro ao carregar capítulos do diretório: " + diretorioDosMD.toAbsolutePath(), ex);
        }
    }

}
