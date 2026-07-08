package br.com.unipds.service;

import br.com.unipds.cli.CliArgumentsDTO;
import br.com.unipds.domain.Ebook;
import br.com.unipds.domain.FormatEbook;
import br.com.unipds.repository.ChapterRepository;

import java.nio.file.Path;
import java.nio.file.Paths;

public class BookGenerationService {

    private final ChapterRepository repository = new ChapterRepository();
    private final MetadataLoader loader = new MetadataLoader();
    private final MarkdownRenderer renderer = new MarkdownRenderer();
    private final BookGeneratorFactory factory = new BookGeneratorFactory();

    public void initGenerator(CliArgumentsDTO args) {
        Path diretorioDosMD = args.getDir() != null
                ? Paths.get(args.getDir())
                : Paths.get("");

        FormatEbook format = FormatEbook.getString(args.getFormat());

        Path outputFile = args.getOutput() != null
                ? Paths.get(args.getOutput())
                : Paths.get("book." + format.name().toLowerCase());

        Ebook ebook = new Ebook(format, outputFile);
        loader.loader(ebook, diretorioDosMD);
        repository.findByDirectory(diretorioDosMD).forEach(chapter -> {
            renderer.renderer(chapter);
            ebook.addChapter(chapter);
        });

        BookGenerator generator = factory.create(ebook.getFormat().name());

        generator.generate(ebook);

    }

}
