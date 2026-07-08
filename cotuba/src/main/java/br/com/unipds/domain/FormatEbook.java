package br.com.unipds.domain;

public enum FormatEbook {
    PDF, EPUB, HTML;

    public static FormatEbook getString(String format) {
        if(format == null) return PDF;

        try {
            return FormatEbook.valueOf(format.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Formato do ebook inválido: " + format);
        }
    }
}
