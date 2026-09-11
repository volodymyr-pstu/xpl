# xPL (eXtensible Programming Language)

## Grammar

```
; Program is a set of statements

; EBNF grammar of xPL (Extensible Programming Language)

PROGRAM ::= { VARIABLE-DEFINITION | FUNCTION-DEFINITION | DSL-FUNCTION-DEFINITION | STATEMENT }

VARIABLE-DEFINITION ::= ( var | const ) IDENTIFIER ':' TYPE '=' CONDITIONAL-EXPRESSION ';'

FUNCTION-DEFINITION ::= function IDENTIFIER '(' [ FORMAL-ARGS ] ')' ':' TYPE '{' { STATEMENT } '}'

DSL-FUNCTION-DEFINITION = use IDENTIFIER for function IDENTIFIER '(' [ FORMAL-ARGS ] ')' ':' TYPE '{' '<' '#' any characters '#' '>' '}'

STATEMENT ::= IF-STATEMENT | WHILE-STATEMENT | BLOCK-STATEMENT | RETURN-STATEMENT | ASSIGNMENT-STATEMENT | VARIABLE-DEFINITION

IF-STATEMENT ::= if '(' CONDITIONAL-EXPRESSION ')' STATEMENT [ else STATEMENT ]

WHILE-STATEMENT ::= while '(' CONDITIONAL-EXPRESSION ')' STATEMENT

FOREACH-STATEMENT ::= foreach '(' IDENTIFIER : CONDITIONAL-EXPRESSION ')' STATEMENT

BLOCK-STATEMENT ::= '{' { STATEMENT } '}'

RETURN-STATEMENT ::= return CONDITIONAL-EXPRESSION';'

ASSIGNMENT-STATEMENT ::= ASSIGNMENT-EXPRESSION ';'

ASSIGNMENT-EXPRESSION ::= PRIMARY-EXPRESSION [ '=' CONDITIONAL-EXPRESSION ]

CONDITIONAL-EXPRESSION ::= LOGICAL-OR-EXPRESSION [ '?' CONDITIONAL-EXPRESSION ':' CONDITIONAL-EXPRESSION ]

LOGICAL-OR-EXPRESSION ::= LOGICAL-AND-EXPRESSION { '||' LOGICAL-AND-EXPRESSION }

LOGICAL-AND-EXPRESSION ::= EQUALITY-EXPRESSION { '&&' EQUALITY-EXPRESSION }

EQUALITY-EXPRESSION ::= RELATIONAL-EXPRESSION { ( '==' | '!=' ) RELATIONAL-EXPRESSION }

RELATIONAL-EXPRESSION ::= ADD-EXPRESSION { ( '<' | '>' | '<=' | '>=' ) ADD-EXPRESSION }

ADD-EXPRESSION ::= MULT-EXPRESSION { ( '+' | '-' ) MULT-EXPRESSION }

MULT-EXPRESSION ::= UNARY-EXPRESSION { ( '*' | '/' | '%' ) UNARY-EXPRESSION }

UNARY-EXPRESSION ::= ( '-' | '!' ) UNARY-EXPRESSION | ACCESS-EXPRESSION

ACCESS-EXPRESSION ::= AS-EXPRESSION { '[' CONDITIONAL-EXPRESSION ']' | '.' IDENTIFIER }

IS-AS-EXPRESSION ::= PRIMARY-EXPRESSION [ ( is | as ) TYPE ]

PRIMARY-EXPRESSION ::= NUMBER-LITERAL | STRING-LITERAL | ARRAY-LITERAL | STRUCT-LITERAL | true | false | null | nothing | IDENTIFIER [ '(' [ ACTUAL-ARGS ] ')' ] | '(' CONDITIONAL-EXPRESSION ')' )

FORMAL-ARGS ::= IDENTIFIER ':' TYPE { ',' IDENTIFIER ':' TYPE }

ACTUAL-ARGS ::= CONDITIONAL-EXPRESSION { ',' CONDITIONAL-EXPRESSION }

NUMBER-LITERAL ::= NUMBER '.' { NUMBER }

STRING-LITERAL ::= '"' { STRING-CHARACTER } '"'

ARRAY-LITERAL ::= '[' CONDITIONAL-EXPRESSION { ',' CONDITIONAL-EXPRESSION } ']'

STRUCT-LITERAL ::= '{' { IDENTIFIER [ ':' TYPE ] '=' CONDITIONAL-EXPRESSION ',' } '}'

TYPE ::= ( string | number | boolean | array '<' TYPE '>' | struct '<' ( IDENTIFIER: TYPE { ',' IDENTIFIER: TYPE } ) | '*' '>' | any | nullable '<' TYPE '>' | void )

IDENTIFIER ::= ( _ | LETTER ) ( _ | LETTER | DIGIT )*

COMMENTS ::= '(' '*' any characters '*' ')'

NUMBER ::= DIGIT { DIGIT }

DIGIT ::= 0|...|9

STRING-CHARACTER ::= any character except quotation mark
```

## Bult-in functions

> `<structure>`, `<value>`, `<field>`, `<array>` etc. - is a placeholder.

`keys(<structure>)` - get structures' fields as array.

`typeof(<value>)` - get type of value as string.

`length(<array>)` - get length of array.

`has(<structure>, <field>)` - check existing field (as string) in structure.

`get(<structure>, <field>)` - get value of field from structure.

`put(<structure>, <field>, <value>)` - put value of field for structure.

`isNull(<value>)` - check if current value is null.
