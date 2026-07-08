package br.com.unipds.service;

import br.com.unipds.domain.FormatEbook;
import jakarta.enterprise.util.AnnotationLiteral;

public class GeneratedFormatLiteral extends AnnotationLiteral<GeneratedFormat> implements GeneratedFormat {

    private final FormatEbook format;

    public GeneratedFormatLiteral(FormatEbook format) {
        this.format = format;
    }

    @Override
    public FormatEbook value() {
        return this.format;
    }
}
