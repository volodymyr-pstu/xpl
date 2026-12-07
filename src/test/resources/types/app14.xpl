const s: struct<*> = new struct<name: string, age: number>;

test(equals(typeValue(s), "struct<name: string, age: number>"), "s is struct<*>");
