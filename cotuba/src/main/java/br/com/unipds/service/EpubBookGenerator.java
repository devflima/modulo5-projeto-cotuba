package br.com.unipds.service;

import br.com.unipds.domain.Ebook;
import br.com.unipds.domain.FormatEbook;
import jakarta.enterprise.context.ApplicationScoped;
import nl.siegmann.epublib.domain.Author;
import nl.siegmann.epublib.domain.Book;
import nl.siegmann.epublib.domain.GuideReference;
import nl.siegmann.epublib.domain.Resource;
import nl.siegmann.epublib.epub.EpubWriter;
import nl.siegmann.epublib.service.MediatypeService;

import java.io.IOException;
import java.nio.file.Files;

@ApplicationScoped
@GeneratedFormat(FormatEbook.EPUB)
public class EpubBookGenerator implements BookGenerator {
    @Override
    public void generate(Ebook  ebook) {
        try {
            var epub = new Book();

            epub.getMetadata().addTitle(ebook.getTitle());
            epub.getMetadata().addAuthor(new Author(ebook.getAuthor()));

            boolean[] isFirstChapter = {true};

            ebook.getChapters().forEach(chapter -> {
                try {
                    String sanitizedTitle = chapter.getTitle().replaceAll("&(?![a-zA-Z0-9#]+;)", "&amp;");
                    String htmlOriginal = chapter.getContentHtml();

                    String htmlTratado = htmlOriginal.replaceAll("&(?![a-zA-Z0-9#]+;)", "&amp;");

                    String epubHtml = """
                                      <html xmlns="http://www.w3.org/1999/xhtml">
                                        <head>
                                          <title>%s</title>
                                        </head>
                                        <body>
                                          %s
                                        </body>
                                      </html>
                                    """.formatted(sanitizedTitle, htmlTratado);

                    var chapterResource = new Resource(epubHtml.getBytes(), MediatypeService.XHTML);

                    // Adiciona a seção ao ePub usando o título real extraído do Markdown
                    epub.addSection(sanitizedTitle, chapterResource);

                    if (isFirstChapter[0]) {
                        epub.getGuide().addReference(new GuideReference(chapterResource, "text", "Start Reading"));
                        isFirstChapter[0] = false;
                    }
                } catch (Exception e) {
                    throw new IllegalStateException("Erro ao renderizar capítulo no EPUB: " + chapter.getTitle(), e);
                }
            });

            var epubWriter = new EpubWriter();

            try {
                epubWriter.write(epub, Files.newOutputStream(ebook.getOutputFile()));
            } catch (IOException ex) {
                throw new IllegalStateException("Erro ao gravar o arquivo EPUB em disco: " + ebook.getOutputFile().toAbsolutePath(), ex);
            }
        } catch (Exception ex) {
            throw new IllegalStateException("Erro ao gerar EPUB: " + ebook.getOutputFile().toAbsolutePath(), ex);
        }
    }
}
