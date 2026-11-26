# XSLT 3.0 clause map

Pin: XSL Transformations (XSLT) Version 3.0, W3C Recommendation 8 June 2017.
Namespace: `https://hiltonroscoe.com/ns/gufo/xslt30#`. Prefix: `xslt30`.

The spine imports gUFO, markup, `https://hiltonroscoe.com/ns/gufo/xdm#` at `0347265648c9e1944aefffd180132b10e2f08540`, and `https://hiltonroscoe.com/ns/gufo/xpath31#` at `79d121dc5f70b133af6bcdb95d25af9c63d07fcf`. No domain class is declared on the spine.

## Reference rows

| Document | Cited edition | Modeled edition | Row |
|---|---|---|---|
| XDM | XDM 3.0, 8 April 2014, is required. XDM 3.1, 21 March 2017, is the optional XPath 3.1 feature | XDM 3.1, 21 March 2017, owner `https://hiltonroscoe.com/ns/gufo/xdm#` | Import the 3.1 owner. A sequence is `xdm:Sequence`. A node is `xdm:Node`. Do not redeclare them. XDM 3.0 stays a citation. |
| XPath | XPath 3.0, 8 April 2014, is the mandatory path language. XPath 3.1, 21 March 2017, is the optional feature | XPath 3.1, 21 March 2017, `https://hiltonroscoe.com/ns/gufo/xpath31#` | Import. An expression is `xpath31:Expression`. Do not redeclare it. XPath 3.0 stays a citation. |
| XML | XML 1.0 no earlier than the Third Edition, edition implementation-defined, or XML 1.1 | XML 1.0 Fifth Edition, 26 November 2008 | Citation. Not an import. A template aligns with `xml1:Element` and is not a subclass of it. |
| Namespaces | Namespaces in XML 1.0 or Namespaces in XML 1.1; which pair is supported is implementation-defined | not imported | Citation. Not an import. |
| XSLT 1.0 | 16 November 1999 | no ontology of that edition | Citation. Not this document. Not an import. |
| XSLT 2.0 | Second Edition, 23 January 2007 | no ontology of that edition | Citation. Not this document. Not an import. |
| XPath 1.0 | compatibility behavior only | XPath 1.0, 16 November 1999 | Citation. Not an import. |

## Where the classes live

The scaffold declares no domain class. The transformation, the stylesheet text, and the template are later modules.
