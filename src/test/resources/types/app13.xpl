const s: struct<name: string, age: number> = new struct<name: string, age: number>;

test(isStruct(s), "struct<name: string, age: number>");
