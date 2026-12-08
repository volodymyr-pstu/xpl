const s: struct<x: number, y: number> = new struct<x: number, y: number>;

test(equals(hasField(s, "w"), false), "struct<x: number, y: number> does not have the field w");
