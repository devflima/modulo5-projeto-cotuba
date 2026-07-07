package br.com.unipds;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Comparator;

public class BookGenerationProcessor {
    public int process(CliArgumentsDTO args) {
        Path diretorioDosMD;
        String formato;
        Path arquivoDeSaida;
        boolean modoVerboso = args.isVerbose();

        try {
            // 1. Tratamento do Diretório
            String nomeDoDiretorioDosMD = args.getDir();
            if (nomeDoDiretorioDosMD != null) {
                diretorioDosMD = Paths.get(nomeDoDiretorioDosMD);
                if (!Files.isDirectory(diretorioDosMD)) {
                    throw new IllegalArgumentException(nomeDoDiretorioDosMD + " não é um diretório.");
                }
            } else {
                diretorioDosMD = Paths.get("");
            }

            // 2. Tratamento do Formato
            String nomeDoFormatoDoEbook = args.getFormat();
            formato = (nomeDoFormatoDoEbook != null) ? nomeDoFormatoDoEbook.toLowerCase() : "pdf";

            // 3. Tratamento do Arquivo de Saída
            String nomeDoArquivoDeSaidaDoEbook = args.getOutput();
            if (nomeDoArquivoDeSaidaDoEbook != null) {
                arquivoDeSaida = Paths.get(nomeDoArquivoDeSaidaDoEbook);
            } else {
                arquivoDeSaida = Paths.get("book." + formato);
            }

            if (Files.isDirectory(arquivoDeSaida)) {
                Files.walk(arquivoDeSaida).sorted(Comparator.reverseOrder())
                        .map(Path::toFile).forEach(File::delete);
            } else {
                Files.deleteIfExists(arquivoDeSaida);
            }

            // 4. Utilizando a Factory e o Strategy
            BookGeneratorFactory factory = new BookGeneratorFactory();
            BookGenerator generator = factory.create(formato);

            // Executa a geração de forma polimórfica
            generator.generate(diretorioDosMD, arquivoDeSaida);

            System.out.println("Arquivo gerado com sucesso: " + arquivoDeSaida);
            return 0;

        } catch (Exception ex) {
            System.err.println(ex.getMessage());
            if (modoVerboso) {
                System.err.println();
                ex.printStackTrace();
            }
            return 1;
        }
    }
}
