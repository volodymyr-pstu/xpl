# xPL (eXtensible Programming Language)

## Grammar

```
; Program is a set of statements

; EBNF grammar of xPL (Extensible Programming Language)

PROGRAM ::= { VARIABLE-DEFINITION | FUNCTION-DEFINITION | EXT-FUNCTION-DEFINITION | STATEMENT }

VARIABLE-DEFINITION ::= ( var | const ) IDENTIFIER ':' TYPE '=' ASSIGNMENT-EXPRESSION ';'

FUNCTION-DEFINITION ::= function IDENTIFIER '(' [ FORMAL-ARGS ] ')' ':' TYPE '{' { STATEMENT } '}'

EXT-FUNCTION-DEFINITION = use IDENTIFIER for function IDENTIFIER '(' [ FORMAL-ARGS ] ')' ':' TYPE '{' '<' '#' any characters '#' '>' '}'

STATEMENT ::= IF-STATEMENT | WHILE-STATEMENT | BLOCK-STATEMENT | RETURN-STATEMENT | ASSIGNMENT-STATEMENT | VARIABLE-DEFINITION

IF-STATEMENT ::= if '(' ASSIGNMENT-EXPRESSION ')' STATEMENT [ else STATEMENT ]

WHILE-STATEMENT ::= while '(' ASSIGNMENT-EXPRESSION ')' STATEMENT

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

TYPE ::= ( string | number | boolean | list '<' TYPE '>' '[' * ']' | struct '<' ( IDENTIFIER: TYPE { ',' IDENTIFIER: TYPE } ) | '*' '>' | anytype | nullable '<' TYPE '>' | void )

IDENTIFIER ::= ( _ | LETTER ) ( _ | LETTER | DIGIT )*

COMMENTS ::= '(' '*' any characters '*' ')'

NUMBER ::= DIGIT { DIGIT }

DIGIT ::= 0|...|9

STRING-CHARACTER ::= any character except quotation mark
```

## Type system

There are types:
- `string` - strings (e.g.: "abc").
- `number` - numbers (e.g.: 1, 2, 4.0, 5.0). Internal implementation: `double`.
- `boolean` - boolean values `true` or `false`.
- `list<T>` - list of values of the same type. `list<anytype>` is readonly list.
- `nullable<T>` - nullable type. Type can't be nullable inside nullable. Nullable type can accept value of type T or value `null`.
- `struct<field_name_1: T1, field_name_2: T2, field_name_n: Tn>` - structure with defined fields.
- `anytype` - represent value of any type.
- `void` - value of this type return function.

## Bult-in functions

> `<structure>`, `<value>`, `<field>`, `<list>` etc. - is a placeholder.

`keys(<structure>)` - get structures' fields as list.

`typeof(<value>)` - get type of value as string.

`length(<list>)` - get length of list.

`has(<structure>, <field>)` - check existing field (as string) in structure.

`get(<structure>, <field>)` - get value of field from structure.

`put(<structure>, <field>, <value>)` - put value of field for structure.

`isNull(<value>)` - check if current value is null.

`print(<value>)` - print value.
