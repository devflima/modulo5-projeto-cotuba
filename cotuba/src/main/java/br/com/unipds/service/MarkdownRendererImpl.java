package br.com.unipds.service;

import br.com.unipds.domain.Chapter;
import jakarta.enterprise.context.ApplicationScoped;
import org.commonmark.node.AbstractVisitor;
import org.commonmark.node.Heading;
import org.commonmark.node.Node;
import org.commonmark.node.Text;
import org.commonmark.parser.Parser;
import org.commonmark.renderer.html.HtmlRenderer;

@ApplicationScoped
public class MarkdownRendererImpl implements MarkdownRenderer {

    @Override
    public void renderer(Chapter chapter) {
        Parser parser = Parser.builder().build();
        HtmlRenderer rederer = HtmlRenderer.builder().build();

        try {
            Node document = parser.parse(chapter.getContentMarkdown());

            document.accept(new AbstractVisitor() {
                @Override
                public void visit(Heading heading) {
                    if (heading.getLevel() == 1 && heading.getFirstChild() instanceof Text text) {
                        chapter.setTitle(text.getLiteral());
                    }
                }
            });

            if(chapter.getTitle() == null || chapter.getTitle().isBlank()) {
                String fileName = chapter.getOriginalFile().getFileName().toString();
                chapter.setTitle(fileName.replace(".md", ""));
            }

            String html = rederer.render(document);
            chapter.setContentHtml(html);
        } catch (Exception ex) {
            throw new IllegalStateException("Erro ao processar markdown do arquivo: " + chapter.getOriginalFile(), ex);
        }
    }

}
