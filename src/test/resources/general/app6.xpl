(* Test zero-length list *)

const l: list<anytype> = new list<number>;

test(length(l) == 0, "length(l) equals 0");
