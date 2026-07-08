package br.com.unipds.service;

import br.com.unipds.domain.Ebook;
import jakarta.enterprise.context.ApplicationScoped;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

@ApplicationScoped
public class MetadataLoaderImpl implements MetadataLoader {

    @Override
    public void loader(Ebook ebook, Path diretorioDosMD) {
        Path propertiesFile = diretorioDosMD.resolve("ebook.properties");

        String title = "Livro Sem Título";
        String author = "Autor Desconhecido";

        if(Files.exists(propertiesFile)) {
            Properties props = new Properties();
            try (InputStream is = Files.newInputStream(propertiesFile)) {
                props.load(is);
                title = props.getProperty("ebook.title", title);
                author = props.getProperty("ebook.author", author);
            } catch (IOException ex) {
                System.err.println("Aviso: Falha ao ler ebook.properties. Usando valores padrão.");
            }
        }

        ebook.setTitle(title);
        ebook.setAuthor(author);
    }

}
