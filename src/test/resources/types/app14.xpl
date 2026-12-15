const s: struct<*> = new struct<name: string, age: number>;
const fields: list<string> = new list<string> <- "name" <- "age";

test(equals(keys(s), fields), "s has name and age");
