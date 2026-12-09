## Type system

There are types:
- `string` - strings (e.g.: "abc").
- `number` - numbers (e.g.: 1, 2, 4.0, 5.0). Internal implementation: `double`.
- `boolean` - boolean values `true` or `false`.
- `list<T>` - list of values of the same type. `list<anytype>` is readonly list.
- `nullable<T>` - nullable type. Type can't be nullable inside nullable. Nullable type can accept value of type T or value `null`.
- `struct<field_name_1: T1, field_name_2: T2, field_name_n: Tn>` - structure with defined fields.
- `struct<*>` - structure with unknown fields. Values of this type must be examined during runtime.
- `void` - functions return a value of this type . This type has only one value `nothing`.
- `anytype` - represent value of any type (e.g. `string`, `number` etc.) but not null.
