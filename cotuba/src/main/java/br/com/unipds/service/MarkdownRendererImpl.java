package br.com.unipds.service;

import br.com.unipds.domain.Chapter;
import br.com.unipds.domain.ChapterDTO;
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
    public Chapter renderer(ChapterDTO chapter) {
        Parser parser = Parser.builder().build();
        HtmlRenderer rederer = HtmlRenderer.builder().build();

        Node document = parser.parse(chapter.contentMarkdown());
        final String[] extractTitle = {null};

        document.accept(new AbstractVisitor() {
            @Override
            public void visit(Heading heading) {
                if (heading.getLevel() == 1 && heading.getFirstChild() instanceof Text text) {
                    extractTitle[0] = text.getLiteral();
                }
            }
        });

        String finalTitle = (extractTitle[0] != null && !extractTitle[0].isEmpty())
                ? extractTitle[0]
                : chapter.originalFile().getFileName().toString().replace(".md", "");

        String html = rederer.render(document);

        return new Chapter(finalTitle, chapter.contentMarkdown(), html, chapter.originalFile());
    }

}
