const realStructure: struct<x: number, y: number> = new struct<x: number, y: number>;
realStructure.x = 1;
realStructure.y = 2;

const someStructure: struct<*> = realStructure;

test(isNull(getValueOfField(someStructure, "w")), "The field 'w' does not exist");
