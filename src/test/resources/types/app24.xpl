const realStructure: struct<x: number, y: number> = new struct<x: number, y: number>;
realStructure.x = 1;
realStructure.y = 2;

const someStructure: struct<*> = realStructure;

const x: number = asNumber(nonNull(getValueOfField(someStructure, "x")));

test(x == 1, "x == 1");
