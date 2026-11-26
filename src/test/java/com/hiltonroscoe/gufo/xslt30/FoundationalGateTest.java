package com.hiltonroscoe.gufo.xslt30;

import com.hiltonroscoe.gufo.harness.Bundled;
import com.hiltonroscoe.gufo.harness.gate.CoverageSpec;
import com.hiltonroscoe.gufo.harness.gate.CqCatalog;
import com.hiltonroscoe.gufo.harness.gate.CqSpec;
import com.hiltonroscoe.gufo.harness.gate.Gate;
import com.hiltonroscoe.gufo.harness.gate.PublicationTransform;
import com.hiltonroscoe.gufo.harness.gate.ReferenceAudit;
import com.hiltonroscoe.gufo.harness.gate.SupportOntology;
import com.hiltonroscoe.gufo.harness.html.ProvisionExtractor;
import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.ResIterator;
import org.apache.jena.vocabulary.OWL;
import org.apache.jena.vocabulary.RDF;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * The spine declares no domain class.
 * The catalog {@code cq/foundational-cq.ttl} is the question list the gate runs.
 * A pinned edition in {@code references/} is re-extracted and compared with
 * {@code ontology/extracted-manifest.txt} and {@code ontology/provisions.tsv}.
 */
class FoundationalGateTest {

    private static final String NS = "https://hiltonroscoe.com/ns/gufo/xslt30#";
    private static final String MARKUP = "https://hiltonroscoe.com/ns/gufo/markup#";
    private static final String XDM = "https://hiltonroscoe.com/ns/gufo/xdm#";
    private static final String XDM_DATA = XDM + "data-model";
    private static final String XPATH31 = "https://hiltonroscoe.com/ns/gufo/xpath31#";
    private static final String XPATH31_LANG = XPATH31 + "language";
    private static final String INFOSET = "https://hiltonroscoe.com/ns/gufo/infoset#";
    private static final String INFOSET_ITEMS = INFOSET + "information-items";
    private static final String XSDDT = "https://hiltonroscoe.com/ns/gufo/xsddt#";
    private static final String XSDDT_VALUES = XSDDT + "values";
    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();
    private static final Pattern LEAF = Pattern.compile("isLeaf(?:\\s*>)?\\s+true");
    private static final Pattern LOCAL_REDECLARATION = Pattern.compile(
            "xslt30:(?:Sequence|Node|Item|Expression|DocumentNode|FunctionItem|MapItem|ArrayItem|StaticContext|DynamicContext|Focus)\\b");
    private static final ProvisionExtractor.Conformance CONFORMANCE =
            "iso".equals("w3c")
                    ? ProvisionExtractor.Conformance.ISO
                    : ProvisionExtractor.Conformance.RFC_2119;

    @Test
    void spinePassesTheGlobalGate() throws Exception {
        var spine = List.of(
                ROOT.resolve("ontology/foundational.ttl"),
                ROOT.resolve("ontology/foundational-abox.ttl"));
        var files = List.of(
                ROOT.resolve("ontology/foundational.ttl"),
                ROOT.resolve("ontology/foundational-abox.ttl"),
                ROOT.resolve("ontology/stylesheet.ttl"),
                ROOT.resolve("ontology/stylesheet-abox.ttl"),
                ROOT.resolve("ontology/alignment.ttl"));
        var recorded = new java.util.ArrayList<>(files);
        recorded.add(ROOT.resolve("ontology/citations.ttl"));
        assertEquals(0, PublicationTransform.countSpecQuotes(NS + "specQuote", recorded));
        assertEquals(0, domainClassCount(spine));

        Path markup = sibling("gufo-markup", "ontology/foundational.ttl");
        Path xdmData = sibling("gufo-xdm31", "ontology/data-model.ttl");
        Path xpathSpine = sibling("gufo-xpath31", "ontology/foundational.ttl");
        Path xpathLanguage = sibling("gufo-xpath31", "ontology/language.ttl");
        Path infosetSpine = sibling("gufo-infoset", "ontology/foundational.ttl");
        Path infosetItems = sibling("gufo-infoset", "ontology/information-items.ttl");
        Path datatypeSpine = sibling("gufo-xsd11-datatypes", "ontology/foundational.ttl");
        Path datatypeValues = sibling("gufo-xsd11-datatypes", "ontology/values.ttl");
        var support = List.of(
                new SupportOntology(Bundled.GUFO_IRI, Bundled.gufoOntology()),
                new SupportOntology(MARKUP, markup),
                new SupportOntology(XDM, xdmData),
                new SupportOntology(XDM_DATA, xdmData),
                new SupportOntology(XPATH31, xpathLanguage),
                new SupportOntology(XPATH31_LANG, xpathLanguage),
                new SupportOntology(INFOSET, infosetSpine),
                new SupportOntology(INFOSET_ITEMS, infosetItems),
                new SupportOntology(XSDDT, datatypeSpine),
                new SupportOntology(XSDDT_VALUES, datatypeValues));

        for (Path file : recorded) {
            String text = Files.readString(file, StandardCharsets.UTF_8);
            for (String iri : List.of(
                    "https://hiltonroscoe.com/ns/gufo/xml#",
                    "https://hiltonroscoe.com/ns/gufo/xml11#",
                    "https://hiltonroscoe.com/ns/gufo/xmlns#",
                    "https://hiltonroscoe.com/ns/gufo/xpath10#",
                    INFOSET,
                    INFOSET_ITEMS,
                    XSDDT,
                    XSDDT_VALUES)) {
                assertFalse(importsExact(text, iri), file + " imports " + iri);
            }
            for (String banned : List.of(
                    "rdfs:subClassOf xml1:Element",
                    "rdfs:subClassOf <https://hiltonroscoe.com/ns/gufo/xml#Element>",
                    "rdfs:subClassOf xpath:Expression",
                    "rdfs:subClassOf <https://hiltonroscoe.com/ns/gufo/xpath10#Expression>")) {
                assertFalse(text.contains(banned), file + " contains " + banned);
            }
            assertFalse(text.contains("w3id.org"), file + " uses a w3id.org IRI");
            assertFalse(text.contains("owl:sameAs"), file + " uses owl:sameAs");
            assertFalse(LOCAL_REDECLARATION.matcher(text).find(), file + " redeclares an owned class");
        }
        var editionViolations = ReferenceAudit.check(NS, recorded, support);
        assertTrue(editionViolations.isEmpty(), editionViolations.toString());

        String spineText = Files.readString(ROOT.resolve("ontology/foundational.ttl"), StandardCharsets.UTF_8);
        assertTrue(importsExact(spineText, "http://purl.org/nemo/gufo#"), spineText);
        assertTrue(importsExact(spineText, MARKUP), spineText);
        assertTrue(importsExact(spineText, XDM), spineText);
        assertTrue(importsExact(spineText, XPATH31), spineText);
        assertFalse(importsExact(spineText, INFOSET), spineText);
        assertFalse(importsExact(spineText, XSDDT), spineText);
        assertTrue(Files.isRegularFile(xpathSpine), xpathSpine.toString());

        var editions = editionFiles();
        String clauses = Files.readString(ROOT.resolve("ontology/clauses.ttl"), StandardCharsets.UTF_8);
        if (LEAF.matcher(clauses).find()) {
            assertFalse(editions.isEmpty(), "a clause leaf requires a pinned edition in references/");
        }
        String manifest = editionManifest(editions);
        assertEquals(readIfExists(ROOT.resolve("ontology/extracted-manifest.txt")), manifest,
                "ontology/extracted-manifest.txt");
        String provisions = provisionsTable(editions);
        assertEquals(readIfExists(ROOT.resolve("ontology/provisions.tsv")), provisions,
                "ontology/provisions.tsv");

        var catalog = ROOT.resolve("cq/foundational-cq.ttl");
        var cqs = CqCatalog.read(catalog);
        var ids = cqs.stream().map(CqSpec::id).toList();
        for (String id : List.of(
                "imports-gufo",
                "imports-markup",
                "imports-xdm",
                "imports-xpath31",
                "transformation-is-event",
                "transformation-has-several-documents",
                "principal-result-is-sequence",
                "select-is-xpath-expression",
                "context-item-is-xdm-node",
                "static-context-narrows-xpath",
                "module-is-element-node",
                "template-aligns-with-element",
                "pattern-aligns-with-expression",
                "compatibility-inheres-in-processor",
                "stylesheet-not-transformation",
                "pattern-not-expression",
                "function-declaration-not-function-item",
                "static-error-not-dynamic-error",
                "dynamic-context-not-static-context",
                "compatibility-not-language",
                "template-not-xml-element",
                "stylesheet-individual-not-event",
                "pattern-individual-not-expression",
                "function-individual-not-function-item")) {
            assertTrue(ids.contains(id), ids.toString());
        }
        var openWorld = cqs.stream().filter(CqSpec::openWorldNegative).map(CqSpec::id).toList();
        assertTrue(openWorld.isEmpty(), "open-world negative does not count: " + openWorld);

        var coverage = new CoverageSpec(
                ROOT.resolve("ontology/clauses.ttl"),
                ROOT.resolve("ontology/coverage.ttl"),
                null, null, null,
                ROOT.resolve("ontology/provisions.tsv"));
        var gate = new Gate(NS, files, support, List.of(Bundled.gufoShapes()), cqs, coverage);
        var result = gate.run();
        assertTrue(result.passed(), result.report());
    }

    private static boolean importsExact(String turtle, String iri) {
        String token = "owl:imports";
        int from = 0;
        while (from < turtle.length()) {
            int at = turtle.indexOf(token, from);
            if (at < 0) {
                return false;
            }
            int i = at + token.length();
            while (i < turtle.length()) {
                char c = turtle.charAt(i);
                if (c == '<') {
                    int end = turtle.indexOf('>', i);
                    if (end < 0) {
                        return false;
                    }
                    if (turtle.substring(i + 1, end).equals(iri)) {
                        return true;
                    }
                    i = end + 1;
                    continue;
                }
                if (c == ';' || c == '.') {
                    break;
                }
                i++;
            }
            from = Math.max(i, at + token.length()) + 1;
        }
        return false;
    }

    private static Path sibling(String name, String relative) {
        String configured = System.getProperty("gufo.sibling.root", "..");
        Path path = Path.of(configured).resolve(name).resolve(relative);
        if (!path.isAbsolute()) {
            path = ROOT.resolve(path);
        }
        path = path.normalize();
        assertTrue(Files.isRegularFile(path), "sibling ontology is required and was not found: " + path);
        return path;
    }

    private static int domainClassCount(List<Path> files) {
        int count = 0;
        for (Path file : files) {
            Model model = ModelFactory.createDefaultModel();
            model.read(file.toUri().toString(), "TTL");
            ResIterator classes = model.listSubjectsWithProperty(RDF.type, OWL.Class);
            while (classes.hasNext()) {
                var resource = classes.next();
                if (resource.isURIResource() && resource.getURI().startsWith(NS)) {
                    count++;
                }
            }
        }
        return count;
    }

    private static List<Path> editionFiles() throws Exception {
        Path references = ROOT.resolve("references");
        if (!Files.isDirectory(references)) {
            return List.of();
        }
        try (var walk = Files.walk(references)) {
            return walk.filter(Files::isRegularFile)
                    .filter(FoundationalGateTest::isEdition)
                    .sorted()
                    .toList();
        }
    }

    private static boolean isEdition(Path file) {
        String name = file.getFileName().toString().toLowerCase(Locale.ROOT);
        return name.endsWith(".html")
                || name.endsWith(".htm")
                || name.endsWith(".xhtml")
                || name.endsWith(".xml")
                || name.endsWith(".txt");
    }

    private static String editionManifest(List<Path> editions) throws Exception {
        var out = new StringBuilder();
        for (Path file : editions) {
            var manifest = extract(file);
            out.append("FILE ").append(ROOT.relativize(file).toString().replace('\\', '/')).append('\n');
            out.append("SECTIONS\n");
            for (var section : manifest.sections()) {
                out.append(section.id()).append('\t')
                        .append(section.parentId() == null ? "" : section.parentId()).append('\t')
                        .append(oneLine(section.title())).append('\n');
            }
            out.append("PRODUCTIONS\n");
            for (var production : manifest.productions()) {
                out.append(production.id()).append('\t')
                        .append(production.name()).append('\t')
                        .append(production.sectionId()).append('\n');
            }
            out.append("PROVISIONS\n");
            out.append(ProvisionExtractor.requirementsTable(manifest));
        }
        return out.toString();
    }

    private static String provisionsTable(List<Path> editions) throws Exception {
        var out = new StringBuilder();
        for (Path file : editions) {
            out.append(ProvisionExtractor.requirementsTable(extract(file)));
        }
        return out.toString();
    }

    private static ProvisionExtractor.Manifest extract(Path file) throws Exception {
        String text = Files.readString(file, StandardCharsets.UTF_8);
        String name = file.getFileName().toString().toLowerCase(Locale.ROOT);
        if (name.endsWith(".txt")) {
            return ProvisionExtractor.extractText(text, CONFORMANCE);
        }
        return ProvisionExtractor.extractHtml(text, CONFORMANCE);
    }

    private static String oneLine(String text) {
        return text.replace('\t', ' ').replace('\n', ' ').replace('\r', ' ');
    }

    private static String readIfExists(Path file) throws Exception {
        if (!Files.isRegularFile(file)) {
            return "";
        }
        return Files.readString(file, StandardCharsets.UTF_8);
    }
}
