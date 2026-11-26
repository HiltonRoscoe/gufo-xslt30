# gUFO XSLT 3.0

Namespace `https://hiltonroscoe.com/ns/gufo/xslt30#`. Turtle prefix `xslt30`.

The pinned edition is XSL Transformations (XSLT) Version 3.0, W3C Recommendation 8 June 2017, in `references/REC-xslt-30-20170608.html`. The clause map is `docs/clause-map.md`.

The spine imports gUFO, markup, the XDM owner, and XPath 3.1. Domain classes are in `ontology/stylesheet.ttl`. A sequence is `xdm:Sequence`. A node is `xdm:Node`. An expression is `xpath31:Expression`. The stylesheet text is not the transformation. The transformation is an event. A template aligns with `xml1:Element` and is not a subclass of it.

XML, Namespaces, and XPath 1.0 are not imported. XSLT 1.0 and XSLT 2.0 are citations of earlier editions. Citation records are in `ontology/citations.ttl` and are not part of the reasoned graph.

## Gate

```powershell
.\ci\gate.ps1
```

On this machine, `JAVA_HOME` must point at a JDK 25 and `./mvnw test` is the same gate. Sibling checkouts supply the imports. `ci/upstream.lock` pins those commits.

Definitions in the Turtle are original wording. `xslt30:specQuote` is declared and unused.

## Layout

```
references/REC-xslt-30-20170608.html   pinned recommendation
ontology/foundational.ttl              spine, no domain class
ontology/stylesheet.ttl                stylesheet, template, instructions, transformation
ontology/stylesheet-abox.ttl           examples
ontology/alignment.ttl                 markup:alignsWith
ontology/citations.ttl                 citation records, not reasoned
ontology/clauses.ttl                   leaf manifest
ontology/coverage.ttl                  one entry per leaf
cq/foundational-cq.ttl                 competency questions
```
