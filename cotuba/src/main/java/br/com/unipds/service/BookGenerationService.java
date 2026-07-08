package br.com.unipds.service;

import br.com.unipds.cli.CliArgumentsDTO;
import br.com.unipds.domain.Ebook;
import br.com.unipds.domain.FormatEbook;
import br.com.unipds.repository.ChapterRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.nio.file.Path;
import java.nio.file.Paths;

@ApplicationScoped
public class BookGenerationService {

    private final ChapterRepository repository;
    private final MetadataLoader metadataLoader;
    private final MarkdownRenderer renderer;
    private final BookGenerator pdfGenerator;
    private final BookGenerator epubGenerator;

    @Deprecated
    protected BookGenerationService() {
        this.repository = null;
        this.metadataLoader = null;
        this.renderer = null;
        this.pdfGenerator = null;
        this.epubGenerator = null;
    }

    @Inject
    public BookGenerationService(
            ChapterRepository repository,
            MetadataLoader metadataLoader,
            MarkdownRenderer renderer,
            @Named("pdf") BookGenerator pdfGenerator,
            @Named("epub") BookGenerator epubGenerator) {
        this.repository = repository;
        this.metadataLoader = metadataLoader;
        this.renderer = renderer;
        this.pdfGenerator = pdfGenerator;
        this.epubGenerator = epubGenerator;
    }

    public void initGenerator(CliArgumentsDTO args) {
        Path diretorioDosMD = args.getDir() != null
                ? Paths.get(args.getDir())
                : Paths.get("");

        FormatEbook format = FormatEbook.getString(args.getFormat());

        Path outputFile = args.getOutput() != null
                ? Paths.get(args.getOutput())
                : Paths.get("book." + format.name().toLowerCase());

        Ebook ebook = new Ebook(format, outputFile);
        metadataLoader.loader(ebook, diretorioDosMD);
        repository.findByDirectory(diretorioDosMD).forEach(chapter -> {
            renderer.renderer(chapter);
            ebook.addChapter(chapter);
        });

        if(ebook.getFormat() == FormatEbook.PDF) {
            pdfGenerator.generate(ebook);
        } else if(ebook.getFormat() == FormatEbook.EPUB) {
            epubGenerator.generate(ebook);
        }

    }

}
