package br.com.unipds;

import java.nio.file.Path;

public interface BookGenerator {
    void generate(Path diretorioDosMD, Path arquivoDeSaida);
}
