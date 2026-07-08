package br.com.unipds.service;

import br.com.unipds.domain.Ebook;

import java.nio.file.Path;

public interface MetadataLoader {
    void loader(Ebook.Builder builder, Path diretorioDosMD);
}
