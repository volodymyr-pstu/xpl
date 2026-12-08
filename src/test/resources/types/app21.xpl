const s: anytype = new struct<x: number, y: number>;

test(equals(asStruct(s), new struct<x: number, y: number>), "asStruct(s) is struct<x: number, y: number>");
