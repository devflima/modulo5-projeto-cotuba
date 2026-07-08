package br.com.unipds.service;

import br.com.unipds.domain.Ebook;
import br.com.unipds.domain.FormatEbook;
import jakarta.enterprise.context.ApplicationScoped;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@ApplicationScoped
@GeneratedFormat(FormatEbook.HTML)
public class HtmlSiteBookGenerator implements BookGenerator {
    @Override
    public void generate(Ebook ebook) {
        Path destinationDirectory = ebook.getOutputFile();

        try {
            if(!Files.exists(destinationDirectory)) {
                Files.createDirectories(destinationDirectory);
            }

            StringBuilder htmlSummary = new StringBuilder();

            for(int i = 0; i < ebook.getChapters().size(); i++) {
                var chapter = ebook.getChapters().get(i);
                String chapterFileName = "capitulo_" + (i + 1) + ".html";
                Path chapterFile = destinationDirectory.resolve(chapterFileName);

                String chapterTemplate = """
                        <html lang="pt-BR">
                        <head><meta charset="UTF-8"><title>%s</title></head>
                        <body>
                            %s
                            <hr><a href="index.html">← Voltar para o Sumário</a>
                        </body>
                        </html>
                        """.formatted(chapter.getTitle(), chapter.getContentHtml());

                Files.writeString(chapterFile, chapterTemplate);

                htmlSummary.append("<li><a href=\"%s\">%s</a></li>\n"
                        .formatted(chapterFileName, chapter.getTitle()));

                Path indexFile = destinationDirectory.resolve("index.html");
                String  indexTemplate = """
                        <html lang="pt-BR">
                        <head><meta charset="UTF-8"><title>%s</title></head>
                        <body>
                            <h1>%s</h1>
                            <h3>Autor: %s</h3>
                            <hr>
                            <h2>Sumário</h2>
                            <ul>
                                %s
                            </ul>
                        </body>
                        </html>
                        """.formatted(ebook.getTitle(), ebook.getTitle(), ebook.getAuthor(), htmlSummary.toString());

                Files.writeString(indexFile, indexTemplate);
                System.out.println("Site gerado com sucesso no diretório: " + destinationDirectory.toAbsolutePath());
            }
        } catch (IOException e) {
            throw new IllegalStateException("Erro ao gerar site HTML: " + e.getMessage(), e);
        }
    }
}
