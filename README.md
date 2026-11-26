# gUFO XSLT 3.0

Namespace `https://hiltonroscoe.com/ns/gufo/xslt30#`. Turtle prefix `xslt30`.

The pinned edition is XSL Transformations (XSLT) Version 3.0, W3C Recommendation 8 June 2017, `https://www.w3.org/TR/2017/REC-xslt-30-20170608/`.

The spine imports gUFO, markup, the XDM owner, and XPath 3.1. This scaffold declares no domain class. A sequence is `xdm:Sequence`. A node is `xdm:Node`. An expression is an XPath 3.1 expression. XML, Namespaces, and XPath 1.0 are not imported.

## Gate

```powershell
.\ci\gate.ps1
```

On this machine, `JAVA_HOME` must point at a JDK 25 and `./mvnw test` is the same gate. Sibling checkouts supply the imports. `ci/upstream.lock` pins those commits. When the siblings are not next to this repository, pass `-Dgufo.sibling.root` to the directory that contains them.

Definitions in the Turtle are original wording. `xslt30:specQuote` is declared and unused.

## Layout

```
ontology/foundational.ttl           spine, no domain class
ontology/foundational-abox.ttl      empty
cq/foundational-cq.ttl              import questions
docs/clause-map.md                  edition table
```
