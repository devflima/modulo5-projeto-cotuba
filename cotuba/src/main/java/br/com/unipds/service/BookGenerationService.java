package br.com.unipds.service;

import br.com.unipds.cli.CliArgumentsDTO;
import br.com.unipds.domain.Ebook;
import br.com.unipds.domain.FormatEbook;
import br.com.unipds.repository.ChapterRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Any;
import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.nio.file.Path;
import java.nio.file.Paths;

@ApplicationScoped
public class BookGenerationService {

    private final ChapterRepository repository;
    private final MetadataLoader metadataLoader;
    private final MarkdownRenderer renderer;
    private final Instance<BookGenerator> generators;

    @Deprecated
    protected BookGenerationService() {
        this.repository = null;
        this.metadataLoader = null;
        this.renderer = null;
        this.generators = null;
    }

    @Inject
    public BookGenerationService(
            ChapterRepository repository,
            MetadataLoader metadataLoader,
            MarkdownRenderer renderer,
            @Any Instance<BookGenerator> generators) {
        this.repository = repository;
        this.metadataLoader = metadataLoader;
        this.renderer = renderer;
        this.generators = generators;
    }

    public void initGenerator(CliArgumentsDTO args) {
        Path diretorioDosMD = args.getDir() != null
                ? Paths.get(args.getDir())
                : Paths.get("");

        FormatEbook format = FormatEbook.getString(args.getFormat());

        Path outputFile;
        String extension = format.name().toLowerCase();

        if (args.getOutput() != null) {
            String outputStr = args.getOutput();
            if (!outputStr.endsWith("." + extension) && !format.equals(FormatEbook.HTML)) {
                outputStr += "." + extension;
            }
            outputFile = Paths.get(outputStr);
        } else {
            outputFile = Paths.get("book." + extension);
        }

        Ebook.Builder ebookBuilder = new Ebook.Builder()
                .withFormat(format)
                .withOutputFile(outputFile);

        metadataLoader.loader(ebookBuilder, diretorioDosMD);

        repository.findByDirectory(diretorioDosMD)
                .stream()
                .map(renderer::renderer)
                .forEach(ebookBuilder::addChapter);

        Ebook ebook = ebookBuilder.build();

        BookGenerator generatorSelected = this.generators
                .select(new GeneratedFormatLiteral(ebook.getFormat()))
                .get();

        generatorSelected.generate(ebook);
    }

}
