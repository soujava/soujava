package org.soujava;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ContentUrlExtensionsTest {

    @Test
    void keepsRootRelativeUrlsUntouchedForRootDeployment() {
        String html = """
                <img src="/images/logo_soujava_sp.jpg" alt="SP">
                <a href="/regionais/sao-paulo">Saiba Mais</a>
                <img src="/wp-content/a.png" srcset="/wp-content/a.png 1024w, /wp-content/b.png 300w">
                """;

        assertEquals(html, ContentUrlExtensions.resolveRootPaths(html, "/"));
    }

    @Test
    void prefixesRootRelativeLinksImagesAndSrcsetUnderSubpath() {
        String input = """
                <a href="/">SouJava</a>
                <a href="/regionais/sao-paulo">São Paulo</a>
                <a href='/regionais/campinas'>Campinas</a>
                <img src="/images/logo_soujava_sp.jpg" alt="Meetup SP">
                <img src="/wp-content/a.png" srcset="/wp-content/a.png 1024w, /wp-content/b.png 300w">
                <a href="/soujava/posts">Já prefixado</a>
                <a href="https://eu.soujava.org.br/">Externo</a>
                <a href="mailto:soujavabsb@gmail.com">Email</a>
                <a href="//cdn.example.com/lib.js">Protocol Relative</a>
                <a href="#topo">Âncora</a>
                """;

        String expected = """
                <a href="/soujava/">SouJava</a>
                <a href="/soujava/regionais/sao-paulo">São Paulo</a>
                <a href='/soujava/regionais/campinas'>Campinas</a>
                <img src="/soujava/images/logo_soujava_sp.jpg" alt="Meetup SP">
                <img src="/soujava/wp-content/a.png" srcset="/soujava/wp-content/a.png 1024w, /soujava/wp-content/b.png 300w">
                <a href="/soujava/posts">Já prefixado</a>
                <a href="https://eu.soujava.org.br/">Externo</a>
                <a href="mailto:soujavabsb@gmail.com">Email</a>
                <a href="//cdn.example.com/lib.js">Protocol Relative</a>
                <a href="#topo">Âncora</a>
                """;

        assertEquals(expected, ContentUrlExtensions.resolveRootPaths(input, "/soujava/"));
    }
}
