package br.com.unipds.cli;

import jakarta.enterprise.context.ApplicationScoped;
import org.apache.commons.cli.*;

@ApplicationScoped
public class CliArgumentsParser {

    public CliArgumentsDTO parse(String[] args) {
        Options options = new Options();
        options.addOption(new Option("d", "dir", true, "Diretório que contém os arquivos md. Default: diretório atual."));
        options.addOption(new Option("f", "format", true, "Formato de saída do ebook. Pode ser: pdf ou epub. Default: pdf"));
        options.addOption(new Option("o", "output", true, "Arquivo de saída do ebook. Default: book.{formato}."));
        options.addOption(new Option("v", "verbose", false, "Habilita modo verboso."));

        CommandLineParser cmdParser = new DefaultParser();
        HelpFormatter ajuda = new HelpFormatter();

        try {
            CommandLine cmd = cmdParser.parse(options, args);
            return new CliArgumentsDTO(
                    cmd.getOptionValue("dir"),
                    cmd.getOptionValue("format"),
                    cmd.getOptionValue("output"),
                    cmd.hasOption("verbose")
            );
        } catch (ParseException e) {
            System.err.println(e.getMessage());
            ajuda.printHelp("cotuba", options);
            throw new IllegalArgumentException(e);
        }
    }

}
