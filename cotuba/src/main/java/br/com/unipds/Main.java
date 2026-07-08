package br.com.unipds;

import br.com.unipds.cli.CliArgumentsDTO;
import br.com.unipds.cli.CliArgumentsParser;
import br.com.unipds.service.BookGenerationService;
import jakarta.enterprise.inject.se.SeContainer;
import jakarta.enterprise.inject.se.SeContainerInitializer;

public class Main {

    void main(String[] args) {
        try (SeContainer container = SeContainerInitializer.newInstance().initialize()) {
            CliArgumentsParser parser = container.select(CliArgumentsParser.class).get();
            BookGenerationService service = container.select(BookGenerationService.class).get();

            CliArgumentsDTO cliArguments = parser.parse(args);
            service.initGenerator(cliArguments);

            System.out.println("Ebook gerado com sucesso via Inversão de Dependência (CDI)!");
            System.exit(0);
        } catch (Exception e) {
            System.err.println("Erro fatal na execução da aplicação: " + e.getMessage());
            System.exit(1);
        }
    }
}