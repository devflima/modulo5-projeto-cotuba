package br.com.unipds;

import nl.siegmann.epublib.domain.Author;
import nl.siegmann.epublib.domain.Book;
import nl.siegmann.epublib.domain.GuideReference;
import nl.siegmann.epublib.domain.Resource;
import nl.siegmann.epublib.epub.EpubWriter;
import nl.siegmann.epublib.service.MediatypeService;
import org.commonmark.node.Node;
import org.commonmark.renderer.html.HtmlRenderer;

import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.PathMatcher;
import java.util.List;
import java.util.stream.Stream;

public class EpubBookGenerator implements BookGenerator {
    @Override
    public void generate(Path diretorioDosMD, Path arquivoDeSaida) {
        try {
            String nomeUsuario = System.getProperty("user.name");
            var epub = new Book();

            //TODO: definir título e autor para o livro
            epub.getMetadata().addTitle("Livro");
            epub.getMetadata().addAuthor(new Author(nomeUsuario));

            boolean[] ehPrimeiroCapitulo = {true};

            PathMatcher matcher = FileSystems.getDefault().getPathMatcher("glob:**/*.md");
            try (Stream<Path> streamMDs = Files.list(diretorioDosMD)) {
                List<Path> arquivosMD = streamMDs
                        .filter(matcher::matches)
                        .sorted()
                        .toList();

                if (arquivosMD.isEmpty()) {
                    throw new IllegalStateException("Não foram encontrados capítulos (arquivos .md) no diretório: " + diretorioDosMD.toAbsolutePath());
                }

                arquivosMD.forEach(arquivoMD -> {
                    Node document = MdBookParser.parse(arquivoMD);

                    try {
                        HtmlRenderer renderer = HtmlRenderer.builder().build();
                        String html = renderer.render(document);

                        // TODO: usar título do capítulo
                        String epubHtml = """
                                          <html xmlns="http://www.w3.org/1999/xhtml">
                                            <head>
                                              <title>Capítulo</title>
                                            </head>
                                            <body>
                                              %s
                                            </body>
                                          </html>
                                        """.formatted(html);
                        var chapter = new Resource(epubHtml.getBytes(), MediatypeService.XHTML);
                        epub.addSection("Capítulo", chapter);

                        if (ehPrimeiroCapitulo[0]) {
                            epub.getGuide().addReference(new GuideReference(chapter, "text", "Start Reading"));
                            ehPrimeiroCapitulo[0] = false;
                        }

                    } catch (Exception ex) {
                        throw new IllegalStateException("Erro ao renderizar para HTML o arquivo " + arquivoMD, ex);
                    }
                });
            } catch (IOException ex) {
                throw new IllegalStateException("Erro tentando encontrar arquivos .md em " + diretorioDosMD.toAbsolutePath(), ex);
            }

            var epubWriter = new EpubWriter();

            try {
                epubWriter.write(epub, Files.newOutputStream(arquivoDeSaida));
            } catch (IOException ex) {
                throw new IllegalStateException("Erro ao criar arquivo EPUB: " + arquivoDeSaida.toAbsolutePath(), ex);
            }

        } catch (Exception ex) {
            throw new IllegalStateException("Erro ao gerar EPUB: " + arquivoDeSaida.toAbsolutePath(), ex);
        }
    }
}
