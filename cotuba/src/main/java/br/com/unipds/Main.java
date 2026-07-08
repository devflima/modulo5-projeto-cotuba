package br.com.unipds;

import br.com.unipds.cli.CliArgumentsDTO;
import br.com.unipds.cli.CliArgumentsParser;
import br.com.unipds.service.BookGenerationService;

public class Main {

    void main(String[] args) {
        int exitCode = executar(args);
        if (exitCode != 0) {
            System.exit(exitCode);
        }
    }

    int executar(String[] args) {
        try {
            CliArgumentsParser parser = new CliArgumentsParser();
            CliArgumentsDTO cliArguments = parser.parse(args);

            BookGenerationService service = new BookGenerationService();
            service.initGenerator(cliArguments);

            System.out.println("Ebook gerado com sucesso através do domínio!");
            return 0;
        } catch (Exception e) {
            System.err.println("Erro fatal na execução: " + e.getMessage());
            return 1;
        }
    }
}