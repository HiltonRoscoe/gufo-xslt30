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
eventb/                                Camille developments and the coverage registry
```

## Behavioral clauses

The spine `ontology/foundational.ttl` declares no domain class, so no machine is published at `https://hiltonroscoe.com/ns/gufo/xslt30#`. Domain classes are declared in `ontology/stylesheet.ttl`. A behavioral transition on one of those classes is a Camille context, an abstract machine, and a concrete flag refinement under `eventb/`. The registry is `eventb/behavior-coverage.ttl`. A formula Event-B text rejects is copied there with the rejection text and is not replaced by a flag.

XPath 3.1 at `7c2b479e04bf8927ba017f2eb94a06944399ba9c` and XDM 3.1 are imported. Their machines are not copied. An expression remains `xpath31:Expression`. A sequence remains `xdm:Sequence`. A node remains `xdm:Node`.

### 1.1 What is XSLT?

The recommendation, the language, the stylesheet, and the processor are classes. A stylesheet is one top-level package plus library packages. None of those is a before-and-after.

### 1.2 What's New in XSLT 3.0?

The clause lists changes from the 2007 edition. That edition is a citation. A change list has no before-and-after in this edition.

### 2.1 Terminology

Defined terms name the constructs that carry them. A second glossary class would duplicate those constructs.

### 2.2 Notation

Typographic conventions and syntax-summary markers are notation.

### 2.3 Initiating a Transformation

The transition is `eventb/stylesheet-analysis` (StylesheetAnalysisStep, refined by StylesheetAnalysisStep_flag). Static analysis of one stylesheet ends in a completed analysis or a static failure. A static failure disables the transformation. The stylesheet is not the analysis. The static context is the XSLT static context. Error codes stay off this event. The transition is `eventb/transformation` (TransformationRun, refined by TransformationRun_flag). Invocation yields the raw principal result, one sequence, and is enabled only from the analyzed phase. The stylesheet is not the transformation. The global context item and the result stay distinct. Post-processing of that sequence is a separate sentence. XPath evaluation is not this event.

### 2.4 Instructions

The instruction vocabulary is a set of disjoint construct classes. Each instruction that changes a value has its own development. The vocabulary itself has no phase.

### 2.5 Rule-Based Processing

The transition is `eventb/apply-templates` (ApplyTemplatesSelect, refined by ApplyTemplatesSelect_flag). Applying templates selects one matching template rule in the current mode. The instruction, the item, the rule, and the mode stay distinct. A miss, a priority comparison, and a walk of every selected item are separate sentences.

### 2.6 The Evaluation Context

The static context is an input of stylesheet analysis. The dynamic context, including the focus, is read by the instructions that change focus. The two contexts stay disjoint. XPath's own context machines are not copied.

### 2.7 Parsing and Serialization

Parsing a source into a tree is the XDM infoset-construction event and is not copied. Serialization is the recorded not-imported sentence.

### 2.8 Packages and Modules

A stylesheet, its top-level package, and its modules are linked by functional properties. Those links stay in the stylesheet module. Incorporating a module is the import and include machines. Linking a package is the use-package machine.

### 2.9 Extensibility

Which extensions a processor accepts is the recorded unresolved sentence.

### 2.10 Stylesheets and XML Schemas

The schema edition is the recorded not-imported sentence.

### 2.11 Streaming

Posture and sweep are the recorded streamability sentence.

### 2.12 Streamed Validation

Streamed validation is the recorded not-imported schema sentence.

### 2.13 Streaming of non-XML data

A non-XML source is the recorded unresolved sentence.

### 2.14 Error Handling

A static error, a dynamic error, and a type error are situation classes. A type error is a dynamic error. Static failure is the analysis machine. A catch reads a dynamic error in the try-catch machine. An error code has no row of its own.

### 3.1 XSLT Namespace

The XSLT namespace is one URI. Namespaces in XML is not imported, and this module does not declare a second namespace class.

### 3.2 Extension Attributes

Extension attributes are the recorded unresolved sentence.

### 3.3 XSLT Media Type

The media type is a registration cited from the 2007 edition. It is not a class of documents.

### 3.4 Standard Attributes

Standard attributes are a fixed token set reused on many elements. The stylesheet module does not list them as an OWL enumeration, so they are not copied into a context.

### 3.5 Packages

The transition is `eventb/use-package` (UsePackageLink, refined by UsePackageLink_flag). A use-package declaration links one used package. The declaration and the package stay distinct. An inconsistent package is a separate sentence.

### 3.6 Stylesheet Modules

A package has modules, and one of them is the principal module. Those are functional and non-functional links. The module is an XDM element node. Incorporating a module is the import and include machines.

### 3.7 Stylesheet Element

A standard stylesheet module is an xsl:stylesheet or xsl:transform element. It is disjoint from a simplified module. That taxonomy stays in the stylesheet module.

### 3.8 Simplified Stylesheet Modules

The transition is `eventb/simplified-wrap` (SimplifiedWrap, refined by SimplifiedWrap_flag). Analysis rewrites a simplified stylesheet module into the equivalent standard module whose template matches the document node. The two modules stay distinct. The after-state is not the analyzed outcome of the analysis development, so this is its own machine.

### 3.9 Backwards Compatible Processing

Backwards-compatible behavior is an intrinsic mode of the processor. It inheres in the processor and is disjoint from the language. XPath 1.0 compatibility behavior is the XPath compatibility-mode machine and is not copied.

### 3.10 Forwards Compatible Processing

Forwards-compatible processing depends on the effective version. That comparison is the recorded rejection. Fallback evaluation is the recorded fallback sentence.

### 3.11 Combining Stylesheet Modules

The transition is `eventb/import-module` (ImportModule, refined by ImportModule_flag). An import declaration incorporates one stylesheet module. The declaration and the module stay distinct. Raising the import precedence is a separate sentence. The import graph of modules that co-exist is not a phase. The transition is `eventb/include-module` (IncludeModule, refined by IncludeModule_flag). An include declaration incorporates one stylesheet module at the including module's precedence. The declaration and the module stay distinct. This is not the import development, because the event class differs.

### 3.12 Embedded Stylesheet Modules

The transition is `eventb/embedded-module` (EmbeddedExtract, refined by EmbeddedExtract_flag). Analysis extracts an embedded stylesheet module from its host document and treats that module as a stylesheet module. The embedded module and the extracted module stay distinct. The host document is not required to be an XML Fifth Edition document. The after-state is not the analyzed outcome of the analysis development. The extraction is the embedded-module machine. The host document is not a Fifth Edition document class.

### 3.13 Stylesheet Preprocessing

Conditional inclusion removes an element whose use-when test is false. That removal is the recorded set-difference sentence. A shadow attribute supplies the value of a static expression, and that evaluation is the XPath evaluation event and is not copied. Neither filter is a second stylesheet class.

### 3.14 Built-in Types

The types xs:untyped and xs:untypedAtomic stay in the XDM ontology. This module does not redeclare them.

### 3.15 Importing Schema Components

Importing a schema is the recorded not-imported sentence.

### 4.1 XML Versions

The XML edition is the recorded unresolved sentence. A template aligns with an element and is not a subclass of it.

### 4.2 XDM versions

A sequence is xdm:Sequence, a node is xdm:Node, and a map is xdm:MapItem. Those classes stay in XDM. The XDM machines are not copied.

### 4.3 Stripping Whitespace from the Stylesheet

Whitespace stripping is the recorded universal sentence. The XDM empty-text discard machine is not copied.

### 4.4 Preprocessing Source Documents

Source preprocessing is the recorded universal sentence.

### 4.5 Attribute Types and DTD Validation

DTD attribute types are an XDM accessor. The DTD is not a schema ontology.

### 4.6 Data Model for Streaming

A streamed document is still an XDM document node. Its posture is the recorded streamability sentence.

### 4.7 Limits

Resource limits are the recorded unresolved sentence.

### 4.8 Disable Output Escaping

Disable-output-escaping is the recorded serialization sentence.

### 5.1 Names

An expanded name is xdm:ExpandedQName. A statically known namespace is an XPath static-context component. Neither is redeclared here.

### 5.2 Expressions

An expression is xpath31:Expression. Evaluating it is the XPath evaluation machine at 7c2b479e04bf8927ba017f2eb94a06944399ba9c and is not copied. The select link stays functional.

### 5.3.1 Initializing the Static Context

The transition is `eventb/stylesheet-analysis` (StylesheetAnalysisStep, refined by StylesheetAnalysisStep_flag). Static analysis of one stylesheet ends in a completed analysis or a static failure. A static failure disables the transformation. The stylesheet is not the analysis. The static context is the XSLT static context. Error codes stay off this event. Initializing the static context is a parameter of the stylesheet-analysis machine. The XPath static-analysis machine is not copied.

### 5.3.2 Additional Static Context Components used by XSLT

Decimal formats and the other added static components co-exist as parts of one static context. A decimal-format declaration is a class. The format function is the recorded function-library sentence.

### 5.3.3 Initializing the Dynamic Context

The dynamic context is initialized with a focus. Instructions that change the focus are the for-each, source-document, and apply-templates machines. The XPath focus machine is not copied.

### 5.3.4 Additional Dynamic Context Components used by XSLT

The current mode, the current template rule, and the current group are functional links on the dynamic context. The mode is a parameter of apply-templates. The current group is the group-bind machine. The current template rule is a parameter of apply-imports and next-match.

### 5.4 Defining a Decimal Format

A decimal-format declaration is a class. The formatting function is the recorded function-library sentence.

### 5.5 Patterns

The transition is `eventb/pattern-match` (PatternMatch, refined by PatternMatch_flag). An item that satisfies a pattern matches it. The pattern and the item stay distinct. A pattern is not an expression. A failure to match, a predicate walk, and a union or difference of patterns are separate sentences. A match is the pattern-match machine. A miss, a predicate walk, and union, intersection, and difference are recorded sentences. A pattern is not a subclass of an expression.

### 5.5.3 The Meaning of a Pattern

The recommendation explains a pattern by a corresponding expression. That translation is a syntax mapping. A pattern's result is a match, and an expression's value is one sequence.

### 5.6 Value Templates

Value templates are the recorded concatenation sentence. The template is not the string it produces.

### 5.7 Sequence Constructors

The transition is `eventb/sequence-yield` (SequenceYield, refined by SequenceYield_flag). A sequence constructor yields one sequence. The constructor and the result stay distinct. The evaluates-to link stays functional. Concatenation of the child results is a separate sentence. The yield is the sequence-yield machine. Concatenation of the children is the recorded sentence.

### 5.8 URI References

Resolving a relative URI is the XPath relative-URI event and is not copied. The resolve-uri function is in the function library, which is not imported.

### 6.1 Defining Templates

A template pairs an optional name and an optional pattern with a sequence constructor. Those are functional links. The template is not the transformation and not an instruction.

### 6.2 Defining Template Rules

A template rule has one match pattern. The pattern and the rule stay distinct. Selecting a rule is the apply-templates machine.

### 6.3 Applying Template Rules

The transition is `eventb/apply-templates` (ApplyTemplatesSelect, refined by ApplyTemplatesSelect_flag). Applying templates selects one matching template rule in the current mode. The instruction, the item, the rule, and the mode stay distinct. A miss, a priority comparison, and a walk of every selected item are separate sentences.

### 6.4 Conflict Resolution for Template Rules

Conflict resolution is the recorded priority comparison. The selected rule is the apply-templates machine.

### 6.5 Default Priority for Template Rules

Default priority is the recorded unknown-operator sentence. A rule still carries a decimal on priorityValue.

### 6.6 Modes

The transition is `eventb/apply-templates` (ApplyTemplatesSelect, refined by ApplyTemplatesSelect_flag). Applying templates selects one matching template rule in the current mode. The instruction, the item, the rule, and the mode stay distinct. A miss, a priority comparison, and a walk of every selected item are separate sentences.

### 6.7 Built-in Template Rules

Built-in rules are a fixed procedure over node kinds, not additional template classes. The miss and the child walk are recorded sentences.

### 6.8 Overriding Template Rules

The transition is `eventb/apply-imports` (ApplyImportsNext, refined by ApplyImportsNext_flag). Apply-imports is enabled only while a current template rule is being evaluated, and it selects another template rule. The instruction and the two rules stay distinct. The numeric precedence comparison is a separate sentence. The transition is `eventb/next-match` (NextMatchNext, refined by NextMatchNext_flag). Next-match is enabled only while a current template rule is being evaluated, and it selects the next applicable rule. This is not the apply-imports development, because the event class differs. The priority comparison is a separate sentence. Apply-imports and next-match are two machines. The numeric comparison that orders the rules is the recorded priority sentence.

### 6.9 Passing Parameters to Template Rules

The transition is `eventb/template-parameter` (TemplateParameterBind, refined by TemplateParameterBind_flag). A template parameter is bound to one sequence supplied by the caller. The parameter and the sequence stay distinct. The bound-sequence link stays functional. The transition is `eventb/tunnel-parameter` (TunnelParameterBind, refined by TunnelParameterBind_flag). A tunnel parameter is bound to one sequence. The tunnel parameter is not the ordinary parameter development, because the event class differs. The parameter and the sequence stay distinct.

### 7.1 The xsl:for-each instruction

The transition is `eventb/for-each-focus` (ForEachFocus, refined by ForEachFocus_flag). One item selected by xsl:for-each becomes the context item. The instruction and the item stay distinct. The focus link stays functional. A walk of every selected item is a separate sentence. The XPath context-item expression is not this event.

### 7.2 The xsl:iterate Instruction

The transition is `eventb/iterate-step` (IterateStep, refined by IterateStep_flag). xsl:iterate processes one input item. The instruction and the item stay distinct. Removing that item from the remaining input is a separate sentence. The transition is `eventb/iterate-break` (BreakFinish, refined by BreakFinish_flag). xsl:break finishes the innermost iteration. On-completion is not run for this outcome. The break instruction stays distinct from the iterate instruction.

### 8.1 Conditional Processing with xsl:if

The transition is `eventb/if-taken` (IfTaken, refined by IfTaken_flag). When the effective boolean value of the test is true, the sequence constructor is evaluated and its sequence is the result. The empty result of a false test is a separate sentence. The instruction and the result stay distinct.

### 8.2 Conditional Processing with xsl:choose

The transition is `eventb/choose-when` (ChooseWhen, refined by ChooseWhen_flag). A satisfied xsl:when is the selected branch and its sequence is the result. The order of the when elements is the co-existing content of the instruction. An unsatisfied choose is a separate sentence.

### 8.3 Try/Catch

The transition is `eventb/try-catch` (TryStep, refined by TryStep_flag). The try instruction completes with its sequence, or a catch runs after a dynamic error and yields the catch sequence. The caught error stays a dynamic error. A type error is not a second carrier. First-match among catch clauses is the order of co-existing children. The instruction and the result stay distinct.

### 8.4.1 The xsl:where-populated instruction

xsl:where-populated drops a sequence that has no significant content. The emptiness test is the recorded length formula. A flag would replace that test. The instruction stays a class.

### 8.4.2 The xsl:on-empty instruction

xsl:on-empty runs when the constructed sequence is empty. That test is the recorded length formula. A flag would replace it.

### 8.4.3 The xsl:on-non-empty instruction

xsl:on-non-empty runs when the constructed sequence is not empty. That condition is the recorded negation. A flag would replace it.

### 8.4.4 Evaluating xsl:on-empty and xsl:on-non-empty Instructions

The relative order of on-empty and on-non-empty is the order of instructions that co-exist in one sequence constructor. That order is not a phase. The emptiness tests are the recorded sentences of 8.4.2 and 8.4.3.

### 9.1 Variables

A variable binds one name to one sequence. The declaration is not that sequence. The binding events are the local, global, and static machines.

### 9.2 Parameters

A parameter is a variable whose value may be supplied by a caller. The declaration is not the supplied sequence. Supplying the sequence is the template-parameter machine.

### 9.3 Values of Variables and Parameters

The bound value is an XDM sequence. Converting it is the recorded function-library sentence.

### 9.4 Creating Implicit Document Nodes

An implicit document node is the recorded negation. Constructing a document with xsl:document is the document-construct machine.

### 9.5 Global Variables and Parameters

The transition is `eventb/global-bind` (GlobalBind, refined by GlobalBind_flag). Priming binds one global variable to one sequence. The variable and the sequence stay distinct. A cycle among global variables is a separate sentence.

### 9.6 Static Variables and Parameters

The transition is `eventb/static-bind` (StaticBind, refined by StaticBind_flag). Analysis binds one static variable to one sequence before a source document is required. The variable and the sequence stay distinct. Evaluation of the static expression is the XPath evaluation event and is not this action.

### 9.7 Static Expressions

A static expression is an XPath expression evaluated during analysis. That evaluation is the XPath machine and is not copied. Binding the static variable is the static-bind machine.

### 9.8 Local Variables and Parameters

The transition is `eventb/local-bind` (LocalBind, refined by LocalBind_flag). A local variable binds one sequence for the following siblings. The variable and the sequence stay distinct. The bound-sequence link stays functional.

### 9.9 Scope of Variables

Variable scope is the nesting of declarations in the stylesheet tree. The declarations co-exist. The nesting is not a phase.

### 9.10 Setting Parameter Values

The transition is `eventb/template-parameter` (TemplateParameterBind, refined by TemplateParameterBind_flag). A template parameter is bound to one sequence supplied by the caller. The parameter and the sequence stay distinct. The bound-sequence link stays functional.

### 9.11 Circular Definitions

Circularity is a cycle of co-existing declarations and the recorded negation that disables the binding.

### 10.1 Named Templates

The transition is `eventb/call-template` (CallTemplateInvoke, refined by CallTemplateInvoke_flag). A call-template instruction invokes one named template and yields its sequence. An unknown name is a static failure of analysis, not this event. The instruction, the template, and the result stay distinct. A named template is a template with a name. Invoking it is the call-template machine. The declaration and the run stay distinct.

### 10.2 Named Attribute Sets

An attribute set is a declaration. Expanding it is the recorded union.

### 10.3 Stylesheet Functions

The transition is `eventb/stylesheet-function` (FunctionReturn, refined by FunctionReturn_flag). A stylesheet function returns one sequence. The declaration, the function item, and the sequence stay distinct. The XPath dynamic call is not this event. The call result is the stylesheet-function machine. The declaration is disjoint from the function item. The XPath dynamic call is not copied.

### 10.4 Dynamic XPath Evaluation

The transition is `eventb/evaluate-instruction` (EvaluatePermit, refined by EvaluatePermit_flag). xsl:evaluate is enabled only when the dynamic evaluation feature is in effect. The expression is then evaluated by the XPath evaluation event, which is not this action. The instruction and the expression stay distinct. The feature parameter is not a second mode and not an error class.

### 11.1 Literal Result Elements

The transition is `eventb/literal-result` (LiteralResultConstruct, refined by LiteralResultConstruct_flag). A literal result element constructs one result element node. The stylesheet element and the result element stay distinct. The stylesheet element is not an XML element. Construction is the literal-result machine. A namespace alias is a declaration that maps a stylesheet prefix to a result prefix. The alias and the element stay distinct.

### 11.2 Creating Element Nodes Using xsl:element

The transition is `eventb/element-construct` (ElementConstruct, refined by ElementConstruct_flag). xsl:element constructs one element node. The instruction and the node stay distinct. A name that is not a lexical QName disables the event. Child combination is a separate sentence.

### 11.3 Creating Attribute Nodes Using xsl:attribute

The transition is `eventb/attribute-construct` (AttributeConstruct, refined by AttributeConstruct_flag). xsl:attribute constructs one attribute node. The instruction and the node stay distinct.

### 11.4 Creating Text Nodes

The transition is `eventb/text-construct` (TextConstruct, refined by TextConstruct_flag). xsl:text constructs one text node. The instruction and the node stay distinct. The transition is `eventb/value-of` (ValueOfConstruct, refined by ValueOfConstruct_flag). xsl:value-of constructs one text node from the atomized value of its select expression. The instruction and the node stay distinct. Atomization of every item is a separate sentence and is not the XPath atomization machine restated as this action.

### 11.5 Creating Document Nodes

The transition is `eventb/document-construct` (DocumentConstruct, refined by DocumentConstruct_flag). xsl:document constructs one document node. The instruction and the node stay distinct. An implicit document node whose condition is a rejected formula is a separate sentence.

### 11.6 Creating Processing Instructions

The transition is `eventb/pi-construct` (PiConstruct, refined by PiConstruct_flag). xsl:processing-instruction constructs one processing-instruction node. The instruction and the node stay distinct.

### 11.7 Creating Namespace Nodes

The transition is `eventb/namespace-construct` (NamespaceConstruct, refined by NamespaceConstruct_flag). xsl:namespace constructs one namespace node. The instruction and the node stay distinct.

### 11.8 Creating Comments

The transition is `eventb/comment-construct` (CommentConstruct, refined by CommentConstruct_flag). xsl:comment constructs one comment node. The instruction and the node stay distinct.

### 11.9 Copying Nodes

The transition is `eventb/copy-node` (CopyNode, refined by CopyNode_flag). xsl:copy constructs a new node from the context item. The instruction, the source node, and the copy stay distinct. The copy is not the source. The transition is `eventb/copy-of` (CopyOfSeq, refined by CopyOfSeq_flag). xsl:copy-of yields the sequence of copied items. The instruction and the result stay distinct. A copy of every node in the selection is a separate sentence.

### 11.10 Constructing Sequences

The transition is `eventb/sequence-instruction` (SequenceInstYield, refined by SequenceInstYield_flag). xsl:sequence yields the sequence of its select expression. The instruction and the result stay distinct. This is not the sequence-constructor development, because the event class differs.

### 12 Numbering

The numbering instruction counts nodes. The count is the recorded increment. The result text is not a second text-construction event, because the count formula is the transition the edition states.

### 12.2 Formatting a Supplied Number

Formatting a supplied number is the recorded function-library sentence.

### 12.3 Numbering based on Position in a Document

Position-based numbering is the recorded increment.

### 12.4 Number to String Conversion Attributes

Conversion attributes select a picture. The picture language is the recorded function-library sentence.

### 13.1 The xsl:sort Element

A sort key is an expression plus a collation. The collation is the recorded unresolved sentence.

### 13.2 Creating a Sorted Sequence

The sorted sequence is the recorded comparison. A flag would replace that comparison.

### 13.4 The Unicode Collation Algorithm

The Unicode collation is the recorded unresolved sentence.

### 14.1 The xsl:for-each-group Element

The transition is `eventb/group-bind` (GroupBind, refined by GroupBind_flag). xsl:for-each-group binds the current group to one sequence. The instruction and the sequence stay distinct. The current-group link stays functional. Populating the group from every selected item is a separate sentence.

### 14.2 Accessing Information about the Current Group Value

The transition is `eventb/group-bind` (GroupBind, refined by GroupBind_flag). xsl:for-each-group binds the current group to one sequence. The instruction and the sequence stay distinct. The current-group link stays functional. Populating the group from every selected item is a separate sentence.

### 14.5 Non-Transitivity

Non-transitivity of a grouping key is a comparison failure the edition describes with a counterexample. The edition does not choose a single repaired grouping.

### 15.2 The xsl:merge Instruction

The transition is `eventb/merge-yield` (MergeYield, refined by MergeYield_flag). xsl:merge yields one merged sequence. The instruction and the sequence stay distinct. The order comparison of merge keys is a separate sentence.

### 15.4 Streamable Merging

Streamable merging is the recorded posture sentence.

### 16.1 The xsl:fork Instruction

xsl:fork's result is the recorded concatenation. A joined flag would replace that concatenation.

### 17.1 The xsl:analyze-string Instruction

Matching and non-matching substrings are decided by the regular-expression function. That function is the recorded function-library sentence.

### 17.2 fn:regex-group

fn:regex-group is the recorded function-library sentence.

### 18.1 The xsl:source-document Instruction

The transition is `eventb/source-document` (SourceDocumentFocus, refined by SourceDocumentFocus_flag). xsl:source-document evaluates its body with one document node as the focus. The instruction and the document stay distinct. Building that document from an information set is the XDM construction event and is not this action.

### 18.2 Accumulators

The accumulator update is the recorded unknown-operator sentence. The declaration stays a class.

### 18.3 fn:copy-of

fn:copy-of is the recorded function-library sentence. xsl:copy-of is the copy-of machine.

### 18.4 fn:snapshot

fn:snapshot is the recorded function-library sentence.

### 19 Streamability

Streamability is the recorded unknown-operator sentence.

### 20.1 fn:document

fn:document is the recorded function-library sentence. The document it returns is an XDM document node.

### 20.2 Keys

The key index is the recorded union. The declaration stays a class.

### 20.4 Miscellaneous Additional Functions

The miscellaneous functions are the recorded function-library sentence.

### 21.1 The Type of a Map

A map is xdm:MapItem. This module does not redeclare it.

### 21.2 Functions that Operate on Maps

Map functions are the recorded function-library sentence.

### 21.3 Map Instructions

The transition is `eventb/map-construct` (MapConstruct, refined by MapConstruct_flag). xsl:map constructs one map item. The instruction and the map stay distinct. Combining the entries is a separate sentence. Map functions stay with the function library and are not this action.

### 21.5 The Map Lookup Operator

The lookup operator is xpath31:LookupExpression. Its evaluation is the XPath 3.1 machine and is not copied.

### 22 Processing JSON Data

JSON conversion is the recorded unknown-operator sentence. An array, when the XPath 3.1 feature is on, is xdm:ArrayItem.

### 23.1 Messages

The transition is `eventb/message-send` (MessageSend, refined by MessageSend_flag). xsl:message sends the sequence constructed as its content. The instruction and the content stay distinct. Where the message is delivered is a separate sentence.

### 23.2 Assertions

The transition is `eventb/assert-pass` (AssertPass, refined by AssertPass_flag). xsl:assert passes when the effective boolean value of its test is true. A failed assertion is a separate sentence. The instruction stays distinct from the test.

### 24.1 Extension Functions

Extension functions are the recorded unresolved sentence. A callable item, when one is built, is xdm:FunctionItem.

### 24.2 Extension Instructions

An extension instruction is a class disjoint from the XSLT instructions. Fallback is the recorded negation.

### 25.1 Creating Secondary Results

The transition is `eventb/result-document` (ResultDocumentYield, refined by ResultDocumentYield_flag). xsl:result-document delivers the raw secondary result, which is the sequence from its sequence constructor. The instruction and the sequence stay distinct. Building a final tree and serializing that result are separate sentences. The raw secondary result is the result-document machine. Optional tree construction and serialization are the recorded unresolved post-processing sentence.

### 25.2 Restrictions on the use of xsl:result-document

The position check is the recorded negation. It disables the result-document event.

### 25.3 The Current Output URI

The current output URI is a dynamic component carried as a literal. No URI class is declared, so the literal is not a carrier. The secondary result sequence is the result-document machine.

### 25.4 Validation

Validation is the recorded not-imported schema sentence.

### 26 Serialization

An output declaration is a class. Performing serialization is the recorded not-imported sentence.

### 26.1 Character Maps

A character map is a declaration. Applying it is part of serialization and is the recorded not-imported sentence.

### 26.2 Disabling Output Escaping

Disable-output-escaping is the recorded serialization sentence.

### 27.1 Basic XSLT Processor

A basic processor is a functional complex. It performs analysis and transformation, which are those machines. The processor is not the event.

### 27.2 Schema-Awareness Conformance Feature

Schema-awareness is the recorded not-imported schema sentence.

### 27.3 Serialization Feature

The serialization feature is the recorded not-imported sentence.

### 27.4 Compatibility Features

Compatibility features are the backwards-compatible mode of the processor. The mode inheres in the processor. XPath 1.0 compatibility behavior is not copied.

### 27.5 Streaming Feature

The streaming feature requires the recorded streamability sentence.

### 27.6 Dynamic Evaluation Feature

The transition is `eventb/evaluate-instruction` (EvaluatePermit, refined by EvaluatePermit_flag). xsl:evaluate is enabled only when the dynamic evaluation feature is in effect. The expression is then evaluated by the XPath evaluation event, which is not this action. The instruction and the expression stay distinct. The feature parameter is not a second mode and not an error class. The dynamic evaluation feature gates xsl:evaluate. That gate is the evaluate-instruction machine.

### 27.7 XPath 3.1 Feature

The XPath 3.1 feature is an optional intrinsic mode of the processor. It inheres in the processor and is disjoint from the language. Basic conformance does not require the mode.

### 27.8 Higher-Order Functions Feature

Higher-order functions are xdm:FunctionItem. Their bodies stay with the function library. The XPath function machines are not copied.

### A.1 Normative References

Normative references are citation records. A bibliographic entry is not a transition.

### A.2 Other References

The other references, including XSLT 1.0 and XSLT 2.0, are citations of other editions.

### B XML Representation of JSON

The XML representation of JSON is the mapping in the recorded JSON sentence. It does not declare a second item class.

### H Schemas for XSLT 3.0 Stylesheets

The schema for XSLT stylesheets is a grammar of the element vocabulary. The grammar is not a phase.
