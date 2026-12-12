const b: anytype = true;

test(equals(isNumber(b), false), "isNumber(b) is false");
test(equals(isString(b), false), "isString(b) is false");
test(equals(isBoolean(b), true), "isBoolean(b) is true");
