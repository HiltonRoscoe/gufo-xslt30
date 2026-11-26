# XSLT 3.0 clause map

Pin: XSL Transformations (XSLT) Version 3.0, W3C Recommendation 8 June 2017, `https://www.w3.org/TR/2017/REC-xslt-30-20170608/`.
Namespace: `https://hiltonroscoe.com/ns/gufo/xslt30#`. Prefix: `xslt30`.
Pinned copy: `references/REC-xslt-30-20170608.html`.

The spine imports gUFO, markup, `https://hiltonroscoe.com/ns/gufo/xdm#` at `0347265648c9e1944aefffd180132b10e2f08540`, and `https://hiltonroscoe.com/ns/gufo/xpath31#` at `79d121dc5f70b133af6bcdb95d25af9c63d07fcf`. No domain class is declared on the spine.

## Reference rows

| Document | Cited edition | Modeled edition | Row |
|---|---|---|---|
| XDM 3.1 | 21 March 2017, optional feature 27.7 | the same, owner `https://hiltonroscoe.com/ns/gufo/xdm#` | Import. A sequence is `xdm:Sequence`. A node is `xdm:Node`. A map is `xdm:MapItem`. Do not redeclare them. |
| XDM 3.0 | 8 April 2014, required by section 4.2, plus the maps this recommendation adds | no 3.0 ontology | Citation. Not modeledBy the 3.1 IRI. Not a second node class. |
| XPath 3.1 | 21 March 2017, optional feature 27.7 | the same, `https://hiltonroscoe.com/ns/gufo/xpath31#` | Import. An expression is `xpath31:Expression`. The focus is `xpath31:Focus`. Do not redeclare them. The XSLT contexts narrow those classes: no owner axiom is false. |
| XPath 3.0 | 8 April 2014, the mandatory expression language | not the 3.1 ontology | Citation. Not modeledBy the 3.1 IRI. |
| XML | XML 1.0 no earlier than the Third Edition, edition implementation-defined, or XML 1.1 | XML 1.0 Fifth Edition, 26 November 2008 | Citation and `markup:alignsWith`. Not an import. A template is not a subclass of `xml1:Element`. |
| Namespaces | Namespaces 1.0 Third Edition or Namespaces 1.1 Second Edition; which versions are supported is implementation-defined | Namespaces in XML 1.0 Third Edition, 8 December 2009 | Citation. Not an import. |
| XSLT 1.0 | 16 November 1999 | no ontology of that edition | Citation. Not this document. Not an import. |
| XSLT 2.0 | Second Edition, 23 January 2007 | no ontology of that edition | Citation. Not this document. Not an import. |
| XPath 1.0 | compatibility behavior in section 3.9 | XPath 1.0, 16 November 1999 | Citation. Not an import. Backwards-compatible behavior is a mode, not a subclass of the 1999 language. |
| Functions and Operators | 3.0 required, 3.1 with the optional feature | owner `https://hiltonroscoe.com/ns/gufo/xpath-functions#` | Not imported. Bodies stay there. |
| Serialization | 3.0, and 3.1 with the optional feature | owner `https://hiltonroscoe.com/ns/gufo/serialization#` | Not imported. Parameters stay there. |
| XML Schema | 1.0 Second Edition or 1.1, implementation-defined | not imported | Citation. |

## Where the classes live

`ontology/stylesheet.ttl` holds the stylesheet, the package, the module, the template, the instruction vocabulary, and the transformation.

Three individuals stay distinct. The stylesheet is one top-level package plus library packages. A module is the XDM element node that represents it. The transformation is an event that applies the stylesheet. The stylesheet is not that event.

A template rule aligns with `xml1:Element` and is not a subclass of it. A pattern aligns with `xpath31:Expression` and is not a subclass of it, because an expression's value is one sequence and a pattern's result is a match.

Inputs and outputs are XDM instances. `hasInputDocument` ranges over `xdm:DocumentNode` and is not functional, so one transformation can have several source documents. `hasPrincipalResult` ranges over `xdm:Sequence`. A secondary result is an `xdm:DocumentNode`.
