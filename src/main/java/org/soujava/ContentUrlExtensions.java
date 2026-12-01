package org.soujava;

import io.quarkiverse.roq.frontmatter.runtime.model.Site;
import io.quarkus.qute.TemplateExtension;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Qute template extensions for rewriting root-relative URLs inside rendered page HTML
 * so content links, images, and srcset attributes work under any configured HTTP root path.
 */
@TemplateExtension
public final class ContentUrlExtensions {

    private static final Pattern ATTR_URL_PATTERN = Pattern.compile(
            "(?i)(?<![A-Za-z0-9_-])(href|src)\\s*=\\s*([\"'])(/(?!/)[^\"']*)\\2");

    private static final Pattern SRCSET_PATTERN = Pattern.compile(
            "(?i)(?<![A-Za-z0-9_-])(srcset)\\s*=\\s*([\"'])([^\"']+)\\2");

    private ContentUrlExtensions() {
    }

    /**
     * Prefixes root-relative {@code href}, {@code src}, and {@code srcset} paths in HTML
     * with the site's configured root path when deployed under a subpath.
     */
    public static String resolveRootPaths(String html, Site site) {
        if (html == null || html.isEmpty() || site == null || site.url() == null || site.url().root() == null) {
            return html;
        }
        return resolveRootPaths(html, site.url().root().rootPath());
    }

    static String resolveRootPaths(String html, String rootPath) {
        if (html == null || html.isEmpty() || rootPath == null || rootPath.isEmpty() || "/".equals(rootPath)) {
            return html;
        }
        String prefix = normalizePrefix(rootPath);
        if (prefix.isEmpty()) {
            return html;
        }
        String withAttrs = rewriteAttrUrls(html, prefix);
        return rewriteSrcsetAttrs(withAttrs, prefix);
    }

    private static String normalizePrefix(String rootPath) {
        String prefix = rootPath.startsWith("/") ? rootPath : "/" + rootPath;
        while (prefix.endsWith("/")) {
            prefix = prefix.substring(0, prefix.length() - 1);
        }
        return prefix;
    }

    private static boolean needsPrefix(String path, String prefix) {
        return path.startsWith("/")
                && !path.startsWith("//")
                && !path.equals(prefix)
                && !path.startsWith(prefix + "/");
    }

    private static String rewriteAttrUrls(String html, String prefix) {
        Matcher matcher = ATTR_URL_PATTERN.matcher(html);
        StringBuilder out = new StringBuilder(html.length());
        int lastEnd = 0;
        while (matcher.find()) {
            String path = matcher.group(3);
            if (!needsPrefix(path, prefix)) {
                continue;
            }
            out.append(html, lastEnd, matcher.start(3));
            out.append(prefix).append(path);
            lastEnd = matcher.end(3);
        }
        if (lastEnd == 0) {
            return html;
        }
        out.append(html, lastEnd, html.length());
        return out.toString();
    }

    private static String rewriteSrcsetAttrs(String html, String prefix) {
        Matcher matcher = SRCSET_PATTERN.matcher(html);
        StringBuilder out = new StringBuilder(html.length());
        int lastEnd = 0;
        while (matcher.find()) {
            String value = matcher.group(3);
            String rewritten = rewriteSrcsetValue(value, prefix);
            if (rewritten.equals(value)) {
                continue;
            }
            out.append(html, lastEnd, matcher.start(3));
            out.append(rewritten);
            lastEnd = matcher.end(3);
        }
        if (lastEnd == 0) {
            return html;
        }
        out.append(html, lastEnd, html.length());
        return out.toString();
    }

    private static String rewriteSrcsetValue(String value, String prefix) {
        String[] parts = value.split(",", -1);
        StringBuilder out = new StringBuilder(value.length());
        for (int i = 0; i < parts.length; i++) {
            if (i > 0) {
                out.append(',');
            }
            String part = parts[i];
            int start = 0;
            while (start < part.length() && Character.isWhitespace(part.charAt(start))) {
                start++;
            }
            if (start > 0) {
                out.append(part, 0, start);
            }
            String trimmed = part.substring(start);
            int ws = 0;
            while (ws < trimmed.length() && !Character.isWhitespace(trimmed.charAt(ws))) {
                ws++;
            }
            String url = trimmed.substring(0, ws);
            if (needsPrefix(url, prefix)) {
                out.append(prefix);
            }
            out.append(trimmed);
        }
        return out.toString();
    }
}
