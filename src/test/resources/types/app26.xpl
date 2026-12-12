const a: nullable<number> = null;
const b: nullable<number> = null;

test(isNull(a) && isNull(b), "nullable null equals");