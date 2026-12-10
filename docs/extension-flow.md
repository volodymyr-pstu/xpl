# Flow

## Grammar

```
; EBNF grammar of Flow

PROGRAM ::= CALL { '->' CALL }

CALL ::= '(' IDENTIFIER [ PRIMARY-EXPRESSION { ',' PRIMARY-EXPRESSION } ] ')'

PRIMARY-EXPRESSION ::= IDENTIFIER | ':' IDENTIFIER

IDENTIFIER ::= ( _ | LETTER ) ( _ | LETTER )*
```
