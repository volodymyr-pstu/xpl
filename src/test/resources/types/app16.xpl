const b: nullable<anytype> = null;

test(equals(isNumber(b), false), "isNumber(b) is false");
test(equals(isString(b), false), "isString(b) is false");
test(equals(isNull(b), true), "isNull(b) is true");
