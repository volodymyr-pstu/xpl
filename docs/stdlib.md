## Bult-in functions

`append(list<anytype>, anytype): void` - append a value to the end of a list.

`equals(anytype, anytype): boolean` - check type and structure of two values. If they same then return `true`, if they aren't the same return `false`.

`isNull(nullable<anytype>): boolean` - check if current value is null.

`isString(anytype): boolean` - check if current value is string.

`isNumber(anytype): boolean` - check if current value is number.

`isBoolean(anytype): boolean` - check if current value is boolean.

`isStruct(anytype): boolean` - check if current value is struct.

`isList(anytype): boolean` - check if current value is list.

`asString(anytype): string` - return current value as string.

`asNumber(anytype): number` - return current value as number.

`asBoolean(anytype): boolean` - return current value as boolean.

`asStruct(anytype): struct<*>` - return current value as struct<*>.

`asList(anytype): list<anytype>` - return current value as list<anytype>.

`length(list<anytype>): number` - get length of a list.

`print(anytype): void` - print a value.

`println(anytype): void` - print a value with new line at the end.

`test(boolean, string): void` - if `<value>` is `false` then return a `<message>` as an exception. If `<value>` is `true` does not do anything.

`keys(struct<*>): list<string>` - get field names of structure as list.

`hasField(struct<*>, string): boolean` - check existing field (as string) in structure.

`getValueOfField(struct<*>, string): nullable<anytype>` - get value of field from structure.

`nonNull(nullable<anytype>): anytype` - if a value isn't null return this value.

`concat(string, string): string` - string concatenation.

`numToStr(number): string` - convert number to string.

`strToNum(string): nullable<number>` - convert string to number. If this isn't possible then return null.