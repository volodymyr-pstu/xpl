# xPL (eXtensible Programming Language)

## Grammar

```
; Program is a set of statements

; EBNF grammar of xPL (Extensible Programming Language)

PROGRAM ::= { VARIABLE-DEFINITION | FUNCTION-DEFINITION | DSL-FUNCTION-DEFINITION | STATEMENT }

VARIABLE-DEFINITION ::= ( var | const ) IDENTIFIER ':' TYPE '=' ASSIGNMENT-EXPRESSION ';'

FUNCTION-DEFINITION ::= function IDENTIFIER '(' [ FORMAL-ARGS ] ')' ':' TYPE '{' { STATEMENT } '}'

DSL-FUNCTION-DEFINITION = use IDENTIFIER for function IDENTIFIER '(' [ FORMAL-ARGS ] ')' ':' TYPE '{' '<' '#' any characters '#' '>' '}'

STATEMENT ::= IF-STATEMENT | WHILE-STATEMENT | BLOCK-STATEMENT | RETURN-STATEMENT | ASSIGNMENT-STATEMENT | VARIABLE-DEFINITION

IF-STATEMENT ::= if '(' ASSIGNMENT-EXPRESSION ')' STATEMENT [ else STATEMENT ]

WHILE-STATEMENT ::= while '(' ASSIGNMENT-EXPRESSION ')' STATEMENT

FOREACH-STATEMENT ::= foreach '(' IDENTIFIER : ASSIGNMENT-EXPRESSION ')' STATEMENT

BLOCK-STATEMENT ::= '{' { STATEMENT } '}'

RETURN-STATEMENT ::= return ASSIGNMENT-EXPRESSION ';'

BREAK-STATEMENT ::= break ';'

CONTINUE-STATEMENT ::= continue ';'

ASSIGNMENT-STATEMENT ::= ASSIGNMENT-EXPRESSION ';'

ASSIGNMENT-EXPRESSION ::= TERNARY-EXPRESSION [ '=' TERNARY-EXPRESSION ]

TERNARY-EXPRESSION ::= LOGICAL-OR-EXPRESSION [ '?' TERNARY-EXPRESSION ':' TERNARY-EXPRESSION ]

LOGICAL-OR-EXPRESSION ::= LOGICAL-AND-EXPRESSION { '||' LOGICAL-AND-EXPRESSION }

LOGICAL-AND-EXPRESSION ::= EQUALITY-EXPRESSION { '&&' EQUALITY-EXPRESSION }

EQUALITY-EXPRESSION ::= RELATIONAL-EXPRESSION { ( '==' | '!=' ) RELATIONAL-EXPRESSION }

RELATIONAL-EXPRESSION ::= ADD-EXPRESSION { ( '<' | '>' | '<=' | '>=' ) ADD-EXPRESSION }

ADD-EXPRESSION ::= MUL-EXPRESSION { ( '+' | '-' ) MUL-EXPRESSION }

MUL-EXPRESSION ::= UNARY-EXPRESSION { ( '*' | '/' | '%' ) UNARY-EXPRESSION }

UNARY-EXPRESSION ::= ( '-' | '!' ) UNARY-EXPRESSION | TYPE-EXPRESSION

TYPE-EXPRESSION ::= CALL-EXPRESSION [ ( is | as ) TYPE ]

CALL-EXPRESSION ::= ACCESS-EXPRESSION [ '(' [ ACTUAL-ARGS ] ')' ]

ACCESS-EXPRESSION ::= PRIMARY-EXPRESSION { '[' ASSIGNMENT-EXPRESSION ']' | '.' IDENTIFIER }

PRIMARY-EXPRESSION ::= NUMBER-LITERAL | STRING-LITERAL | new TYPE | true | false | null | nothing | IDENTIFIER | '(' ASSIGNMENT-EXPRESSION ')'

FORMAL-ARGS ::= IDENTIFIER ':' TYPE { ',' IDENTIFIER ':' TYPE }

ACTUAL-ARGS ::= ASSIGNMENT-EXPRESSION { ',' ASSIGNMENT-EXPRESSION }

NUMBER-LITERAL ::= NUMBER '.' { NUMBER }

STRING-LITERAL ::= '"' { STRING-CHARACTER } '"'

TYPE ::= ( string | number | boolean | array '<' ASSIGNMENT-EXPRESSION ',' TYPE '>' | struct '<' ( IDENTIFIER: TYPE { ',' IDENTIFIER: TYPE } ) | '*' '>' | any | nullable '<' TYPE '>' | void )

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

`print(<value>)` - print value.
