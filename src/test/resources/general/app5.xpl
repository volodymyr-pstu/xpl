(* Test length of a list *)

const l: list<anytype> = new list<number>;
append(l, 1);
append(l, 2);
append(l, 3);

test(length(l) == 3, "length(l) equals 3");
