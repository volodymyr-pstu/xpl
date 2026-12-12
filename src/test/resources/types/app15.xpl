const a: anytype = 123;

test(equals(isNumber(a), true), "isNumber(a) is true");
test(equals(isString(a), false), "isString(a) is false");
test(equals(isBoolean(a), false), "isBoolean(b) is false");
