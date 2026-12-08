const nullStruct: nullable<struct<x: number, y: number>> = null;

test(isNull(nullStruct), "nullStruct is null");
