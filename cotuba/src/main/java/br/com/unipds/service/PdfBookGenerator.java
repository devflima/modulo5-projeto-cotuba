package br.com.unipds.service;

import br.com.unipds.domain.Ebook;
import br.com.unipds.domain.FormatEbook;
import com.itextpdf.html2pdf.HtmlConverter;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfOutline;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.kernel.pdf.navigation.PdfExplicitDestination;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.AreaBreak;
import com.itextpdf.layout.element.IBlockElement;
import com.itextpdf.layout.element.IElement;
import com.itextpdf.layout.properties.AreaBreakType;
import jakarta.enterprise.context.ApplicationScoped;

import java.nio.file.Files;
import java.util.List;

@ApplicationScoped
@GeneratedFormat(FormatEbook.PDF)
public class PdfBookGenerator implements BookGenerator {

    @Override
    public void generate(Ebook ebook) {
        try (var writer = new PdfWriter(Files.newOutputStream(ebook.getOutputFile()));
             var pdf = new PdfDocument(writer);
             var pdfDocument = new Document(pdf)) {

            pdf.getDocumentInfo().setTitle(ebook.getTitle());
            pdf.getDocumentInfo().setAuthor(ebook.getAuthor());

            ebook.getChapters().forEach(chapter -> {
                try {
                    List<IElement> convertToElements = HtmlConverter.convertToElements(chapter.getContentHtml());

                    if(pdf.getNumberOfPages() == 0) {
                        pdf.addNewPage();
                    }

                    PdfOutline rootOutline = pdf.getOutlines(false);

                    if(rootOutline == null) {
                        pdf.initializeOutlines();
                        rootOutline = pdf.getOutlines(false);
                    }

                    PdfOutline chapterOutline = rootOutline.addOutline(chapter.getTitle());
                    chapterOutline.addDestination(PdfExplicitDestination.createFit(pdf.getLastPage()));

                    for(IElement element : convertToElements) {
                        pdfDocument.add((IBlockElement)  element);
                    }

                    pdfDocument.add(new AreaBreak(AreaBreakType.NEXT_PAGE));

                } catch (Exception ex) {
                    throw new IllegalStateException("Erro ao renderizar capítulo no PDF: " + chapter.getTitle(), ex);
                }
            });

        } catch (Exception ex) {
            throw new IllegalStateException("Erro ao gerar PDF: " + ebook.getOutputFile().toAbsolutePath(), ex);
        }
    }
}
