## Bult-in functions

`<structure>`, `<value>`, `<field>`, `<list>` etc. - is a placeholder.

`append(list<anytype>, anytype): void` - append a value to the end of a list.

`equals(anytype, anytype): boolean` - check type and structure of two values. If they same then return `true`, if they aren't the same return `false`.

`isNull(anytype): boolean` - check if current value is null.

`length(list<anytype>): number` - get length of a list.

`print(anytype): void` - print a value.

`println(anytype): void` - print a value with new line at the end.

`test(boolean, string): void` - if `<value>` is `false` then return a `<message>` as an exception. If `<value>` is `true` does not do anything.

`typeValue(anytype): string` - get type of value as string.

`keys(struct<*>): list<string>` - get field names of structure as list.

`has(<structure>, <field>)` - check existing field (as string) in structure.

`get(<structure>, <field>)` - get value of field from structure.

