package br.com.unipds.service;

public class BookGeneratorFactory {
    public BookGenerator create(String formato) {
        if("pdf".equalsIgnoreCase(formato)){
            return new PdfBookGenerator();
        } else if ("epub".equalsIgnoreCase(formato)) {
            return new EpubBookGenerator();
        } else {
            throw new IllegalArgumentException("Formato do ebook inválido: " + formato);
        }
    }
}
