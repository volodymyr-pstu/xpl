(* Nullable list *)

const l: nullable<list<anytype>> = new list<number>;
append(asList(nonNull(l)), 1);

test(length(asList(nonNull(l))) == 1, "length(l) equals 1");
