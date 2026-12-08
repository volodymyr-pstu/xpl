(* Nullable list *)

const l: nullable<list<anytype>> = new list<number>;
append(asList(l), 1);

test(length(asList(l)) == 1, "length(l) equals 1");
