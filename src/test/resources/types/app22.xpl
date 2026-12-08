const s: struct<x: number, y: number> = new struct<x: number, y: number>;

test(hasField(s, "x"), "struct<x: number, y: number> has x");
