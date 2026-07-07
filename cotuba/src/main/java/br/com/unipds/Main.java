package br.com.unipds;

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

            BookGenerationProcessor processor = new BookGenerationProcessor();
            return processor.process(cliArguments);
        } catch (Exception e) {
            System.err.println("Erro fatal na execução: " + e.getMessage());
            return 1;
        }
    }

}